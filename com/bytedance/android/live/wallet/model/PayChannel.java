package com.bytedance.android.live.wallet.model;

/* loaded from: classes39.dex */
public enum PayChannel {
    WEIXIN("WEIXIN"),
    ALIPAY("ALIPAY"),
    CJ("CJ"),
    UNKNOWN("UNKNOWN");

    public String value;

    public String getValue() {
        return this.value;
    }

    PayChannel(String str) {
        this.value = str;
    }
}
