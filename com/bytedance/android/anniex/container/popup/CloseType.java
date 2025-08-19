package com.bytedance.android.anniex.container.popup;

/* loaded from: classes39.dex */
public enum CloseType {
    SystemBack("systemBack"),
    PullDown("pullDown"),
    MaskClick("maskClick"),
    UnKnown("unKnown");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    CloseType(String str) {
        this.tag = str;
    }
}
