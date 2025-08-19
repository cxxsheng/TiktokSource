package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19tm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21726719tm implements InterfaceC21721119ss {
    @Override // X.InterfaceC21721119ss
    public final void LIZ() {
        C21720919sq.LIZJ(this);
        final C21725119tW c21725119tW = C21728319u2.LIZ;
        c21725119tW.getClass();
        C462750HyY.LIZ(new Runnable() { // from class: X.19tc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                try {
                    C21725119tW c21725119tW2 = c21725119tW;
                    c21725119tW2.getClass();
                    System.currentTimeMillis();
                    c21725119tW2.LIZ(C21725019tV.LIZIZ(c21725119tW2.LIZ));
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.ug.sd.clipboard_handler.ClipboardHelper$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    C21722019t1.LIZ(null, "", "", false);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                }
            }
        });
    }
}
