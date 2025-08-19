package X;

import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Scheduler;
import io.reactivex.internal.schedulers.ExecutorScheduler;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

/* renamed from: X.0zZf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905400zZf extends Scheduler {
    public static final C1905400zZf a = new C1905400zZf();
    public static final TransmitHandler b;
    public static final LinkedBlockingQueue<Runnable> c;
    public static volatile boolean d;

    @Override // io.reactivex.Scheduler
    public final AbstractC1633840sVf createWorker() {
        return new ExecutorScheduler.ExecutorWorker(new Executor() { // from class: X.0zZg
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                LinkedBlockingQueue<Runnable> linkedBlockingQueue = C1905400zZf.c;
                linkedBlockingQueue.offer(runnable);
                C1905400zZf.a.getClass();
                if (C1905400zZf.d) {
                    C1905400zZf.b.post(new Runnable() { // from class: X.0zZp
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1905400zZf.a.LIZ(true);
                        }
                    });
                    return;
                }
                final Runnable runnablePoll = linkedBlockingQueue.poll();
                if (runnablePoll == null) {
                    return;
                }
                C1905400zZf.d = true;
                AsyncStackHandler.postAtFrontOfQueue(C1905400zZf.b, new Runnable() { // from class: X.0zZb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1916390zrO c1916390zrO = C1916390zrO.LIZ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("插入开始执行 hash:");
                        sb.append(runnablePoll.hashCode());
                        c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
                        runnablePoll.run();
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("【Done】插入执行 hash:");
                        sb2.append(runnablePoll.hashCode());
                        c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb2));
                        C1905400zZf.a.LIZ(false);
                    }
                });
            }
        }, true);
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AtFrontOfQueueMainScheduler_<clinit>_handler");
        b = transmitHandler;
        c = new LinkedBlockingQueue<>();
    }

    public final void LIZ(boolean z) {
        Runnable runnablePoll = c.poll();
        if (runnablePoll != null) {
            C1916390zrO c1916390zrO = C1916390zrO.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("插入开始执行 inPost:");
            sb.append(z);
            sb.append(" hash:");
            sb.append(runnablePoll.hashCode());
            c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb));
            runnablePoll.run();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("【Done】插入执行 inPost:");
            sb2.append(z);
            sb2.append(" hash:");
            sb2.append(runnablePoll.hashCode());
            c1916390zrO.d("DitoChunkFrontExp", StringBuilderCache.release(sb2));
            LIZ(false);
            return;
        }
        d = false;
    }
}
