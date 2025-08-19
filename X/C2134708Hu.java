package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08Hu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2134708Hu {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZIZ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LIZJ() {
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public static int LIZ(Context context) {
        float f = 167;
        Integer numMaxOrNull = ArraysKt___ArraysKt.maxOrNull(new int[]{(UIUtils.getScreenWidth(context) - LIZJ()) - (LIZIZ() * 2), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))});
        if (numMaxOrNull != null) {
            return numMaxOrNull.intValue();
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }
}
