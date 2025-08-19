package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes34.dex */
public final class RealTimePlaybackConfig {

    @SerializedName("enable_force_seek_resolution")
    public final boolean enableForceSeekResolution = true;

    @SerializedName("seek_force_resolution")
    public final String seekForceResolution = "origin";

    public final boolean getEnableForceSeekResolution() {
        return this.enableForceSeekResolution;
    }

    public final String getSeekForceResolution() {
        return this.seekForceResolution;
    }
}
