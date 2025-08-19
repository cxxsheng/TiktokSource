package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0iac, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class HandlerThreadC1252510iac extends TransmitHandlerThread {
    public static volatile HandlerThreadC1252510iac e;
    public CallbackRunnable _d_p;
    public final Queue<C1252520iad> b;
    public TransmitHandler c;
    public int d;

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
            throw null;
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    public HandlerThreadC1252510iac() {
        super("npth-worker");
        this.b = new ConcurrentLinkedQueue();
    }

    public static HandlerThreadC1252510iac LJ() {
        if (e == null) {
            synchronized (HandlerThreadC1252510iac.class) {
                if (e == null) {
                    e = new HandlerThreadC1252510iac();
                    ThreadMethodProxy.start(e);
                }
            }
        }
        return e;
    }

    public final void LIZLLL() {
        String str;
        super.onLooperPrepared();
        TransmitHandler transmitHandler = new TransmitHandler(Looper.myLooper());
        QmiHandler.setName2(transmitHandler, "DefaultWorkThread_com_bytedance_crash_runtime_DefaultWorkThread_fork_by_async_onLooperPrepared_mHandler");
        this.c = transmitHandler;
        synchronized (this.b) {
            while (!((ConcurrentLinkedQueue) this.b).isEmpty()) {
                C1252520iad c1252520iad = (C1252520iad) ((ConcurrentLinkedQueue) this.b).poll();
                if (c1252520iad != null) {
                    try {
                        this.c.sendMessageAtTime(Message.obtain(this.c, c1252520iad.LIZ), c1252520iad.LIZIZ);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.cr.ru.def12", "pocacrun2", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }
        while (true) {
            try {
                Looper.loop();
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.cr.ru.def12", "com_bytedance_crash_runtime_DefaultWorkThread_fork_by_async_onLooperPrepared", "java/lang/Throwable", ProfileManager.VERSION);
                try {
                    int i = this.d;
                    if (i <= 5) {
                        if (i != 5) {
                            str = "NPTH_CATCH";
                        } else {
                            str = "NPTH_ERR_MAX";
                        }
                        C1263980it7.LIZJ(str, th2);
                    }
                    this.d++;
                } catch (Throwable th3) {
                    CatcherTrace.reportThrowable(th3, "c.b.cr.ru.def12", "uthr3", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }

    public static void post(Runnable runnable) {
        HandlerThreadC1252510iac handlerThreadC1252510iacLJ = LJ();
        handlerThreadC1252510iacLJ.getClass();
        handlerThreadC1252510iacLJ.LJFF(SystemClock.uptimeMillis() + 0, runnable);
    }

    public static void removeCallbacks(Runnable runnable) {
        HandlerThreadC1252510iac handlerThreadC1252510iacLJ = LJ();
        synchronized (handlerThreadC1252510iacLJ.b) {
            Iterator it = ((ConcurrentLinkedQueue) handlerThreadC1252510iacLJ.b).iterator();
            while (it.hasNext()) {
                if (((C1252520iad) it.next()).LIZ.equals(runnable)) {
                    it.remove();
                }
            }
        }
        TransmitHandler transmitHandler = handlerThreadC1252510iacLJ.c;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, runnable);
        }
    }

    public static void postDelayed(Runnable runnable, long j) {
        HandlerThreadC1252510iac handlerThreadC1252510iacLJ = LJ();
        handlerThreadC1252510iacLJ.getClass();
        if (j < 0) {
            j = 0;
        }
        handlerThreadC1252510iacLJ.LJFF(SystemClock.uptimeMillis() + j, runnable);
    }

    public final void LJFF(long j, Runnable runnable) {
        if (this.c == null) {
            synchronized (this.b) {
                if (this.c == null) {
                    ((ConcurrentLinkedQueue) this.b).add(new C1252520iad(j, runnable));
                    return;
                }
            }
        }
        this.c.sendMessageAtTime(Message.obtain(this.c, runnable), j);
    }
}
