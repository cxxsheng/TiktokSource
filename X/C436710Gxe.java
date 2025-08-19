package X;

import android.text.TextUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import java.util.Map;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0Gxe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436710Gxe extends TransmitThreadPoolExecutor implements InterfaceC436770Gxk {
    public final String c;
    public final ThreadLocal<RunnableC436760Gxj> d;
    public final Map<Runnable, RunnableC436750Gxi> e;

    @Override // X.InterfaceC436770Gxk
    public final String getName() {
        if (!TextUtils.isEmpty(this.c)) {
            return this.c;
        }
        return "PlatformScheduleExecutor";
    }

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor, com.ss.android.ugc.bytex.pthread.base.proxy.PThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (C435420GvZ.LIZIZ) {
            RunnableC436750Gxi runnableC436750Gxi = new RunnableC436750Gxi(runnable, this);
            ((ConcurrentHashMap) this.e).put(runnable, runnableC436750Gxi);
            C435420GvZ.LIZ.postDelayed(runnableC436750Gxi, C435420GvZ.LIZLLL);
        }
        super.execute(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (C435420GvZ.LIZIZ) {
            QmiHandler.removeCallbacks2(C435420GvZ.LIZ, this.d.get());
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        if (C435420GvZ.LIZIZ) {
            RunnableC436750Gxi runnableC436750Gxi = (RunnableC436750Gxi) ((ConcurrentHashMap) this.e).remove(runnable);
            TransmitHandler transmitHandler = C435420GvZ.LIZ;
            QmiHandler.removeCallbacks2(transmitHandler, runnableC436750Gxi);
            RunnableC436760Gxj runnableC436760Gxj = new RunnableC436760Gxj(this, thread, runnable);
            this.d.set(runnableC436760Gxj);
            transmitHandler.postDelayed(runnableC436760Gxj, C435420GvZ.LIZJ);
        }
    }

    public C436710Gxe(TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactoryC436290Gwy threadFactoryC436290Gwy, RejectedExecutionHandler rejectedExecutionHandler) {
        super(0, 128, 60L, timeUnit, blockingQueue, threadFactoryC436290Gwy, rejectedExecutionHandler);
        this.d = new ThreadLocal<>();
        this.e = new ConcurrentHashMap();
        this.c = "platform-io";
    }

    public C436710Gxe(int i, int i2, TimeUnit timeUnit, BlockingQueue blockingQueue, ThreadFactoryC436290Gwy threadFactoryC436290Gwy, String str) {
        super(i, i2, 60L, timeUnit, (BlockingQueue<Runnable>) blockingQueue, threadFactoryC436290Gwy);
        this.d = new ThreadLocal<>();
        this.e = new ConcurrentHashMap();
        this.c = str;
    }
}
