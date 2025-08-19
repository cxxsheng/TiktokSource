package com.bytedance.android.annie.api.param;

/* loaded from: classes26.dex */
public enum AnnieViewType {
    CARD("card"),
    POPUP("popup"),
    FULLSCREEN("page");

    public final String tag;

    public final String getTag() {
        return this.tag;
    }

    AnnieViewType(String str) {
        this.tag = str;
    }
}
