package com.bytedance.android.livesdk.config.interact;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes27.dex */
public final class EcomInteractDegradeConfig {

    @SerializedName("live_ecom_degrade_enable")
    public final boolean LIZ;

    @SerializedName("live_ecom_degrade_hot_comment_level")
    public final int LIZIZ = 2;

    @SerializedName("live_ecom_degrade_flow_like_level")
    public final int LIZJ = 3;

    @SerializedName("live_ecom_degrade_tap_like_level")
    public final int LIZLLL = 2;

    @SerializedName("live_ecom_degrade_user_ecom_anim_level")
    public final int LJ = 3;

    public final boolean getDegradeEnable() {
        return this.LIZ;
    }

    public final int getFlowLikeDegradeLevel() {
        return this.LIZJ;
    }

    public final int getHotCommentDegradeLevel() {
        return this.LIZIZ;
    }

    public final int getTapLikeDegradeLevel() {
        return this.LIZLLL;
    }

    public final int getUserEcomAnimLevel() {
        return this.LJ;
    }
}
