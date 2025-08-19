package com.bytedance.android.ec.yata.chain.event;

/* loaded from: classes53.dex */
public enum EventState {
    SUCCESS("success"),
    FAILED("failed");

    public final String key;

    public final String getKey() {
        return this.key;
    }

    EventState(String str) {
        this.key = str;
    }
}
