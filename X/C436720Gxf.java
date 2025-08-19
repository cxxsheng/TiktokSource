package X;

import android.text.TextUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Gxf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C436720Gxf extends TransmitScheduledThreadPoolExecutor implements InterfaceC436770Gxk {
    public final String a;
    public final ThreadLocal<RunnableC436760Gxj> b;
    public final Map<Runnable, RunnableC436750Gxi> c;

    @Override // X.InterfaceC436770Gxk
    public final String getName() {
        if (!TextUtils.isEmpty(this.a)) {
            return this.a;
        }
        return "PlatformScheduleExecutor";
    }

    public C436720Gxf(ThreadFactoryC436290Gwy threadFactoryC436290Gwy) {
        super(1, threadFactoryC436290Gwy);
        this.b = new ThreadLocal<>();
        this.c = new ConcurrentHashMap();
        this.a = "platform-schedule";
    }

    @Override // java.util.concurrent.ScheduledThreadPoolExecutor, java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        if (C435420GvZ.LIZIZ) {
            RunnableC436750Gxi runnableC436750Gxi = new RunnableC436750Gxi(runnable, this);
            ((ConcurrentHashMap) this.c).put(runnable, runnableC436750Gxi);
            C435420GvZ.LIZ.postDelayed(runnableC436750Gxi, C435420GvZ.LIZLLL);
        }
        super.execute(runnable);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void afterExecute(Runnable runnable, Throwable th) {
        super.afterExecute(runnable, th);
        if (C435420GvZ.LIZIZ) {
            QmiHandler.removeCallbacks2(C435420GvZ.LIZ, this.b.get());
        }
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    public final void beforeExecute(Thread thread, Runnable runnable) {
        super.beforeExecute(thread, runnable);
        if (C435420GvZ.LIZIZ) {
            RunnableC436750Gxi runnableC436750Gxi = (RunnableC436750Gxi) ((ConcurrentHashMap) this.c).remove(runnable);
            TransmitHandler transmitHandler = C435420GvZ.LIZ;
            QmiHandler.removeCallbacks2(transmitHandler, runnableC436750Gxi);
            RunnableC436760Gxj runnableC436760Gxj = new RunnableC436760Gxj(this, thread, runnable);
            this.b.set(runnableC436760Gxj);
            transmitHandler.postDelayed(runnableC436760Gxj, C435420GvZ.LIZJ);
        }
    }
}
