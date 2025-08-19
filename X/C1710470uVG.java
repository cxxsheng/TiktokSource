package X;

import android.util.TypedValue;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.math.MathKt__MathJVMKt;
import t.TimonTransmit;

/* renamed from: X.0uVG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1710470uVG {
    public static void LIZ(final View view) {
        if (C568870MCs.LIZ && view != null) {
            TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0XVQ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    float f = 7;
                    C1065250dia.LIZ(view, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
                }
            });
        }
    }
}
