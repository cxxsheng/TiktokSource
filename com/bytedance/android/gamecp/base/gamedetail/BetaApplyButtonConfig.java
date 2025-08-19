package com.bytedance.android.gamecp.base.gamedetail;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class BetaApplyButtonConfig implements CommonButtonConfig {
    public final String LIZ;
    public final CommonButtonUIStyle LIZIZ;
    public final float LIZJ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final String getButtonText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Rect getButtonTextPadding(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return null;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final float getButtonTextSizeSp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZJ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final int getButtonTextTypeface(Context context) {
        return CommonButtonConfig.DefaultImpls.getButtonTextTypeface(this, context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getBackgroundColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.getBackgroundColor(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.getBackgroundDrawable(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getButtonTextColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.getButtonTextColor(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getProcessViewColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.getProcessViewColor(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getStrokeColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.getStrokeColor(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Float getStrokeWidthDp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ.getStrokeWidthDp(context);
    }

    public BetaApplyButtonConfig(String buttonText, CommonButtonUIStyle btnUIStyle, float f) {
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(btnUIStyle, "btnUIStyle");
        this.LIZ = buttonText;
        this.LIZIZ = btnUIStyle;
        this.LIZJ = f;
    }
}
