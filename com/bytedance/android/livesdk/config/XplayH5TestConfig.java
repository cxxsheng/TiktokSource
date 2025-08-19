package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class XplayH5TestConfig {

    @SerializedName("dumpXplayVideoFrame")
    public boolean LIZ;

    @SerializedName("showXplayVideoFrame")
    public boolean LIZIZ;

    @SerializedName("showCustomMixerVideoFrame")
    public boolean LIZJ;

    @SerializedName("enableCustomMixer")
    public boolean LIZLLL = true;

    @SerializedName("enableClipPath")
    public boolean LJ = true;

    @SerializedName("enableSwitchMixType")
    public boolean LJFF = true;

    @SerializedName("enableHideAnchorLayer")
    public boolean LJI = true;

    @SerializedName("enableAnchorPreviewOptimize")
    public boolean LJII = true;

    @SerializedName("enableDebugLog")
    public boolean LJIIIIZZ;

    public final boolean LIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean getDumpXplayVideoFrame() {
        return this.LIZ;
    }

    public final boolean getEnableAnchorPreviewOptimize() {
        return this.LJII;
    }

    public final boolean getEnableClipPath() {
        return this.LJ;
    }

    public final boolean getEnableCustomMixer() {
        return this.LIZLLL;
    }

    public final boolean getEnableHideAnchorLayer() {
        return this.LJI;
    }

    public final boolean getEnableSwitchMixType() {
        return this.LJFF;
    }

    public final boolean getShowCustomMixerVideoFrame() {
        return this.LIZJ;
    }

    public final boolean getShowXplayVideoFrame() {
        return this.LIZIZ;
    }
}
