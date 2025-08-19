package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Gx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436370Gx6 extends TransmitThreadPoolExecutor {
    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public final void shutdown() {
    }

    static {
        new ThreadPoolExecutor.AbortPolicy();
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.ExecutorService
    public final List<Runnable> shutdownNow() {
        return new ArrayList();
    }

    public C436370Gx6(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactoryC435990GwU threadFactoryC435990GwU, RejectedExecutionHandlerC436380Gx7 rejectedExecutionHandlerC436380Gx7) {
        super(i, i2, j, timeUnit, blockingQueue, threadFactoryC435990GwU, rejectedExecutionHandlerC436380Gx7);
    }
}
