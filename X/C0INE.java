package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.0INE, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0INE {
    public final ReentrantLock LIZ;
    public final Condition LIZIZ;
    public Boolean LIZJ;

    public C0INE() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.LIZ = reentrantLock;
        this.LIZIZ = reentrantLock.newCondition();
    }

    public final Boolean LIZIZ() {
        ReentrantLock reentrantLock = this.LIZ;
        reentrantLock.lock();
        while (this.LIZJ == null) {
            try {
                try {
                    this.LIZIZ.await(200L, TimeUnit.MILLISECONDS);
                } catch (InterruptedException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.uti.blo12", "wadon1", "java/lang/InterruptedException", ProfileManager.VERSION);
                }
            } finally {
                reentrantLock.unlock();
            }
        }
        return this.LIZJ;
    }

    public final void LIZ(boolean z) {
        ReentrantLock reentrantLock = this.LIZ;
        reentrantLock.lock();
        try {
            if (this.LIZJ == null) {
                this.LIZJ = Boolean.valueOf(z);
                this.LIZIZ.signalAll();
            }
        } finally {
            reentrantLock.unlock();
        }
    }
}
