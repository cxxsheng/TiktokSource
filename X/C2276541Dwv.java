package X;

import android.content.Context;
import android.graphics.Insets;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import androidx.core.view.WindowInsetsCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsNewNavigationBar;
import com.ss.android.ugc.aweme.property.StudioCreateCameraSpecificationsRecord;
import com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dwv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276541Dwv {
    public static final int LIZ = C423810Gcq.LIZ(81.0d);
    public static final int LIZIZ = C423810Gcq.LIZ(11.0d);
    public static final int LIZJ = C423810Gcq.LIZ(12.0d);

    public static int LIZ() {
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            return LIZIZ;
        }
        return 0;
    }

    public static int LIZJ() {
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            return LIZ;
        }
        return C423810Gcq.LIZ(54.0d);
    }

    public static int LIZIZ() {
        if (StudioCreateCameraSpecificationsRecord.LIZ()) {
            return LIZJ;
        }
        return C423810Gcq.LIZ(33.0d);
    }

    public static boolean LIZLLL(Context context) {
        if (context == null) {
            return false;
        }
        if (!StudioCreateCameraSpecificationsRecord.LIZ()) {
            return true;
        }
        return !LJ(context);
    }

    public static boolean LJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (StudioCreateCameraSpecificationsNewNavigationBar.LIZ() && (C442330HGa.LJIIIIZZ() || "OnePlus".equalsIgnoreCase(Build.MANUFACTURER))) {
            Object systemService = context.getSystemService("window");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            WindowManager windowManager = (WindowManager) systemService;
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics currentWindowMetrics = windowManager.getCurrentWindowMetrics();
                Intrinsics.checkNotNullExpressionValue(currentWindowMetrics, "getCurrentWindowMetrics(...)");
                Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars());
                Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
                int iHeight = (currentWindowMetrics.getBounds().height() - insetsIgnoringVisibility.top) - insetsIgnoringVisibility.bottom;
                int iHeight2 = currentWindowMetrics.getBounds().height();
                C530450KkS c530450KkS = C530450KkS.LIZIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hasNavigationBarByCalculate: realHeight=");
                sb.append(iHeight2);
                sb.append(", usableHeight=");
                sb.append(iHeight);
                sb.append(", insets=");
                sb.append(insetsIgnoringVisibility);
                ToolsLogUtil.i(c530450KkS, StringBuilderCache.release(sb));
                if (iHeight2 - iHeight <= 0) {
                    return false;
                }
            } else {
                DisplayMetrics displayMetrics = new DisplayMetrics();
                DisplayMetrics displayMetrics2 = new DisplayMetrics();
                windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
                windowManager.getDefaultDisplay().getMetrics(displayMetrics2);
                int i = displayMetrics.heightPixels;
                int i2 = displayMetrics2.heightPixels;
                C530450KkS c530450KkS2 = C530450KkS.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("hasNavigationBarByCalculate: realHeight=");
                sb2.append(i);
                sb2.append(", usableHeight=");
                sb2.append(i2);
                ToolsLogUtil.i(c530450KkS2, StringBuilderCache.release(sb2));
                if (i - i2 <= 0) {
                    return false;
                }
            }
        } else {
            if (Build.VERSION.SDK_INT >= 30) {
                WindowMetrics windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context);
                if (windowMetricsLJIILJJIL == null) {
                    return false;
                }
                return windowMetricsLJIILJJIL.getWindowInsets().isVisible(WindowInsetsCompat.Type.navigationBars());
            }
            if (C706770RhA.LJFF(context) <= 0) {
                return false;
            }
        }
        return true;
    }
}
