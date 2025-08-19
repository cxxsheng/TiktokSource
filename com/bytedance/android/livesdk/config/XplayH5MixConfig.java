package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class XplayH5MixConfig {
    public static final /* synthetic */ int LIZJ = 0;

    @SerializedName("anchor_region_mix_ratio")
    public float LIZ = 1.0f;

    @SerializedName("anchor_preview_premix_rect")
    public AnchorPreviewPremixRect LIZIZ = new AnchorPreviewPremixRect();

    public final AnchorPreviewPremixRect getAnchorPreviewPremixRect() {
        return this.LIZIZ;
    }

    public final float getAnchorRegionMixRatio() {
        return this.LIZ;
    }

    public final void LIZIZ(float f) {
        this.LIZ = f;
    }

    public final void LIZ(AnchorPreviewPremixRect anchorPreviewPremixRect) {
        Intrinsics.checkNotNullParameter(anchorPreviewPremixRect, "<set-?>");
        this.LIZIZ = anchorPreviewPremixRect;
    }
}
