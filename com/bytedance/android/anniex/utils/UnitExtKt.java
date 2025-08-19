package com.bytedance.android.anniex.utils;

import android.util.TypedValue;
import com.GlobalProxyLancet;

/* loaded from: classes14.dex */
public final class UnitExtKt {
    public static final float LIZ(float f) {
        return TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final int LIZIZ(int i) {
        return (int) TypedValue.applyDimension(1, i, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final int getDp2px(float f) {
        return (int) ((f * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final int getPx2dp(float f) {
        return (int) ((f / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }
}
