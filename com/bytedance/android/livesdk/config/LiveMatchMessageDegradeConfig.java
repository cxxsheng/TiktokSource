package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class LiveMatchMessageDegradeConfig {

    @SerializedName("confront_degrade_config")
    public boolean LIZ;

    @SerializedName("match_hot_degrade_config")
    public boolean LIZIZ;

    @SerializedName("degrade_config")
    public DegradeConfig LIZJ = new DegradeConfig(0.0f, true);

    public final boolean getConfrontDegradeConfig() {
        return this.LIZ;
    }

    public final DegradeConfig getDegradeConfig() {
        return this.LIZJ;
    }

    public final boolean getMatchHotDegradeConfig() {
        return this.LIZIZ;
    }
}
