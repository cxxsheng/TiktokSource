package com.bytedance.android.gamecp.business.orderdownload.utils;

/* loaded from: classes35.dex */
public enum GameOrderNetworkUtils$NetworkType {
    NONE(0),
    MOBILE(1),
    MOBILE_2G(2),
    MOBILE_3G(3),
    WIFI(4),
    MOBILE_4G(5);

    public final int nativeInt;

    public int getValue() {
        return this.nativeInt;
    }

    GameOrderNetworkUtils$NetworkType(int i) {
        this.nativeInt = i;
    }
}
