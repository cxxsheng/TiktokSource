package com.amap.api.services.nearby;

import com.amap.api.services.core.LatLonPoint;

/* loaded from: classes41.dex */
public class UploadInfo {
    public int a = 1;
    public String b;
    public LatLonPoint c;

    public int getCoordType() {
        return this.a;
    }

    public LatLonPoint getPoint() {
        return this.c;
    }

    public String getUserID() {
        return this.b;
    }

    public void setPoint(LatLonPoint latLonPoint) {
        this.c = latLonPoint;
    }

    public void setUserID(String str) {
        this.b = str;
    }

    public void setCoordType(int i) {
        if (i != 0 && i != 1) {
            this.a = 1;
        } else {
            this.a = i;
        }
    }
}
