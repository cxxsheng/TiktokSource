package com.bytedance.android.live.base.model.user;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public class HonorWallContent {

    @SerializedName("honor_wall_bg")
    public HonorWallBg honorWallBg;

    @SerializedName("honor_wall_bottom_display")
    public ProfileText honorWallBottomDisplay;

    @SerializedName("honor_wall_top_display")
    public ProfileText honorWallTopDisplay;

    public HonorWallBg getHonorWallBg() {
        return this.honorWallBg;
    }

    public ProfileText getHonorWallBottomDisplay() {
        return this.honorWallBottomDisplay;
    }

    public ProfileText getHonorWallTopDisplay() {
        return this.honorWallTopDisplay;
    }
}
