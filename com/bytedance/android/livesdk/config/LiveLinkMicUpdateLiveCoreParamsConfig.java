package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class LiveLinkMicUpdateLiveCoreParamsConfig {

    @SerializedName("anchor_enable")
    public boolean anchorEnable;

    @SerializedName("guest_enable")
    public boolean guestEnable;

    public final boolean getAnchorEnable() {
        return this.anchorEnable;
    }

    public final boolean getGuestEnable() {
        return this.guestEnable;
    }

    public final void setAnchorEnable(boolean z) {
        this.anchorEnable = z;
    }

    public final void setGuestEnable(boolean z) {
        this.guestEnable = z;
    }
}
