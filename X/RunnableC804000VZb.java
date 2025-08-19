package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0VZb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class RunnableC804000VZb implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ AbstractC803990VZa a;

    @Override // java.lang.Runnable
    public final void run() {
        try {
            final AbstractC803990VZa abstractC803990VZa = this.a;
            final Object objLIZ = abstractC803990VZa.LIZ();
            AbstractC803990VZa.LIZIZ.post(new Runnable() { // from class: X.0VZf
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    abstractC803990VZa.LIZIZ(objLIZ);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.sav8.asy.Command$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public RunnableC804000VZb(AbstractC803990VZa abstractC803990VZa) {
        this.a = abstractC803990VZa;
    }
}
