package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GJu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C417830GJu {
    public static final void LIZ(C694510R5y c694510R5y, C418330GLs c418330GLs) {
        Intrinsics.checkNotNullParameter(c694510R5y, "<this>");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            c694510R5y.LJI(c418330GLs);
        } else {
            c694510R5y.LJFF(c418330GLs);
        }
    }
}
