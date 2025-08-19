package com.bytedance.android.livesdk.gamecp.business;

/* loaded from: classes13.dex */
public enum GPAccessGeckoResultType {
    SUCCESS("success"),
    FAIL("fail");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    GPAccessGeckoResultType(String str) {
        this.value = str;
    }
}
