package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class RechargeViewParams {
    public final boolean enableAnchorPanelEntrance;
    public final String text;
    public final int textColorRes;
    public final float textSize;
    public final IText touchText;

    public final RechargeViewParams copy(String text, int i, float f, IText iText, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        return new RechargeViewParams(text, i, f, iText, z);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RechargeViewParams)) {
            return false;
        }
        RechargeViewParams rechargeViewParams = (RechargeViewParams) obj;
        return Intrinsics.areEqual(this.text, rechargeViewParams.text) && this.textColorRes == rechargeViewParams.textColorRes && Float.compare(this.textSize, rechargeViewParams.textSize) == 0 && Intrinsics.areEqual(this.touchText, rechargeViewParams.touchText) && this.enableAnchorPanelEntrance == rechargeViewParams.enableAnchorPanelEntrance;
    }

    public int hashCode() {
        int iHashCode = ((((this.text.hashCode() * 31) + this.textColorRes) * 31) + Float.floatToIntBits(this.textSize)) * 31;
        IText iText = this.touchText;
        return ((iHashCode + (iText == null ? 0 : iText.hashCode())) * 31) + (this.enableAnchorPanelEntrance ? 1231 : 1237);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RechargeViewParams(text=");
        sb.append(this.text);
        sb.append(", textColorRes=");
        sb.append(this.textColorRes);
        sb.append(", textSize=");
        sb.append(this.textSize);
        sb.append(", touchText=");
        sb.append(this.touchText);
        sb.append(", enableAnchorPanelEntrance=");
        sb.append(this.enableAnchorPanelEntrance);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean getEnableAnchorPanelEntrance() {
        return this.enableAnchorPanelEntrance;
    }

    public final String getText() {
        return this.text;
    }

    public final int getTextColorRes() {
        return this.textColorRes;
    }

    public final float getTextSize() {
        return this.textSize;
    }

    public final IText getTouchText() {
        return this.touchText;
    }

    public RechargeViewParams() {
        this("", R.color.__res_0x7f061f92, 0.0f, null, false);
    }

    public RechargeViewParams(String text, int i, float f, IText iText, boolean z) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.text = text;
        this.textColorRes = i;
        this.textSize = f;
        this.touchText = iText;
        this.enableAnchorPanelEntrance = z;
    }
}
