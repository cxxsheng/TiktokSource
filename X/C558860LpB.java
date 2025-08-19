package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LpB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C558860LpB {
    public static final Looper LIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();

    @JvmStatic
    public static final Looper LIZ() {
        Looper looper = LIZ;
        if (looper == null) {
            Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
            Intrinsics.checkNotNullExpressionValue(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper, "getMainLooper(...)");
            return looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper;
        }
        return looper;
    }
}
