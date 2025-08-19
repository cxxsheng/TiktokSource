package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig;
import com.bytedance.android.gamecp.base.gamedetail.IUniversalBtnConfig;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08eY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2210308eY implements CommonButtonConfig {
    public final IUniversalBtnConfig LIZ;
    public final float LIZIZ;

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final float getButtonTextSizeSp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZIZ;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final int getButtonTextTypeface(Context context) {
        return CommonButtonConfig.DefaultImpls.getButtonTextTypeface(this, context);
    }

    public C2210308eY(IUniversalBtnConfig universalConfig) {
        Intrinsics.checkNotNullParameter(universalConfig, "universalConfig");
        this.LIZ = universalConfig;
        this.LIZIZ = 15.0f;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getBackgroundColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final String getButtonText(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return this.LIZ.getMainText(context);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getButtonTextColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Integer.valueOf(this.LIZ.getMainTextColor(context));
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getProcessViewColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Integer getStrokeColor(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return 0;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Float getStrokeWidthDp(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Float.valueOf(0.0f);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Rect getButtonTextPadding(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int iLIZIZ = C826900WPd.LIZIZ(6.0f);
        return new Rect(iLIZIZ, 0, iLIZIZ, 0);
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.CommonButtonConfig
    public final Drawable getBackgroundDrawable(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(C826900WPd.LIZIZ(8.0f));
        gradientDrawable.setColor(this.LIZ.getBackground(context));
        return gradientDrawable;
    }
}
