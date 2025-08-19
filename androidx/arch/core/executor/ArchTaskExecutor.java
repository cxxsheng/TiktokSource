package androidx.arch.core.executor;

import X.ExecutorC1901630zTa;
import X.ExecutorC1901640zTb;
import androidx.arch.core.executor.ArchTaskExecutor;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes32.dex */
public class ArchTaskExecutor extends TaskExecutor {
    public static volatile ArchTaskExecutor LIZIZ;
    public static final ExecutorC1901630zTa LIZJ = new Executor() { // from class: X.0zTa
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.getInstance().postToMainThread(runnable);
        }
    };
    public static final ExecutorC1901640zTb LIZLLL = new Executor() { // from class: X.0zTb
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            ArchTaskExecutor.getInstance().LIZ(runnable);
        }
    };
    public TaskExecutor LIZ = new TaskExecutor() { // from class: X.0GxR
        public final Object LIZ = new Object();
        public final ExecutorService LIZIZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newFixedThreadPool(2, new ThreadFactory() { // from class: X.0GxQ
            public final AtomicInteger a = new AtomicInteger(0);

            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                TransmitThread transmitThread = new TransmitThread(runnable);
                ThreadMethodProxy.setName(transmitThread, String.format("arch_disk_io_%d", Integer.valueOf(this.a.getAndIncrement())));
                return transmitThread;
            }
        });
        public volatile TransmitHandler LIZJ;

        @Override // androidx.arch.core.executor.TaskExecutor
        public final boolean LIZIZ() {
            if (ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) == ThreadMethodProxy.currentThread()) {
                return true;
            }
            return false;
        }

        @Override // androidx.arch.core.executor.TaskExecutor
        public final void LIZ(Runnable runnable) {
            this.LIZIZ.execute(runnable);
        }

        @Override // androidx.arch.core.executor.TaskExecutor
        public final void postToMainThread(Runnable runnable) {
            if (this.LIZJ == null) {
                synchronized (this.LIZ) {
                    if (this.LIZJ == null) {
                        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                        QmiHandler.setName2(transmitHandler, "DefaultTaskExecutor_postToMainThread_mMainHandler");
                        this.LIZJ = transmitHandler;
                    }
                }
            }
            this.LIZJ.post(runnable);
        }
    };

    public static Executor getIOThreadExecutor() {
        return LIZLLL;
    }

    public static Executor getMainThreadExecutor() {
        return LIZJ;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public static ArchTaskExecutor getInstance() {
        if (LIZIZ != null) {
            return LIZIZ;
        }
        synchronized (ArchTaskExecutor.class) {
            if (LIZIZ == null) {
                LIZIZ = new ArchTaskExecutor();
            }
        }
        return LIZIZ;
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public final void LIZ(Runnable runnable) {
        this.LIZ.LIZ(runnable);
    }

    @Override // androidx.arch.core.executor.TaskExecutor
    public void postToMainThread(Runnable runnable) {
        this.LIZ.postToMainThread(runnable);
    }
}
