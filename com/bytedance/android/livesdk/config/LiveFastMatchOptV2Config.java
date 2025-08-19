package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class LiveFastMatchOptV2Config {

    @SerializedName("total_opt_enable")
    public boolean LIZ;

    @SerializedName("result_opt_enable")
    public boolean LIZJ;

    @SerializedName("fast_match_linking_anim_url")
    public String LJFF;

    @SerializedName("ktv_enable")
    public boolean LIZIZ = true;

    @SerializedName("slide_opt_enable")
    public boolean LIZLLL = true;

    @SerializedName("shake_match_enable")
    public boolean LJ = true;

    public final boolean totalOptEnable() {
        return this.LIZ;
    }

    public final boolean ktvSupportFastMatch() {
        if (this.LIZ && this.LIZIZ) {
            return true;
        }
        return false;
    }

    public final boolean matchResultSupportStyleV2() {
        if (this.LIZ && this.LIZJ) {
            return true;
        }
        return false;
    }

    public final boolean shakeMatchEnable() {
        if (this.LIZ && this.LJ) {
            return true;
        }
        return false;
    }

    public final boolean slideOptEnable() {
        if (this.LIZ && this.LIZLLL) {
            return true;
        }
        return false;
    }

    public LiveFastMatchOptV2Config() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_voice_linking_anim.webp");
        this.LJFF = StringBuilderCache.release(sb);
    }
}
