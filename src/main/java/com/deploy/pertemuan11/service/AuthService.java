package com.deploy.pertemuan11.service;

import com.deploy.pertemuan11.model.dto.RegisterRequest;
import com.deploy.pertemuan11.repository.UserRepository;
// Tambahkan import untuk model User dan Profile kamu
import com.deploy.pertemuan11.model.User;
import com.deploy.pertemuan11.model.Profile;

// Tambahkan import untuk Authentication dari Spring Security
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public void register(RegisterRequest request) {
        User user = User.builder()
                .id(UUID.randomUUID().toString())
                .username(request.getUsername())
                .password(passwordEncoder.encode(request.getPassword()))
                .build();

        Profile profile = Profile.builder()
                .id(UUID.randomUUID().toString())
                .nama(request.getNama())
                .alamat(request.getAlamat())
                .user(user)
                .build();

        user.setProfile(profile);

        // Pindahkan baris save ini ke dalam method register sebelum ditutup
        userRepository.save(user);
    } // Penutup method register()

    public User getLoggedInUser() {
        Authentication authentication =
                SecurityContextHolder.getContext().getAuthentication();

        String username = authentication.getName();

        return userRepository.findByUsername(username)
                .orElseThrow(() -> new RuntimeException("User tidak ditemukan"));
    }
} // Penutup class AuthService yang benar