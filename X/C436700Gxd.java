package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Gxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436700Gxd extends TransmitThreadPoolExecutor {
    public final Map<Runnable, Object> c;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        int i = C435450Gvc.LIZ;
        super.execute(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        int i = C435450Gvc.LIZ;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        int i = C435450Gvc.LIZ;
    }

    public C436700Gxd(TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactoryC437040GyB threadFactoryC437040GyB, RejectedExecutionHandlerC437090GyG rejectedExecutionHandlerC437090GyG) {
        super(0, 128, 30L, timeUnit, blockingQueue, threadFactoryC437040GyB, rejectedExecutionHandlerC437090GyG);
        new ThreadLocal();
        this.c = new ConcurrentHashMap();
    }
}
