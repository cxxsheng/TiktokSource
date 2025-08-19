package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Hxx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C462380Hxx extends TransmitThreadPoolExecutor {
    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void terminated() {
        super.terminated();
        System.out.println((Object) "Django: AsyncTaskManager: thread pool is terminated");
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread t2, Runnable r) {
        Intrinsics.checkNotNullParameter(t2, "t");
        Intrinsics.checkNotNullParameter(r, "r");
        super.beforeExecute(t2, r);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Django: AsyncTaskManager: beforeExecute: thread: ");
        sb.append(t2);
        sb.append(", ");
        sb.append(t2.hashCode());
        sb.append(", task: ");
        sb.append(r);
        System.out.println((Object) StringBuilderCache.release(sb));
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable r, Throwable th) {
        Intrinsics.checkNotNullParameter(r, "r");
        super.afterExecute(r, th);
        if (th != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Django: AsyncTaskManager: afterExecute: ");
            sb.append(r);
            sb.append(" is executed: throw: ");
            sb.append(th);
            System.out.println((Object) StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Django: AsyncTaskManager: afterExecute: ");
        sb2.append(r);
        sb2.append(" is executed.");
        System.out.println((Object) StringBuilderCache.release(sb2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C462380Hxx(int i, int i2, long j, TimeUnit unit, BlockingQueue workQueue, ThreadFactoryC462390Hxy threadFactory) {
        super(i, i2, j, unit, (BlockingQueue<Runnable>) workQueue, threadFactory);
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(workQueue, "workQueue");
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C462380Hxx(int i, int i2, TimeUnit unit, BlockingQueue workQueue, ThreadFactoryC462390Hxy threadFactory, RejectedExecutionHandlerC462370Hxw handler) {
        super(i, i2, 60L, unit, workQueue, threadFactory, handler);
        Intrinsics.checkNotNullParameter(unit, "unit");
        Intrinsics.checkNotNullParameter(workQueue, "workQueue");
        Intrinsics.checkNotNullParameter(threadFactory, "threadFactory");
        Intrinsics.checkNotNullParameter(handler, "handler");
    }
}
