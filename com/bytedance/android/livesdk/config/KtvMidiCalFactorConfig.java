package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class KtvMidiCalFactorConfig {

    @SerializedName("chorus")
    public float LIZ = 1.2f;

    @SerializedName("ktv")
    public float LIZIZ = 1.15f;

    @SerializedName("music")
    public float LIZJ = 1.15f;

    public final float getChorusFactor() {
        return this.LIZ;
    }
}
