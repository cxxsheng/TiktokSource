package com.byted.mgl.merge.service.model;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class BdpLatLng implements Serializable {
    public double latitude;
    public double longitude;

    public BdpLatLng() {
    }

    public double getLatitude() {
        return this.latitude;
    }

    public double getLongitude() {
        return this.longitude;
    }

    public void setLatitude(double d) {
        this.latitude = d;
    }

    public void setLongitude(double d) {
        this.longitude = d;
    }

    public BdpLatLng(double d, double d2) {
        this.latitude = d;
        this.longitude = d2;
    }
}
