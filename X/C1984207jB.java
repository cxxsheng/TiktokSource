package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07jB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1984207jB {
    public static void LIZ(Runnable r) {
        Intrinsics.checkNotNullParameter(r, "r");
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            r.run();
        } else {
            C1984107jA.LIZ.post(r);
        }
    }
}
