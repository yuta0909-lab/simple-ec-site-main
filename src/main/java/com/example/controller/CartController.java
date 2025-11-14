package com.example.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;

import com.example.security.CustomUserDetails;

@Controller
@RequestMapping("/cart")
public class CartController {

    @GetMapping
    public String showCart(@AuthenticationPrincipal CustomUserDetails userDetails, Model model) {

        return "cart/cart.html";
    }

    @PostMapping("/add")
    public String addToCart() {
        return "";
    }

    @PostMapping("/update/{id}")
    public String updateCartItem() {
        return "";
    }

    @PostMapping("/remove/{id}")
    public String removeFromCart() {
        return "";
    }
}
