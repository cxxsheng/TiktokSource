package X;

import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C846120X1b {
    public static final int LIZ(Context context) {
        WindowMetrics windowMetricsLJIILJJIL;
        Context previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity == null && (previousActivity = ActivityStack.getValidTopActivity()) == null) {
            previousActivity = C2268221DjV.LIZIZ();
        }
        int iLJFF = C706770RhA.LJFF(previousActivity);
        if (Build.VERSION.SDK_INT >= 30 && (windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(context)) != null) {
            WindowInsets windowInsets = windowMetricsLJIILJJIL.getWindowInsets();
            Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
            Rect bounds = windowMetricsLJIILJJIL.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            return bounds.height() - insetsIgnoringVisibility.bottom;
        }
        int iLIZJ = C706770RhA.LIZJ(context);
        return iLIZJ - iLJFF;
    }
}
