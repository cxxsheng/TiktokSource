package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XN2, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0XN2 {
    public static final int LIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return (int) ((number.floatValue() * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density) + 0.5f);
    }

    public static final float LIZIZ(Number number) {
        Intrinsics.checkNotNullParameter(number, "<this>");
        return number.floatValue() * GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
    }
}
