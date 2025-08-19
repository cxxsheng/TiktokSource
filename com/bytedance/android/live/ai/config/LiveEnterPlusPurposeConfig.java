package com.bytedance.android.live.ai.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class LiveEnterPlusPurposeConfig {

    @SerializedName("enable")
    public boolean enable = true;

    @SerializedName("enable_sync")
    public boolean enableSync = true;

    @SerializedName("predict_interval")
    public int predictInterval = 5000;

    @SerializedName("show_toast_enable")
    public boolean showToastEnable;

    public final boolean getEnable() {
        return this.enable;
    }

    public final boolean getEnableSync() {
        return this.enableSync;
    }

    public final int getPredictInterval() {
        return this.predictInterval;
    }

    public final boolean getShowToastEnable() {
        return this.showToastEnable;
    }

    public final void setEnable(boolean z) {
        this.enable = z;
    }

    public final void setEnableSync(boolean z) {
        this.enableSync = z;
    }

    public final void setPredictInterval(int i) {
        this.predictInterval = i;
    }

    public final void setShowToastEnable(boolean z) {
        this.showToastEnable = z;
    }
}
