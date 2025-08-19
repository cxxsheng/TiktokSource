package com.bytedance.android.ec.hybrid.list.util;

import android.content.Context;
import android.graphics.Point;
import android.view.Display;
import android.view.WindowManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ECDensityUtil {
    public static final ECDensityUtil INSTANCE = new ECDensityUtil();
    public static int LIZ = -1;

    public static float LJFF(Context context) {
        int iLJ = LJ(context);
        if (iLJ == 0) {
            return 1.0f;
        }
        return (iLJ / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) / 375;
    }

    public final int getDp(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) (number.doubleValue() * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density);
    }

    public static int LJ(Context context) {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        try {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            Point point = new Point();
            if (defaultDisplay != null) {
                defaultDisplay.getRealSize(point);
                LIZ = point.x;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.hy.lis.uti.ecd10", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static float LIZIZ(Number number, Context context) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return ((number.floatValue() * LJ(context)) / 375) / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }

    public static int LIZJ(Number number, Context context, boolean z) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        if (z) {
            return Math.round((number.floatValue() * LJ(context)) / 375);
        }
        return (int) ((number.floatValue() * LJ(context)) / 375);
    }

    public final int LIZ(Number number, Context context, Boolean bool) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            return getDp(Float.valueOf((number.floatValue() * (LJ(context) / GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density)) / 375));
        }
        return getDp(number);
    }
}
