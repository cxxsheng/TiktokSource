package com.bytedance.android.anniex.monitor;

/* loaded from: classes26.dex */
public enum AnnieXCardScene {
    NEW("new"),
    RELOAD("reload"),
    REUSE("reuse"),
    RESET_DATA("resetData"),
    UPDATE_DATA("updateData"),
    SSR("ssr");

    public final String value;

    public final String getValue() {
        return this.value;
    }

    AnnieXCardScene(String str) {
        this.value = str;
    }
}
