package com.amap.api.mapcore2d;

import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes41.dex */
public class ci {
    public static double a = 3.141592653589793d;

    public static LatLng a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        return cj.a(c(latLng.longitude, latLng.latitude));
    }

    public static double a(double d, double d2) {
        return (Math.cos(d2 / 100000.0d) * (d / 18000.0d)) + (Math.sin(d / 100000.0d) * (d2 / 9000.0d));
    }

    public static double b(double d, double d2) {
        return (Math.sin(d2 / 100000.0d) * (d / 18000.0d)) + (Math.cos(d / 100000.0d) * (d2 / 9000.0d));
    }

    public static LatLng c(double d, double d2) {
        int i;
        double d3 = ((long) (d * 100000.0d)) % 36000000;
        double d4 = ((long) (d2 * 100000.0d)) % 36000000;
        int i2 = (int) ((-a(d3, d4)) + d3);
        double d5 = (int) ((-b(d3, d4)) + d4);
        double d6 = (-a(i2, d5)) + d3;
        int i3 = 1;
        if (d3 > 0.0d) {
            i = 1;
        } else {
            i = -1;
        }
        double d7 = (int) (d6 + i);
        double d8 = (-b(d7, d5)) + d4;
        if (d4 <= 0.0d) {
            i3 = -1;
        }
        return new LatLng(((int) (d8 + i3)) / 100000.0d, d7 / 100000.0d);
    }
}
