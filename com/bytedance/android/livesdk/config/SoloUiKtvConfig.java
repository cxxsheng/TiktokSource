package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class SoloUiKtvConfig {

    @SerializedName("enable_solo_ktv_opt")
    public boolean LIZ;

    @SerializedName("first_corner")
    public String LIZLLL;

    @SerializedName("second_corner")
    public String LJ;

    @SerializedName("finish_tip_ts")
    public long LJI;

    @SerializedName("guide_tip1")
    public String LJII;

    @SerializedName("guide_tip2")
    public String LJIIIIZZ;

    @SerializedName("guide_img")
    public String LJIIIZ;

    @SerializedName("first_tab")
    public String LIZIZ = "K歌";

    @SerializedName("second_tab")
    public String LIZJ = "KTV直播";

    @SerializedName("finish_tip")
    public String LJFF = "发布功能上新";

    public final boolean getEnableNewStyle() {
        return this.LIZ;
    }

    public final String getFinishTip() {
        return this.LJFF;
    }

    public final long getFinishTipShowTs() {
        return this.LJI;
    }

    public final String getFirstCorner() {
        return this.LIZLLL;
    }

    public final String getFirstTabName() {
        return this.LIZIZ;
    }

    public final String getGuideImg() {
        return this.LJIIIZ;
    }

    public final String getGuideTip1() {
        return this.LJII;
    }

    public final String getGuideTip2() {
        return this.LJIIIIZZ;
    }

    public final String getSecondCorner() {
        return this.LJ;
    }

    public final String getSecondTabName() {
        return this.LIZJ;
    }
}
