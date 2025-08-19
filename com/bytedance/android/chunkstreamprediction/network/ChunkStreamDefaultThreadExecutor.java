package com.bytedance.android.chunkstreamprediction.network;

import com.bytedance.android.chunkstreamprediction.network.ChunkStreamDefaultThreadExecutor;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ChunkStreamDefaultThreadExecutor extends TransmitThreadPoolExecutor {
    public static final Lazy<ChunkStreamDefaultThreadExecutor> f = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(7));
    public static final int g = Runtime.getRuntime().availableProcessors() + 1;
    public final ThreadGroup c;
    public final AtomicInteger d;
    public final String e;

    /* JADX WARN: Illegal instructions before constructor call */
    public ChunkStreamDefaultThreadExecutor() {
        ThreadGroup threadGroup;
        int i = g;
        super(i, i, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        SecurityManager securityManager = System.getSecurityManager();
        if (securityManager != null) {
            threadGroup = securityManager.getThreadGroup();
        } else {
            threadGroup = ThreadMethodProxy.currentThread().getThreadGroup();
        }
        this.c = threadGroup;
        this.d = new AtomicInteger(1);
        this.e = "chunkstream-pool-thread-";
        setThreadFactory(new ThreadFactory() { // from class: X.0H2W
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                ChunkStreamDefaultThreadExecutor this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                TransmitThread transmitThread = new TransmitThread(this$0.c, runnable, Intrinsics.stringPlus(this$0.e, Integer.valueOf(this$0.d.getAndIncrement())), 0L);
                ThreadMethodProxy.setPriority(transmitThread, 5);
                return transmitThread;
            }
        });
    }
}
