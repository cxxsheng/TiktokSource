package X;

import android.util.Pair;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;

/* renamed from: X.0HuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C460230HuU extends TransmitScheduledThreadPoolExecutor {
    public final Map<Integer, List<ScheduledFuture<?>>> a;
    public final Map<ScheduledFuture<?>, Pair<Integer, Boolean>> b;
    public ExecutorService c;
    public ThreadPoolExecutor d;

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void terminated() {
        super.terminated();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Callable<T> callable) {
        ExecutorService executorService = this.c;
        if (executorService != null) {
            return executorService.submit(callable);
        }
        return super.submit(callable);
    }

    public C460230HuU(ThreadFactoryC1285020jR3 threadFactoryC1285020jR3) {
        super(1, threadFactoryC1285020jR3);
        this.a = new ConcurrentHashMap();
        this.b = new ConcurrentHashMap();
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future<?> submit(Runnable runnable) {
        ExecutorService executorService = this.c;
        if (executorService != null) {
            return executorService.submit(runnable);
        }
        return super.submit(runnable);
    }

    public final void LIZ(InterfaceRunnableC1286260jT3 interfaceRunnableC1286260jT3) {
        boolean z;
        if (interfaceRunnableC1286260jT3 == null) {
            return;
        }
        int iHashCode = interfaceRunnableC1286260jT3.hashCode();
        List<ScheduledFuture> list = (List) ((ConcurrentHashMap) this.a).get(Integer.valueOf(iHashCode));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("z-debug scheduledFutures in ?");
        if (list != null) {
            z = true;
        } else {
            z = false;
        }
        sb.append(z);
        StringBuilderCache.release(sb);
        if (list != null && !list.isEmpty()) {
            for (ScheduledFuture scheduledFuture : list) {
                if (!scheduledFuture.isCancelled()) {
                    scheduledFuture.cancel(true);
                    LIZIZ(Integer.valueOf(iHashCode), scheduledFuture);
                }
            }
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
    }

    public final void LIZIZ(Integer num, ScheduledFuture scheduledFuture) {
        List list = (List) ((ConcurrentHashMap) this.a).get(num);
        if (list != null) {
            list.remove(scheduledFuture);
            if (list.isEmpty()) {
                ((ConcurrentHashMap) this.a).remove(num);
            }
        }
        ((ConcurrentHashMap) this.b).remove(scheduledFuture);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        Object obj;
        super.afterExecute(runnable, th);
        if (runnable instanceof ScheduledFuture) {
            ScheduledFuture scheduledFuture = (ScheduledFuture) runnable;
            Pair pair = (Pair) ((ConcurrentHashMap) this.b).get(scheduledFuture);
            if (pair != null && (obj = pair.first) != null) {
                int iIntValue = ((Integer) obj).intValue();
                Boolean bool = (Boolean) pair.second;
                if (bool != null && !bool.booleanValue()) {
                    LIZIZ(Integer.valueOf(iIntValue), scheduledFuture);
                }
            }
        }
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final <T> Future<T> submit(Runnable runnable, T t2) {
        ExecutorService executorService = this.c;
        if (executorService != null) {
            return executorService.submit(runnable, t2);
        }
        return super.submit(runnable, t2);
    }

    public final void LIZJ(ScheduledFuture<?> scheduledFuture, int i, boolean z) {
        List copyOnWriteArrayList = (List) ((ConcurrentHashMap) this.a).get(Integer.valueOf(i));
        if (copyOnWriteArrayList == null) {
            copyOnWriteArrayList = new CopyOnWriteArrayList();
            ((ConcurrentHashMap) this.a).put(Integer.valueOf(i), copyOnWriteArrayList);
        }
        copyOnWriteArrayList.add(scheduledFuture);
        ((ConcurrentHashMap) this.b).put(scheduledFuture, new Pair(Integer.valueOf(i), Boolean.valueOf(z)));
    }
}
