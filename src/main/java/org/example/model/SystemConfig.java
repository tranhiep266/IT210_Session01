package org.example.model;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class SystemConfig {

    @Value("Hiệp")
    private String Name;

    @Value("CNTT1")
    private String Room;

    public String getName() {
        return Name;
    }

    public String getRoom() {
        return Room;
    }
}