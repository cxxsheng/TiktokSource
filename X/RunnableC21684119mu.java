package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.19mu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class RunnableC21684119mu implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ C21684619mz a;

    @Override // java.lang.Runnable
    public final void run() throws InterruptedException {
        C21684619mz c21684619mz = this.a;
        c21684619mz.getClass();
        while (true) {
            try {
                C1104700ekD c1104700ekDTake = c21684619mz.LIZJ.LIZIZ.take();
                if (c1104700ekDTake != null) {
                    c21684619mz.LIZLLL.LIZ(c1104700ekDTake);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.sta4.StatisticLogger$Consumer", "loo", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public RunnableC21684119mu(C21684619mz c21684619mz) {
        this.a = c21684619mz;
    }
}
