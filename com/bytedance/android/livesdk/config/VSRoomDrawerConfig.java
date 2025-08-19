package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public final class VSRoomDrawerConfig {

    @SerializedName("enable_special_drawer")
    public boolean LIZ = true;

    @SerializedName("enable_landscape_entrance")
    public boolean LIZIZ = true;

    @SerializedName("enable_portrait_entrance")
    public boolean LIZJ = true;

    @SerializedName("enable_landscape_scale")
    public boolean LIZLLL = true;

    @SerializedName("enable_landscape_jump")
    public boolean LJ = true;

    @SerializedName("enable_camera_jump_back")
    public boolean LJFF = true;

    @SerializedName("enable_more_video_anywhere")
    public boolean LJI = true;

    @SerializedName("schema_support_open_drawer")
    public boolean LJII = true;

    @SerializedName("fixed_replay_jump")
    public boolean LJIIIIZZ = true;

    @SerializedName("fixed_auto_switch_orientation")
    public boolean LJIIIZ = true;

    public final boolean getEnableCameraJumpBack() {
        return this.LJFF;
    }

    public final boolean getEnableLandJump() {
        return this.LJ;
    }

    public final boolean getEnableLandscapeEntrance() {
        return this.LIZIZ;
    }

    public final boolean getEnableLandscapeScale() {
        return this.LIZLLL;
    }

    public final boolean getEnableMoreVideoAnywhere() {
        return this.LJI;
    }

    public final boolean getEnablePortraitEntrance() {
        return this.LIZJ;
    }

    public final boolean getEnableSpecialDrawer() {
        return this.LIZ;
    }

    public final boolean getFixedAutoSwitchOrientation() {
        return this.LJIIIZ;
    }

    public final boolean getFixedReplayJump() {
        return this.LJIIIIZZ;
    }

    public final boolean getSchemaSupportOpenDrawer() {
        return this.LJII;
    }
}
