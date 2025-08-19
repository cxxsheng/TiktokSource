package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class LiveFastMatchConfig {

    @SerializedName("guide_auto_hide_duration")
    public int LIZ;

    @SerializedName("enable_silence_status_memory")
    public int LIZIZ;

    @SerializedName("enable_shake_settings_entrance")
    public int LIZJ;

    public final int getGuideAutoHideDuration() {
        return this.LIZ;
    }

    public final boolean isEnableSilenceMemory() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }
}
