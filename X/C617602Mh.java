package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.tools.prefetch.IPrefetchLogger;

/* renamed from: X.02Mh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C617602Mh {
    public static IPrefetchLogger LIZ = new IPrefetchLogger() { // from class: X.02Mi
        @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
        public final void onLog(int i, String str) {
        }

        @Override // com.bytedance.ies.tools.prefetch.IPrefetchLogger
        public final void onLog(int i, String str, Throwable th) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    };

    public static void LIZ(String str) {
        LIZ.onLog(0, str);
    }

    public static void LIZIZ(String str) {
        LIZ.onLog(1, str);
    }

    public static void LIZJ(String str, Throwable th) {
        if (th == null) {
            LIZ.onLog(2, str);
        } else {
            LIZ.onLog(2, str, th);
        }
    }
}
