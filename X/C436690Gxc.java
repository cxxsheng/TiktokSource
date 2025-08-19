package X;

import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Gxc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436690Gxc {
    public static volatile C436690Gxc LIZIZ;
    public final TransmitThreadPoolExecutor LIZ = new TransmitThreadPoolExecutor(1, 1, 30, TimeUnit.SECONDS, new LinkedBlockingQueue(), new ThreadFactory() { // from class: X.0GxU
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            ThreadMethodProxy.setName(transmitThread, "turing_sub_thread");
            ThreadMethodProxy.setPriority(transmitThread, 5);
            return transmitThread;
        }
    }, new ThreadPoolExecutor.DiscardOldestPolicy());

    public static C436690Gxc LIZIZ() {
        if (LIZIZ == null) {
            synchronized (C436690Gxc.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C436690Gxc();
                }
            }
        }
        return LIZIZ;
    }

    public final void LIZ(Runnable runnable) {
        TransmitThreadPoolExecutor transmitThreadPoolExecutor = this.LIZ;
        if (transmitThreadPoolExecutor != null) {
            transmitThreadPoolExecutor.execute(runnable);
        }
    }
}
