package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0h4g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1194270h4g {
    public final InterfaceC1194460h4z LIZ;
    public int LIZIZ = C2201991Azy.LJ().LIZ("mall_search_height_ab", MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 40, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
    public int LIZJ = C2201991Azy.LJ().LIZ("mall_simple_tool_area_height_ab", MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 72, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));

    public static int LIZIZ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LIZLLL() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 50, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int LIZ() {
        return this.LIZJ + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int LIZJ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) - this.LIZIZ;
    }

    public C1194270h4g(InterfaceC1194460h4z interfaceC1194460h4z) {
        this.LIZ = interfaceC1194460h4z;
    }
}
