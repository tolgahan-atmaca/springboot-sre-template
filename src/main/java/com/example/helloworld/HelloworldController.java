package com.example.helloworld;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloworldController {

    private static final Logger logger = LoggerFactory.getLogger(HelloworldController.class);

    @GetMapping("/")
    public String helloWorld() {
        logger.info("Ana endpoint '/' çağrıldı.");
        try {
        	Thread.sleep(2000); // 2 saniye bekle
   	 } catch (InterruptedException e) {
        	Thread.currentThread().interrupt();
	 }
	return "Hello, World!";
    }
}

