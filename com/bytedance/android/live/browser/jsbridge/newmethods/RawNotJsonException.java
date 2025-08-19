package com.bytedance.android.live.browser.jsbridge.newmethods;

/* loaded from: classes25.dex */
public final class RawNotJsonException extends Exception {
    public final String raw;
    public final String xTTLogId;

    public final String getRaw() {
        return this.raw;
    }

    public final String getXTTLogId() {
        return this.xTTLogId;
    }

    public RawNotJsonException() {
        this("", "");
    }

    public RawNotJsonException(String str, String str2) {
        this.raw = str;
        this.xTTLogId = str2;
    }
}
