package X;

import android.content.Context;
import android.view.SurfaceView;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0lrV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1378300lrV {
    public static int LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static float LJ;
    public static float LJFF;
    public static float LJI;

    @JvmStatic
    public static final void LIZ(SurfaceView surfaceView, int[] videoInitSize, boolean z, boolean z2) {
        float f;
        float f2;
        Intrinsics.checkNotNullParameter(videoInitSize, "videoInitSize");
        if (surfaceView == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = surfaceView.getLayoutParams();
        Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.FrameLayout.LayoutParams");
        FrameLayout.LayoutParams layoutParams2 = (FrameLayout.LayoutParams) layoutParams;
        LIZ = layoutParams2.height;
        LIZIZ = layoutParams2.width;
        LIZJ = layoutParams2.leftMargin;
        LIZLLL = layoutParams2.topMargin;
        LJ = videoInitSize[1];
        Context context = surfaceView.getContext();
        int iLIZJ = (C706770RhA.LIZJ(context) - C706770RhA.LJIILIIL(context)) - C706770RhA.LJFF(context);
        if (z) {
            f = 258.0f;
        } else {
            f = 224.0f;
        }
        float fLIZ = iLIZJ - C04AB.LIZ(context, f + 56.0f);
        float fCoerceAtMost = RangesKt___RangesKt.coerceAtMost(fLIZ, LJ);
        float f3 = LJ;
        LJFF = fCoerceAtMost / f3;
        if (f3 < fLIZ) {
            f2 = (fLIZ - f3) / 2;
        } else {
            f2 = 0.0f;
        }
        float fLIZ2 = ((((LIZ - fCoerceAtMost) / 2) - C04AB.LIZ(context, 56.0f)) - f2) + LIZLLL;
        LJI = fLIZ2;
        if (z2) {
            LJI = fLIZ2 + C0WQY.LIZ(10.0f);
        }
    }
}
