package X;

import android.os.Handler;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

/* renamed from: X.0iSO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class HandlerThreadC1247410iSO extends TransmitHandlerThread {
    public static HandlerThreadC1247410iSO b;
    public static TransmitHandler c;
    public static C0LWT d;
    public CallbackRunnable _d_p;

    public HandlerThreadC1247410iSO() {
        super("helios.monitor", 0);
    }

    public static C0LWT LIZLLL() {
        C0LWT c0lwt;
        synchronized (HandlerThreadC1247410iSO.class) {
            ensureThreadLocked();
            c0lwt = d;
        }
        return c0lwt;
    }

    public static TransmitHandler LJ() {
        TransmitHandler transmitHandler;
        synchronized (HandlerThreadC1247410iSO.class) {
            ensureThreadLocked();
            transmitHandler = c;
        }
        return transmitHandler;
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0LWT] */
    public static void ensureThreadLocked() {
        if (b == null) {
            HandlerThreadC1247410iSO handlerThreadC1247410iSO = new HandlerThreadC1247410iSO();
            b = handlerThreadC1247410iSO;
            ThreadMethodProxy.start(handlerThreadC1247410iSO);
            TransmitHandler transmitHandler = new TransmitHandler(b.getLooper());
            QmiHandler.setName2(transmitHandler, "MonitorThread_ensureThreadLocked_sHandler");
            final TransmitHandler transmitHandler2 = transmitHandler;
            c = transmitHandler2;
            d = new Executor(transmitHandler2) { // from class: X.0LWT
                public final Handler a;

                {
                    this.a = transmitHandler2;
                }

                @Override // java.util.concurrent.Executor
                public final void execute(Runnable runnable) {
                    if (this.a.post(runnable)) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.a);
                    sb.append(" is shutting down");
                    throw new RejectedExecutionException(StringBuilderCache.release(sb));
                }
            };
        }
    }
}
