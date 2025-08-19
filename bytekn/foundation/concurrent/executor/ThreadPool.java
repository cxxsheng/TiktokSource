package bytekn.foundation.concurrent.executor;

import X.InterfaceExecutorC20350214dF;
import Y.ARunnableS386S0100000_50;
import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class ThreadPool {
    public static final ThreadPool LIZ = new ThreadPool();

    public final InterfaceExecutorC20350214dF createFixedExecutor(int i, long j) {
        boolean z;
        final TransmitThreadPoolExecutor transmitThreadPoolExecutor = new TransmitThreadPoolExecutor(i, i, j, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
        if (j > 0) {
            z = true;
        } else {
            z = false;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolCastLancet_allowCoreThreadTimeOut(transmitThreadPoolExecutor, z);
        return new InterfaceExecutorC20350214dF(transmitThreadPoolExecutor) { // from class: X.1Fc0
            public final ExecutorService a;

            {
                Intrinsics.checkNotNullParameter(transmitThreadPoolExecutor, "iExecutor");
                this.a = transmitThreadPoolExecutor;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                this.a.execute(new ARunnableS386S0100000_50(runnable, 0));
            }
        };
    }
}
