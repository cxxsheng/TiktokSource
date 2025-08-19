package com.bytedance.android.ec.core.utils;

import android.util.TypedValue;
import com.bytedance.commerce.base.context.ApplicationUtil;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class DimensUtilKt {
    public static final float getDpFloat(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return TypedValue.applyDimension(1, number.floatValue(), ApplicationUtil.INSTANCE.getApplication().getResources().getDisplayMetrics());
    }

    public static final float getSpFloat(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return TypedValue.applyDimension(2, number.floatValue(), ApplicationUtil.INSTANCE.getApplication().getResources().getDisplayMetrics());
    }
}
