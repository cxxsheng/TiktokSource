package X;

import Y.AObjectS333S0100000_44;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.shortvideo.UploadAuthKeyConfig;
import com.ss.android.ugc.aweme.shortvideo.model.VideoCreation;
import com.ss.android.ugc.aweme.shortvideo.monitor.CreativeMonitorExperiment;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

/* renamed from: X.18qO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class CallableC21450918qO implements Callable<VideoCreation> {
    public final Lock a;
    public final Condition b;
    public final AtomicReference<UploadAuthKeyConfig> c;
    public final AtomicReference<Throwable> d;

    public CallableC21450918qO() {
        ReentrantLock reentrantLock = new ReentrantLock();
        this.a = reentrantLock;
        this.b = reentrantLock.newCondition();
        this.c = new AtomicReference<>(null);
        this.d = new AtomicReference<>(null);
    }

    @Override // java.util.concurrent.Callable
    public final VideoCreation call() throws Exception {
        ((ReentrantLock) this.a).lock();
        try {
            try {
                C1382910lyw.LJI(new AObjectS333S0100000_44(this, 22), new AObjectS333S0100000_44(this, 23), false);
                if (this.c.get() == null && this.d.get() == null) {
                    this.b.await();
                }
            } catch (InterruptedException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sho.UploaderService$1", "cal", "java/lang/InterruptedException", ProfileManager.VERSION);
                C1G59.LJIIIIZZ(C530450KkS.LIZIZ, "AuthKeyCenter InterruptedException", e);
                Throwable th = new Throwable();
                CreativeMonitorExperiment creativeMonitorExperiment = CreativeMonitorExperiment.LIZ;
                EnsureManager.ensureNotReachHere(th, "AuthKeyCenter InterruptedException");
                ThreadMethodProxy.currentThread().interrupt();
            }
            ((ReentrantLock) this.a).unlock();
            if (this.d.get() != null) {
                if (this.d.get() instanceof Exception) {
                    throw this.d.get();
                }
                throw new Exception(this.d.get().getMessage(), this.d.get());
            }
            if (this.c.get() != null) {
                return this.c.get();
            }
            throw new Exception("null result");
        } catch (Throwable th2) {
            ((ReentrantLock) this.a).unlock();
            throw th2;
        }
    }
}
