package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class ShakeMatchTestConfig {

    @SerializedName("min_shake_speed")
    public int minShakeSpeed = 700;

    @SerializedName("need_vibrator")
    public int needVibrator = 1;

    @SerializedName("min_shake_speed_online")
    public int minShakeSpeedOnLine = 700;

    public final int getMinShakeSpeed() {
        return this.minShakeSpeed;
    }

    public final int getMinShakeSpeedOnLine() {
        return this.minShakeSpeedOnLine;
    }

    public final int getNeedVibrator() {
        return this.needVibrator;
    }

    public final void setMinShakeSpeed(int i) {
        this.minShakeSpeed = i;
    }

    public final void setMinShakeSpeedOnLine(int i) {
        this.minShakeSpeedOnLine = i;
    }

    public final void setNeedVibrator(int i) {
        this.needVibrator = i;
    }
}
