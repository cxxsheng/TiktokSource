package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class PrivilegeResolutionAnimConfig {

    @SerializedName("url_landscape")
    public String LIZ = "https://p1-webcast-dycdn.byteimg.com/obj/webcast/ttlive_privilege_clarity_animation_landscape.webp";

    @SerializedName("url_portrait")
    public String LIZIZ = "https://p1-webcast-dycdn.byteimg.com/obj/webcast/ttlive_privilege_clarity_animation_portrati.webp";

    public final String getUrlLandscape() {
        return this.LIZ;
    }

    public final String getUrlPortrait() {
        return this.LIZIZ;
    }
}
