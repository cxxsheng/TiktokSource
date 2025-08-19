package com.amap.api.maps2d.model;

/* loaded from: classes41.dex */
public class RoutePara {
    public int a;
    public int b;
    public LatLng c;
    public LatLng d;
    public String e;
    public String f;

    public int getDrivingRouteStyle() {
        return this.a;
    }

    public String getEndName() {
        return this.f;
    }

    public LatLng getEndPoint() {
        return this.d;
    }

    public String getStartName() {
        return this.e;
    }

    public LatLng getStartPoint() {
        return this.c;
    }

    public int getTransitRouteStyle() {
        return this.b;
    }

    public void setEndName(String str) {
        this.f = str;
    }

    public void setEndPoint(LatLng latLng) {
        this.d = latLng;
    }

    public void setStartName(String str) {
        this.e = str;
    }

    public void setStartPoint(LatLng latLng) {
        this.c = latLng;
    }

    public void setTransitRouteStyle(int i) {
        if (i >= 0 && i < 6) {
            this.b = i;
        }
    }

    public void setDrivingRouteStyle(int i) {
        if (i >= 0 && i < 9) {
            this.a = i;
        }
    }
}
