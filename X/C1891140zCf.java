package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.common.logging.FLog;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.0zCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1891140zCf extends AbstractExecutorService {
    public static final Class<?> h = C1891140zCf.class;
    public final String a;
    public final Executor b;
    public final BlockingQueue<Runnable> d;
    public volatile int c = 1;
    public final RunnableC1891150zCg e = new Runnable() { // from class: X.0zCg
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            try {
                Runnable runnablePoll = this.a.d.poll();
                if (runnablePoll != null) {
                    runnablePoll.run();
                } else {
                    FLog.v(C1891140zCf.h, "%s: Worker has nothing to run", this.a.a);
                }
                int iDecrementAndGet = this.a.f.decrementAndGet();
                if (!this.a.d.isEmpty()) {
                    this.a.LIZ();
                } else {
                    FLog.v(C1891140zCf.h, "%s: worker finished; %d workers left", this.a.a, Integer.valueOf(iDecrementAndGet));
                }
            } catch (Throwable th) {
                int iDecrementAndGet2 = this.a.f.decrementAndGet();
                if (!this.a.d.isEmpty()) {
                    this.a.LIZ();
                    throw th;
                }
                FLog.v(C1891140zCf.h, "%s: worker finished; %d workers left", this.a.a, Integer.valueOf(iDecrementAndGet2));
                throw th;
            }
        }
    };
    public final AtomicInteger f = new AtomicInteger(0);
    public final AtomicInteger g = new AtomicInteger(0);

    @Override // java.util.concurrent.ExecutorService
    public final boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public final void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        throw new UnsupportedOperationException();
    }

    public final void LIZ() {
        int i = this.f.get();
        while (i < this.c) {
            int i2 = i + 1;
            boolean zCompareAndSet = this.f.compareAndSet(i, i2);
            Class<?> cls = h;
            if (zCompareAndSet) {
                FLog.v(cls, "%s: starting worker %d of %d", this.a, Integer.valueOf(i2), Integer.valueOf(this.c));
                this.b.execute(this.e);
                return;
            } else {
                FLog.v(cls, "%s: race in startWorkerIfNeeded; retrying", this.a);
                i = this.f.get();
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable != null) {
            if (this.d.offer(runnable)) {
                int size = this.d.size();
                int i = this.g.get();
                if (size > i && this.g.compareAndSet(i, size)) {
                    FLog.v(h, "%s: max pending work in queue = %d", this.a, Integer.valueOf(size));
                }
                LIZ();
                return;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.a);
            sb.append(" queue is full, size=");
            sb.append(this.d.size());
            throw new RejectedExecutionException(StringBuilderCache.release(sb));
        }
        throw new NullPointerException("runnable parameter is null");
    }

    @Override // java.util.concurrent.ExecutorService
    public final boolean awaitTermination(long j, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0zCg] */
    public C1891140zCf(String str, Executor executor, BlockingQueue blockingQueue) {
        this.a = str;
        this.b = executor;
        this.d = blockingQueue;
    }
}
