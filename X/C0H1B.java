package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.optimizer.live.sdk.dns.DnsOptimizer;
import java.util.concurrent.Callable;

/* renamed from: X.0H1B, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0H1B implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Callable a;
    public final /* synthetic */ C0H1D b;
    public final /* synthetic */ DnsOptimizer c;

    @Override // java.lang.Runnable
    public final void run() throws Exception {
        boolean z;
        final Object objCall;
        synchronized (this.c.mInFlightTasks) {
            if (!this.c.mInFlightTasks.contains(this.a)) {
                z = true;
            } else {
                z = false;
            }
        }
        if (z) {
            return;
        }
        try {
            objCall = this.a.call();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.optimizer.l.sd.dn.DnsOptimizer$8", "ru", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            objCall = null;
        }
        this.c.uiHandler.post(new Runnable() { // from class: X.0H1C
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                boolean z2;
                synchronized (this.b.c.mInFlightTasks) {
                    C0H1B c0h1b = this.b;
                    if (!c0h1b.c.mInFlightTasks.remove(c0h1b.a)) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                }
                if (z2) {
                    return;
                }
                this.b.b.call(objCall);
            }
        });
    }

    public C0H1B(DnsOptimizer dnsOptimizer, Callable callable, C0H1D c0h1d) {
        this.c = dnsOptimizer;
        this.a = callable;
        this.b = c0h1d;
    }
}
