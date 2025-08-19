package com.amap.api.mapcore2d;

import com.amap.api.maps2d.model.LatLng;

/* loaded from: classes41.dex */
public class cj {
    public static LatLng a(LatLng latLng) {
        if (latLng == null) {
            return null;
        }
        if (cl.a(latLng.latitude, latLng.longitude)) {
            double[] dArrA = fy.a(latLng.longitude, latLng.latitude);
            return new LatLng(dArrA[1], dArrA[0]);
        }
        return latLng;
    }
}
