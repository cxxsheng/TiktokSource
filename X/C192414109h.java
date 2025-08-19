package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.AvailableWindowSize;
import com.bytedance.dux.window.bean.BreakPointClass;
import kotlin.Pair;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.109h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192414109h {
    public static int LIZ = -1;
    public static BreakPointClass LIZIZ;
    public static AvailableWindowSize LIZJ;
    public static Pair<Float, Float> LIZLLL;
    public static int LJ;

    static {
        InterfaceC192417109k.LIZ.getClass();
        LIZIZ = C192418109l.LIZIZ;
        LIZJ = new AvailableWindowSize(0.0f, 0.0f);
        Float fValueOf = Float.valueOf(-1.0f);
        LIZLLL = new Pair<>(fValueOf, fValueOf);
    }

    public static int LIZ() {
        int i;
        DuxWindowAdaptManager.INSTANCE.getClass();
        BreakPointClass breakPointClassLJIIIZ = DuxWindowAdaptManager.LJIIIZ();
        if (!Intrinsics.areEqual(LIZIZ, breakPointClassLJIIIZ)) {
            LIZIZ = breakPointClassLJIIIZ;
            C109B c109bLIZIZ = LIZIZ(breakPointClassLJIIIZ);
            C815570VsG c815570VsG = c109bLIZIZ.LIZJ;
            if (c815570VsG != null) {
                i = c815570VsG.LIZ;
            } else {
                i = breakPointClassLJIIIZ.LIZIZ.LIZ / c109bLIZIZ.LIZ;
            }
            LIZ = i;
        }
        return LIZ;
    }

    @JvmStatic
    public static final Pair<Float, Float> LIZJ(BreakPointClass currentWindowSizeClass) {
        float f;
        Intrinsics.checkNotNullParameter(currentWindowSizeClass, "currentWindowSizeClass");
        DuxWindowAdaptManager.INSTANCE.getClass();
        AvailableWindowSize availableWindowSizeLJI = DuxWindowAdaptManager.LJI(null);
        if (LIZJ.getWidth() != availableWindowSizeLJI.getWidth()) {
            LIZJ = availableWindowSizeLJI;
            C109B c109bLIZIZ = LIZIZ(currentWindowSizeClass);
            float fLJFF = DuxWindowAdaptManager.LJFF(null);
            C815570VsG c815570VsG = c109bLIZIZ.LIZJ;
            if (c815570VsG == null) {
                f = (c109bLIZIZ.LIZ * fLJFF) + ((r1 - 1) * currentWindowSizeClass.LIZIZ.LIZIZ);
            } else {
                int i = c815570VsG.LIZJ;
                int i2 = c815570VsG.LIZIZ;
                f = (availableWindowSizeLJI.LIZJ - ((i * 2) + ((r3 - 1) * i2))) / c815570VsG.LIZ;
            }
            float fRoundToInt = (0.5621469f * f) + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 88, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            LJ = (int) fRoundToInt;
            LIZLLL = new Pair<>(Float.valueOf(f), Float.valueOf(fRoundToInt));
        }
        return LIZLLL;
    }

    @JvmStatic
    public static final C109B LIZIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        if (!Intrinsics.areEqual(windowSize, BreakPointClass.LIZJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJ)) {
            if (!Intrinsics.areEqual(windowSize, BreakPointClass.LJFF) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJI) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJII) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIZ)) {
                if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ)) {
                    return new C109B(10, new C815570VsG(3, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))), 2);
                }
                if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) {
                    return new C109B(8, null, 6);
                }
                return new C109B(12, null, 6);
            }
            return new C109B(6, null, 6);
        }
        return new C109B(12, null, 6);
    }
}
