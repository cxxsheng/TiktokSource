package com.bytedance.android.livesdk.chatroom.model;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes16.dex */
public final class LivePreviewExitGuideConfig {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("new_widget_enable")
    public boolean LIZIZ;

    @SerializedName("guide_show_timing_opt")
    public boolean LIZJ;

    @SerializedName("guide_show_style_opt")
    public boolean LIZLLL;

    @SerializedName("stay_time")
    public int LJ = 10000;

    @SerializedName("access_tablive_interval")
    public int LJFF = 7;

    @SerializedName("finish_tablive_enable")
    public boolean LJI;

    public final int LIZ() {
        return this.LJFF;
    }

    public final boolean LIZIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean getEnable() {
        return this.LIZ;
    }

    public final boolean getFinish_tablive_enable() {
        return this.LJI;
    }

    public final boolean getNewWidgetEnable() {
        return this.LIZIZ;
    }

    public final int getStay_time() {
        return this.LJ;
    }
}
