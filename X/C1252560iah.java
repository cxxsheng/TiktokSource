package X;

import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.AsyncStackHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;

/* renamed from: X.0iah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1252560iah {
    public volatile TransmitHandler LIZLLL;
    public final Queue<C1252590iak> LIZIZ = new ConcurrentLinkedQueue();
    public final Queue<Message> LIZJ = new ConcurrentLinkedQueue();
    public final Object LJ = new Object();
    public final HandlerThreadC1252530iae LIZ = new TransmitHandlerThread() { // from class: X.0iae
        public CallbackRunnable _d_p;
        public volatile int b;
        public volatile boolean c;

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

        public final void LIZLLL() {
            super.onLooperPrepared();
            synchronized (this.d.LJ) {
                C1252560iah c1252560iah = this.d;
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "ThreadWithHandler$InnerThread_com_bytedance_crash_runtime_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared");
                c1252560iah.LIZLLL = transmitHandler;
            }
            TransmitHandler transmitHandler2 = this.d.LIZLLL;
            final C1252560iah c1252560iah2 = this.d;
            transmitHandler2.post(new Runnable() { // from class: X.0iai
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    while (!((ConcurrentLinkedQueue) c1252560iah2.LIZJ).isEmpty()) {
                        if (c1252560iah2.LIZLLL != null) {
                            try {
                                AsyncStackHandler.sendMessageAtFrontOfQueue(c1252560iah2.LIZLLL, (Message) ((ConcurrentLinkedQueue) c1252560iah2.LIZJ).poll());
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.cr.ru.ThreadWithHandler$CheckCacheRunnable", "solveFrontCacheQueue", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                    while (!((ConcurrentLinkedQueue) c1252560iah2.LIZIZ).isEmpty()) {
                        C1252590iak c1252590iak = (C1252590iak) ((ConcurrentLinkedQueue) c1252560iah2.LIZIZ).poll();
                        if (c1252560iah2.LIZLLL != null) {
                            try {
                                c1252560iah2.LIZLLL.sendMessageAtTime(c1252590iak.LIZ, c1252590iak.LIZIZ);
                            } catch (Throwable th2) {
                                CatcherTrace.reportThrowable(th2, "c.b.cr.ru.ThreadWithHandler$CheckCacheRunnable", "solveNormalCacheQueue", "java/lang/Throwable", ProfileManager.VERSION);
                            }
                        }
                    }
                }
            });
            while (true) {
                try {
                    Looper.loop();
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.cr.ru.thr6", "com_bytedance_crash_runtime_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared", "java/lang/Throwable", ProfileManager.VERSION);
                    try {
                        if (this.b < 5) {
                            C1263980it7.LIZLLL(th);
                        } else if (!this.c) {
                            this.c = true;
                            C1263980it7.LIZJ("NPTH_ERR_MAX", new RuntimeException());
                        }
                        this.b++;
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.cr.ru.thr6", "com_bytedance_crash_runtime_ThreadWithHandler$InnerThread_fork_by_async_onLooperPrepared", "java/lang/Throwable", ProfileManager.VERSION);
                    }
                }
            }
        }

        {
            super("default_npth_thread");
        }
    };

    public final boolean LIZ(Message message, long j) {
        if (j < 0) {
            j = 0;
        }
        long jUptimeMillis = SystemClock.uptimeMillis() + j;
        if (this.LIZLLL == null) {
            synchronized (this.LJ) {
                if (this.LIZLLL == null) {
                    ((ConcurrentLinkedQueue) this.LIZIZ).add(new C1252590iak(message, jUptimeMillis));
                    return true;
                }
            }
        }
        try {
            return this.LIZLLL.sendMessageAtTime(message, jUptimeMillis);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.cr.ru.ThreadWithHandler", "sendMessageAtTime", "java/lang/Throwable", ProfileManager.VERSION);
            return true;
        }
    }
}
