package com.bytedance.android.livesdk.config.interactivity;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class PSOptConfig {

    @SerializedName("enable_enter_anim_async_process")
    public boolean enableEnterAnimAsyncProcess;

    @SerializedName("enable_hw_subopt")
    public boolean enableHWSubOpt;

    @SerializedName("enable_opt")
    public boolean enableOpt;

    public final boolean getEnableEnterAnimAsyncProcess() {
        return this.enableEnterAnimAsyncProcess;
    }

    public final boolean getEnableHWSubOpt() {
        return this.enableHWSubOpt;
    }

    public final boolean getEnableOpt() {
        return this.enableOpt;
    }

    public final void setEnableEnterAnimAsyncProcess(boolean z) {
        this.enableEnterAnimAsyncProcess = z;
    }

    public final void setEnableHWSubOpt(boolean z) {
        this.enableHWSubOpt = z;
    }

    public final void setEnableOpt(boolean z) {
        this.enableOpt = z;
    }
}
