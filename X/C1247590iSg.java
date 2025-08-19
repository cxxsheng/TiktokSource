package X;

import com.GlobalProxyLancet;
import java.lang.Thread;
import java.util.Map;

/* renamed from: X.0iSg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247590iSg implements Thread.UncaughtExceptionHandler {
    public static final C1247590iSg LIZ = new C1247590iSg();

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public final void uncaughtException(Thread thread, Throwable th) {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        C1247580iSf.LIZIZ(new C1247740iSv(thread, th, "DefaultUncaughtExceptionHandler", (Map) null, 24));
    }
}
