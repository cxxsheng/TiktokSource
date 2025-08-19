package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17HB, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17HB {
    public final ExecutorService LIZ;
    public final ReentrantLock LIZIZ;
    public final AtomicReference<C17HC> LIZJ;
    public final ConcurrentLinkedQueue<C17HC> LIZLLL;

    public C17HB(ExecutorService executor) {
        Intrinsics.checkNotNullParameter(executor, "executor");
        this.LIZ = executor;
        this.LIZIZ = new ReentrantLock();
        this.LIZJ = new AtomicReference<>();
        this.LIZLLL = new ConcurrentLinkedQueue<>();
    }

    public final void LIZ(C17HC c17hc) {
        C17HF<?, ?> c17hf;
        this.LIZIZ.lock();
        if (c17hc != null) {
            try {
                try {
                    this.LIZLLL.offer(c17hc);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.rev4.mul21.api.tas13", "trsch3ta", "java/lang/Exception", ProfileManager.VERSION);
                    ALogger.e("MsgTaskScheduler", "", e);
                    if (c17hc != null && (c17hf = c17hc.a) != null) {
                        C17HJ<?, ?, C17HF<?, ?>> c17hj = c17hf.LIZ;
                        C14SN c14sn = new C14SN(new Exception("Task cancel"));
                        c17hj.getClass();
                        c17hj.LIZLLL.transition(new C17HL(c14sn), null);
                    }
                }
            } finally {
                this.LIZIZ.unlock();
            }
        }
        C17HC c17hcPoll = this.LIZLLL.poll();
        if (c17hcPoll != null) {
            this.LIZJ.getAndSet(c17hcPoll);
            c17hcPoll.c = this.LIZ.submit(c17hcPoll);
        }
    }
}
