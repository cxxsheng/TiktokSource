package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class LiveKtvLoudnessBalanceConfig {

    @SerializedName("enable_autotune")
    public boolean LIZ;

    @SerializedName("live_ktv_voice_target_lufs")
    public float LIZIZ;

    @SerializedName("live_ktv_music_target_lufs")
    public float LIZJ;

    public final boolean getEnableAutoTune() {
        return this.LIZ;
    }

    public final float getMusicTarget() {
        return this.LIZJ;
    }

    public final float getVoiceTarget() {
        return this.LIZIZ;
    }
}
