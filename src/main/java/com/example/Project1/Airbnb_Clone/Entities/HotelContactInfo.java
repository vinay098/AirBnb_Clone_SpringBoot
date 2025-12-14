package com.example.Project1.Airbnb_Clone.Entities;


import jakarta.persistence.Embeddable;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
@Table(name = "hotel_contacts")
public class HotelContactInfo {

    private String address;
    private String phoneNumber;
    private String completeAddress;
    private String location;
    private String email;
}
