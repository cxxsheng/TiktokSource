package com.bytedance.android.livehostapi.business.castscreen.bean;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class LiveCastLiveQualityDetail {
    public int level;
    public String name = "";
    public String sdkKey = "";
    public String resolution = "";
    public String codec = "";

    public final String getCodec() {
        return this.codec;
    }

    public final int getLevel() {
        return this.level;
    }

    public final String getName() {
        return this.name;
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getSdkKey() {
        return this.sdkKey;
    }

    public final void setLevel(int i) {
        this.level = i;
    }

    public final void setCodec(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.codec = str;
    }

    public final void setName(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.name = str;
    }

    public final void setResolution(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.resolution = str;
    }

    public final void setSdkKey(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.sdkKey = str;
    }
}
