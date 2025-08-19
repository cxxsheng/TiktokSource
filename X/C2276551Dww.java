package X;

import android.app.Application;
import android.content.Context;
import android.graphics.Insets;
import android.graphics.Rect;
import android.os.Build;
import android.view.WindowInsets;
import android.view.WindowMetrics;
import com.ss.android.ugc.aweme.adaptation.AVScreenAdaptPresenter;
import com.ss.android.ugc.aweme.utils.ActivityStack;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dww, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2276551Dww implements InterfaceC736660SoH {
    public static final C2276551Dww LIZ = new C2276551Dww();

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZIZ(C736530So4 context) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        C736460Snx c736460Snx = context.LIZJ;
        int i2 = c736460Snx.LIZJ;
        int i3 = c736460Snx.LIZLLL;
        float f = i3;
        if (i2 / f > 0.5625f) {
            i = (int) ((f / 16) * 9);
        } else {
            i = i2;
        }
        int i4 = (i2 - i) / 2;
        return new C736460Snx(i, i3, i4, 0, i4, context.LIZIZ, "optimized_9_16", 0);
    }

    @Override // X.InterfaceC736660SoH
    public final C736460Snx LIZ(C736530So4 context) {
        int iLIZJ;
        WindowMetrics windowMetricsLJIILJJIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Application application = context.LIZ;
        int iLJIIIZ = C706770RhA.LJIIIZ(application);
        Context previousActivity = ActivityStack.getPreviousActivity();
        if (previousActivity == null && (previousActivity = ActivityStack.getValidTopActivity()) == null) {
            previousActivity = C2268221DjV.LIZIZ();
        }
        int iLJFF = C706770RhA.LJFF(previousActivity);
        if (Build.VERSION.SDK_INT >= 30 && (windowMetricsLJIILJJIL = C706770RhA.LJIILJJIL(application)) != null) {
            WindowInsets windowInsets = windowMetricsLJIILJJIL.getWindowInsets();
            Intrinsics.checkNotNullExpressionValue(windowInsets, "getWindowInsets(...)");
            Rect bounds = windowMetricsLJIILJJIL.getBounds();
            Intrinsics.checkNotNullExpressionValue(bounds, "getBounds(...)");
            Insets insetsIgnoringVisibility = windowInsets.getInsetsIgnoringVisibility(WindowInsets.Type.navigationBars() | WindowInsets.Type.displayCutout());
            Intrinsics.checkNotNullExpressionValue(insetsIgnoringVisibility, "getInsetsIgnoringVisibility(...)");
            iLIZJ = bounds.height();
            iLJFF = insetsIgnoringVisibility.bottom;
        } else {
            iLIZJ = C706770RhA.LIZJ(application);
        }
        int i = iLIZJ - iLJFF;
        int iLJIILIIL = C706770RhA.LJIILIIL(application);
        AVScreenAdaptPresenter aVScreenAdaptPresenter = AVScreenAdaptPresenter.LIZ;
        int iLJIILJJIL = aVScreenAdaptPresenter.LJIILJJIL(null);
        Context previousActivity2 = ActivityStack.getPreviousActivity();
        if (previousActivity2 == null && (previousActivity2 = ActivityStack.getValidTopActivity()) == null) {
            previousActivity2 = C2268221DjV.LIZIZ();
        }
        aVScreenAdaptPresenter.LJFF(C706770RhA.LJFF(previousActivity2));
        switch (aVScreenAdaptPresenter.LJIIIZ()) {
            case 1:
            case 4:
                return new C736460Snx(iLJIIIZ, (i - iLJIILIIL) - iLJIILJJIL, 0, iLJIILIIL, 0, context.LIZIZ, "insert_nothing", iLJIILJJIL);
            case 2:
            case 5:
                return new C736460Snx(iLJIIIZ, i - iLJIILJJIL, 0, 0, 0, context.LIZIZ, "insert_top", iLJIILJJIL);
            case 3:
            case 6:
                return new C736460Snx(iLJIIIZ, i - iLJIILIIL, 0, iLJIILIIL, 0, context.LIZIZ, "insert_bottom", 0);
            default:
                return new C736460Snx(iLJIIIZ, i, 0, 0, 0, context.LIZIZ, "insert_all", 0);
        }
    }
}
