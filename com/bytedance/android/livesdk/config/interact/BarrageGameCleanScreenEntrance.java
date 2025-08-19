package com.bytedance.android.livesdk.config.interact;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class BarrageGameCleanScreenEntrance {

    @SerializedName("name")
    public String LIZ = "";

    @SerializedName("icon_url")
    public String LIZIZ = "";

    @SerializedName("icon_url_light")
    public String LIZJ = "";

    public final String getIconUrl() {
        return this.LIZIZ;
    }

    public final String getIconUrlLight() {
        return this.LIZJ;
    }

    public final String getName() {
        return this.LIZ;
    }

    public final void LIZIZ() {
        this.LIZJ = "https://lf1-webcastcdn-tos.douyinstatic.com/obj/live-android/ttlive_ic_exit_clean_screen_light.png";
    }

    public final void LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public final void LIZJ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZ = str;
    }
}
