package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes49.dex */
public final class StreamHeapOptConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("trigger_value")
    public int LIZJ;

    @SerializedName("diff_value")
    public int LIZLLL;

    @SerializedName("expand_value")
    public int LJ;

    @SerializedName("is_v2")
    public boolean LIZIZ = true;

    @SerializedName("reset_value")
    public int LJFF = 100;

    @SerializedName("min_free_ratio")
    public float LJI = 1.0f;

    @SerializedName("max_free_ratio")
    public float LJII = 1.0f;

    @SerializedName("foreground_mul_ratio")
    public float LJIIIIZZ = 1.0f;

    public final int getDiffGCValue() {
        return this.LIZLLL;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final int getExpandHeapValue() {
        return this.LJ;
    }

    public final float getForegroundMulRatio() {
        return this.LJIIIIZZ;
    }

    public final float getMaxFreeRatio() {
        return this.LJII;
    }

    public final float getMinFreeRatio() {
        return this.LJI;
    }

    public final int getResetTriggerValue() {
        return this.LJFF;
    }

    public final int getTriggerGCValue() {
        return this.LIZJ;
    }

    public final boolean isV2() {
        return this.LIZIZ;
    }
}
