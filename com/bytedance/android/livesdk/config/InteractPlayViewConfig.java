package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;

/* loaded from: classes8.dex */
public final class InteractPlayViewConfig {
    public static final /* synthetic */ int LJIIIIZZ = 0;

    @SerializedName("scale_type")
    public int LIZ;

    @SerializedName("content_frame")
    public ContentFrame LIZIZ = new ContentFrame();

    @SerializedName("big")
    public InteractPlayViewAlignModeConfig LIZJ = new InteractPlayViewAlignModeConfig();

    @SerializedName("small")
    public InteractPlayViewAlignModeConfig LIZLLL = new InteractPlayViewAlignModeConfig();

    @SerializedName("top_margin")
    public int LJ;

    @SerializedName("bottom_margin")
    public int LJFF;

    @SerializedName("left_margin")
    public int LJI;

    @SerializedName("right_margin")
    public int LJII;

    public final void LIZIZ() {
        this.LJII = 0;
    }

    public final InteractPlayViewAlignModeConfig getBigAlignModeConfig() {
        return this.LIZJ;
    }

    public final int getBottomMargin() {
        return this.LJFF;
    }

    public final ContentFrame getContentFrame() {
        return this.LIZIZ;
    }

    public final int getLeftMargin() {
        return this.LJI;
    }

    public final int getRightMargin() {
        return this.LJII;
    }

    public final int getScaleType() {
        return this.LIZ;
    }

    public final InteractPlayViewAlignModeConfig getSmallAlignModeConfig() {
        return this.LIZLLL;
    }

    public final int getTopMargin() {
        return this.LJ;
    }

    public final void LIZ() {
        this.LJFF = 48;
    }

    public final void LIZJ(int i) {
        this.LIZ = i;
    }

    public final void LIZLLL(int i) {
        this.LJ = i;
    }
}
