package bytekn.foundation.concurrent.scheduler;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.ThreadFactory;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS306S0000000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class ThreadFactoryImpl implements ThreadFactory {
    public static final Lazy<ThreadFactory> b = LazyKt__LazyJVMKt.lazy(AFLambdaS306S0000000_10.get$arr$(0));
    public final String a = "IO";

    @Override // java.util.concurrent.ThreadFactory
    public final Thread newThread(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        Thread threadNewThread = b.getValue().newThread(runnable);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(", ");
        sb.append((Object) threadNewThread.getName());
        ThreadMethodProxy.setName(threadNewThread, StringBuilderCache.release(sb));
        threadNewThread.setDaemon(true);
        return threadNewThread;
    }
}
