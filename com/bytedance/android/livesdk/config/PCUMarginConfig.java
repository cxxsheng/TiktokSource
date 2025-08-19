package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class PCUMarginConfig {

    @SerializedName("opt_margin_enable")
    public boolean LIZ;

    @SerializedName("right_margin")
    public float LIZIZ = 4.0f;

    public final boolean getOptMarginEnable() {
        return this.LIZ;
    }

    public final float getRightMargin() {
        return this.LIZIZ;
    }
}
