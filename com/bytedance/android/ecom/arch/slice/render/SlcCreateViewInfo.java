package com.bytedance.android.ecom.arch.slice.render;

/* loaded from: classes32.dex */
public class SlcCreateViewInfo {
    public final String name;
    public final String url;
    public final String version;

    public final String getName() {
        return this.name;
    }

    public final String getUrl() {
        return this.url;
    }

    public final String getVersion() {
        return this.version;
    }

    public SlcCreateViewInfo(String str, String str2, String str3) {
        this.url = str;
        this.name = str2;
        this.version = str3;
    }
}
