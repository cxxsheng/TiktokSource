package X;

import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.CountDownLatch;

/* renamed from: X.0D3Q, reason: invalid class name */
/* loaded from: classes53.dex */
public abstract class C0D3Q {
    public int LIZ;
    public final CountDownLatch LIZIZ;
    public volatile boolean LIZJ;
    public volatile boolean LIZLLL;

    public abstract void LIZLLL();

    public boolean LIZJ() {
        return this.LIZJ;
    }

    public C0D3Q() {
        this(3);
    }

    public final void LIZIZ() {
        if (!this.LIZLLL && !LIZJ()) {
            LIZLLL();
            this.LIZLLL = true;
            CountDownLatch countDownLatch = this.LIZIZ;
            if (countDownLatch != null) {
                countDownLatch.countDown();
            }
        }
    }

    public C0D3Q(int i) {
        CountDownLatch countDownLatch;
        this.LIZ = i;
        if (i == -1) {
            countDownLatch = new CountDownLatch(1);
        } else {
            countDownLatch = null;
        }
        this.LIZIZ = countDownLatch;
    }

    public static boolean LIZ(C328320CnD c328320CnD) throws InterruptedException {
        if (c328320CnD.LIZLLL) {
            return true;
        }
        if (c328320CnD.LIZJ) {
            return false;
        }
        try {
            CountDownLatch countDownLatch = c328320CnD.LIZIZ;
            if (countDownLatch != null) {
                countDownLatch.await();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.anc.pdp22", "awa1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return c328320CnD.LIZLLL;
    }
}
