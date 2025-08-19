package com.bytedance.android.livesdk.config;

import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveKtvConfig {

    @SerializedName("ktv_enabled")
    public int LIZ = 1;

    @SerializedName("live_ktv_guide_text")
    public String LIZIZ = "点歌让直播间high起来吧！";

    @SerializedName("live_ktv_score_enabled")
    public int LIZJ = 1;

    @SerializedName("live_ktv_new_style")
    public boolean LIZLLL;

    @SerializedName("live_ktv_tuning_enable")
    public boolean LJ;

    public final int getKtvEnabled() {
        return this.LIZ;
    }

    public final int getKtvScoreEnabled() {
        return this.LIZJ;
    }

    public final boolean getLiveKtvTuningEnable() {
        return this.LJ;
    }

    public LiveKtvConfig() {
        boolean z = LiveFlavorUtils.isDouyin;
        this.LIZLLL = z;
        this.LJ = z;
    }
}
