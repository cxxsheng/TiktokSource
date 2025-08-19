package com.bytedance.android.gamecp.base.gamedetail;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public interface CommonButtonConfig {

    public static final class DefaultImpls {
        public static int getButtonTextTypeface(CommonButtonConfig commonButtonConfig, Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            return 0;
        }
    }

    Integer getBackgroundColor(Context context);

    Drawable getBackgroundDrawable(Context context);

    String getButtonText(Context context);

    Integer getButtonTextColor(Context context);

    Rect getButtonTextPadding(Context context);

    float getButtonTextSizeSp(Context context);

    int getButtonTextTypeface(Context context);

    Integer getProcessViewColor(Context context);

    Integer getStrokeColor(Context context);

    Float getStrokeWidthDp(Context context);
}
