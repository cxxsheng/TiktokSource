package X;

import android.content.Context;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.dux.toast.DuxToast;
import kotlin.jvm.JvmStatic;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0890, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0890 {
    public static final int LIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 84, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    public static final int LIZIZ;

    static {
        MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 74, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        LIZIZ = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 32, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @JvmStatic
    public static final void LIZ(Context context, String str) {
        if (context != null && str != null && !StringsKt__StringsKt.isBlank(str)) {
            DuxToast.showText(context, str, 48, 0, LIZ, LIZIZ, 1);
        }
    }
}
