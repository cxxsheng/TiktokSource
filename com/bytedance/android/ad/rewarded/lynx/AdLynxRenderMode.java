package com.bytedance.android.ad.rewarded.lynx;

/* loaded from: classes13.dex */
public enum AdLynxRenderMode {
    SINGLE("single"),
    MULTI("multi");

    public final String desc;

    public final String getDesc() {
        return this.desc;
    }

    AdLynxRenderMode(String str) {
        this.desc = str;
    }
}
