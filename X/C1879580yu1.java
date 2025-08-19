package X;

import Y.ARunnableS7S0000100_37;
import com.GlobalProxyLancet;
import com.bytedance.creationkit.jni.NPAndroidExecutor;
import com.bytedance.creationkit.jni.NPRunnable;
import java.util.HashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yu1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1879580yu1 extends NPAndroidExecutor {
    public static final C1879580yu1 LIZ = new C1879580yu1();
    public static final AtomicLong LIZIZ = new AtomicLong(0);
    public static final HashMap<Long, NPRunnable> LIZJ = new HashMap<>();
    public static final ScheduledExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(5);

    @Override // com.bytedance.creationkit.jni.NPAndroidExecutor
    public final void cancelById(long j) {
        ScheduledExecutorService threadPool = LIZLLL;
        Intrinsics.checkNotNullExpressionValue(threadPool, "threadPool");
        synchronized (threadPool) {
            LIZJ.remove(Long.valueOf(j));
        }
    }

    @Override // com.bytedance.creationkit.jni.NPAndroidExecutor
    public final long commit(String str, NPRunnable nPRunnable) {
        long jIncrementAndGet = LIZIZ.incrementAndGet();
        ScheduledExecutorService threadPool = LIZLLL;
        Intrinsics.checkNotNullExpressionValue(threadPool, "threadPool");
        synchronized (threadPool) {
            LIZJ.put(Long.valueOf(jIncrementAndGet), nPRunnable);
        }
        threadPool.submit(new ARunnableS7S0000100_37(jIncrementAndGet, 0));
        return jIncrementAndGet;
    }

    @Override // com.bytedance.creationkit.jni.NPAndroidExecutor
    public final long postDelayed(NPRunnable nPRunnable, long j) {
        long jIncrementAndGet = LIZIZ.incrementAndGet();
        ScheduledExecutorService threadPool = LIZLLL;
        Intrinsics.checkNotNullExpressionValue(threadPool, "threadPool");
        synchronized (threadPool) {
            LIZJ.put(Long.valueOf(jIncrementAndGet), nPRunnable);
        }
        threadPool.schedule(new ARunnableS7S0000100_37(jIncrementAndGet, 1), j, TimeUnit.MILLISECONDS);
        return jIncrementAndGet;
    }
}
