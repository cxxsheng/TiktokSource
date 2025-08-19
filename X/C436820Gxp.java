package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gxp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436820Gxp {
    public final int LIZ;
    public final BlockingQueue<Runnable> LIZIZ;
    public final TransmitThreadPoolExecutor LIZJ;

    public final synchronized void LIZIZ() {
        Runnable runnable;
        if (!this.LIZIZ.isEmpty() && this.LIZJ.getActiveCount() < this.LIZ && (runnable = (Runnable) ((LinkedBlockingQueue) this.LIZIZ).poll()) != null) {
            this.LIZJ.execute(runnable);
        }
    }

    public final synchronized void LIZ(InterfaceRunnableC436830Gxq task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (((LinkedBlockingQueue) this.LIZIZ).remainingCapacity() > 0) {
            ((LinkedBlockingQueue) this.LIZIZ).put(task);
            LIZIZ();
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Task queue is full, task: ");
            sb.append(task.ao());
            sb.append(" dropped");
            throw new IllegalStateException(StringBuilderCache.release(sb));
        }
    }

    public C436820Gxp(int i, int i2) {
        this.LIZ = i;
        LinkedBlockingQueue linkedBlockingQueue = new LinkedBlockingQueue(i2);
        this.LIZIZ = linkedBlockingQueue;
        this.LIZJ = new TransmitThreadPoolExecutor(i, i, 0L, TimeUnit.MILLISECONDS, linkedBlockingQueue, new ThreadFactory() { // from class: X.0GuS
            public final String a = "liveai-anchor-vision-thread";
            public final AtomicInteger b = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable r) {
                Intrinsics.checkNotNullParameter(r, "r");
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.a);
                sb.append('-');
                sb.append(this.b.incrementAndGet());
                return new TransmitThread(r, StringBuilderCache.release(sb));
            }
        });
    }
}
