package com.amap.api.maps2d.model;

/* loaded from: classes41.dex */
public class PoiPara {
    public LatLng a;
    public String b;

    public LatLng getCenter() {
        return this.a;
    }

    public String getKeywords() {
        return this.b;
    }

    public void setCenter(LatLng latLng) {
        this.a = latLng;
    }

    public void setKeywords(String str) {
        this.b = str;
    }
}
