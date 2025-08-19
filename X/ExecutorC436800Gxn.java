package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Gxn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class ExecutorC436800Gxn implements Executor {
    public final TransmitThreadPoolExecutor a;
    public final C436810Gxo b;

    public ExecutorC436800Gxn() {
        C436810Gxo c436810Gxo = new C436810Gxo();
        this.b = c436810Gxo;
        this.a = new TransmitThreadPoolExecutor(1, 1, 30L, TimeUnit.SECONDS, c436810Gxo.LIZ, new ThreadFactory() { // from class: X.0GxT
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, "gecko-update-thread");
                ThreadMethodProxy.setPriority(transmitThread, 3);
                return transmitThread;
            }
        });
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        this.a.execute(runnable);
    }
}
