package X;

import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.commerce.base.context.ApplicationUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0Dtj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357840Dtj {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return MathKt__MathJVMKt.roundToInt((number.floatValue() * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final int LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) TypedValue.applyDimension(1, number.floatValue(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics());
    }

    public static final float LIZJ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return TypedValue.applyDimension(2, number.floatValue(), ApplicationUtil.INSTANCE.getApplication().getResources().getDisplayMetrics());
    }

    public static final Object LIZLLL(Number number) {
        boolean z;
        Intrinsics.checkNotNullParameter(number, "<this>");
        if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density == 0.0f) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            try {
                return Float.valueOf((float) Math.ceil(number.floatValue() / Math.max(1.0f, r2)));
            } catch (ArithmeticException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ext5.dim", "px2", "java/lang/ArithmeticException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return Unit.INSTANCE;
            }
        }
        return number;
    }
}
