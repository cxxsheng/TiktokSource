package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointClass;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.109e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C192411109e {
    @JvmStatic
    public static final C0WHD LIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        BreakPointClass breakPointClass = BreakPointClass.LIZJ;
        if (!Intrinsics.areEqual(windowSize, BreakPointClass.LIZJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJ)) {
            if (!Intrinsics.areEqual(windowSize, BreakPointClass.LJFF) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJI) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJII) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIZ)) {
                if (!Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) {
                    return new C0WHD(20.0f, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
                return new C0WHD(24.0f, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
            }
            return new C0WHD(20.0f, true, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        return new C0WHD(20.0f, false, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    }
}
