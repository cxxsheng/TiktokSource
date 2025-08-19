package X;

import com.GlobalProxyLancet;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02LG, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02LG {
    public static C02LF LIZ = new C02LF() { // from class: X.02LH
        @Override // X.C02LF
        public final void onLog(String message) {
            Intrinsics.checkNotNullParameter(message, "message");
        }

        @Override // X.C02LF
        public final void LIZ(String message, Throwable throwable) {
            Intrinsics.checkNotNullParameter(message, "message");
            Intrinsics.checkNotNullParameter(throwable, "throwable");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(throwable);
        }
    };

    public static void LIZ(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        LIZ.onLog(message);
    }
}
