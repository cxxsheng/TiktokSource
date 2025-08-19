package X;

import android.view.View;
import com.bytedance.ies.ugc.aweme.commercialize.splash.util.SplashAdLogger;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.07hp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1975807hp {
    @JvmStatic
    public static final void LIZIZ(C21337418Vl c21337418Vl, View... views) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(views, "views");
        if (views.length == 0) {
            return;
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processItemsSafely:");
        Boolean boolValueOf2 = null;
        if (c21337418Vl != null) {
            boolValueOf = Boolean.valueOf(c21337418Vl.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(' ');
        if (c21337418Vl != null) {
            boolValueOf2 = Boolean.valueOf(c21337418Vl.LIZIZ);
        }
        sb.append(boolValueOf2);
        splashAdLogger.i("SplashAdUtil", StringBuilderCache.release(sb));
        if (c21337418Vl != null && c21337418Vl.LIZ && c21337418Vl.LIZIZ) {
            for (View view : views) {
                if (view != null) {
                    TimonTransmit.android_view_View_postDelayed(view, new RunnableC915503bC(view), 260L);
                }
            }
        }
    }

    @JvmStatic
    public static final void LIZ(C21337418Vl c21337418Vl, View... views) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(views, "views");
        boolean z = true;
        int i = 0;
        if (views.length == 0) {
            return;
        }
        SplashAdLogger splashAdLogger = SplashAdLogger.COMMON;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("processItems:");
        Boolean boolValueOf2 = null;
        if (c21337418Vl != null) {
            boolValueOf = Boolean.valueOf(c21337418Vl.LIZ);
        } else {
            boolValueOf = null;
        }
        sb.append(boolValueOf);
        sb.append(' ');
        if (c21337418Vl != null) {
            boolValueOf2 = Boolean.valueOf(c21337418Vl.LIZIZ);
        }
        sb.append(boolValueOf2);
        splashAdLogger.i("SplashAdUtil", StringBuilderCache.release(sb));
        if (c21337418Vl == null || !c21337418Vl.LIZ) {
            z = false;
        }
        if (z) {
            if (c21337418Vl.LIZIZ) {
                int length = views.length;
                while (i < length) {
                    View view = views[i];
                    if (view != null && view.getVisibility() != 8) {
                        TimonTransmit.android_view_View_postDelayed(view, new RunnableC915503bC(view), 260L);
                    }
                    i++;
                }
                return;
            }
            int length2 = views.length;
            while (i < length2) {
                View view2 = views[i];
                if (view2 != null && view2.getVisibility() != 8) {
                    view2.setVisibility(4);
                }
                i++;
            }
            return;
        }
        for (View view3 : views) {
            if (view3 != null && view3.getVisibility() != 8) {
                view3.setVisibility(0);
                view3.setAlpha(1.0f);
            }
        }
    }
}
