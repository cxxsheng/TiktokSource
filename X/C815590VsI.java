package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.ss.android.ugc.aweme.pad_impl.channel.child.config.GridVajraInteractType;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0VsI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815590VsI {
    public static int LIZ = 5;

    @JvmStatic
    public static final C109A LIZ(BreakPointClass windowSize) {
        Intrinsics.checkNotNullParameter(windowSize, "windowSize");
        if (!Intrinsics.areEqual(windowSize, BreakPointClass.LIZJ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJ)) {
            if (Intrinsics.areEqual(windowSize, BreakPointClass.LJFF)) {
                return new C109A(GridVajraInteractType.HORIZONTAL_SCROLL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), UserPublishActiveness.INVALID_VALUE, null);
            }
            if (!Intrinsics.areEqual(windowSize, BreakPointClass.LJI) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJII) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIIZZ) && !Intrinsics.areEqual(windowSize, BreakPointClass.LJIIIZ)) {
                if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJ)) {
                    return new C109A(GridVajraInteractType.NESTED_GRID, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 7, new C815570VsG(5, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                if (Intrinsics.areEqual(windowSize, BreakPointClass.LJIIJJI)) {
                    return new C109A(GridVajraInteractType.NESTED_GRID, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 8, new C815570VsG(5, 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 60, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
                }
                return new C109A(GridVajraInteractType.HORIZONTAL_SCROLL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), UserPublishActiveness.INVALID_VALUE, null);
            }
            return new C109A(GridVajraInteractType.NESTED_GRID, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 80, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 6, new C815570VsG(5, 0, 0));
        }
        return new C109A(GridVajraInteractType.HORIZONTAL_SCROLL, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 64, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), UserPublishActiveness.INVALID_VALUE, null);
    }
}
