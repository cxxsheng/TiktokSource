package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class DegradeConfig {

    @SerializedName("low_score_degrade")
    public float LIZ;

    @SerializedName("dynamic_degrade")
    public boolean LIZIZ = true;

    public final boolean getDynamicDegradeEnable() {
        return this.LIZIZ;
    }

    public final float getLowScoreDegradeScore() {
        return this.LIZ;
    }

    public DegradeConfig(float f, boolean z) {
    }
}
