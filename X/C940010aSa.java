package X;

import android.os.Looper;
import android.os.MessageQueue;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aSa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C940010aSa implements InterfaceC931810aFM {
    public final TransmitHandler LIZ;
    public final C940020aSb LIZIZ;
    public final LinkedList<AbstractRunnableC939990aSY> LIZJ;
    public boolean LIZLLL;

    /* JADX WARN: Type inference failed for: r0v2, types: [X.0aSb] */
    public C940010aSa() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LiveTabPreloadIdleWorkManager_<init>_mainHandler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new MessageQueue.IdleHandler(this) { // from class: X.0aSb
            public final C940010aSa LIZ;

            @Override // android.os.MessageQueue.IdleHandler
            public final boolean queueIdle() {
                AbstractRunnableC939990aSY abstractRunnableC939990aSYPoll = this.LIZ.LIZJ.poll();
                if (abstractRunnableC939990aSYPoll == null) {
                    final C940010aSa c940010aSa = this.LIZ;
                    if (c940010aSa.LIZLLL) {
                        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                            Looper.myQueue().removeIdleHandler(c940010aSa.LIZIZ);
                            c940010aSa.LIZJ.clear();
                            c940010aSa.LIZLLL = false;
                            C932530aGW.LJ("LiveTabPreloadIdleTaskManager", "release called");
                        } else {
                            c940010aSa.LIZ.post(new Runnable() { // from class: X.0aSc
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    C940010aSa c940010aSa2 = c940010aSa;
                                    c940010aSa2.getClass();
                                    Looper.myQueue().removeIdleHandler(c940010aSa2.LIZIZ);
                                    c940010aSa2.LIZJ.clear();
                                    c940010aSa2.LIZLLL = false;
                                    C932530aGW.LJ("LiveTabPreloadIdleTaskManager", "release called");
                                }
                            });
                        }
                    }
                    C932530aGW.LJ("LiveTabPreloadIdleTaskManager", "queueIdle release");
                    return false;
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                abstractRunnableC939990aSYPoll.run();
                long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("queueIdle next task:");
                sb.append(abstractRunnableC939990aSYPoll.a);
                sb.append(", taskGroup:");
                sb.append(abstractRunnableC939990aSYPoll.b);
                sb.append(" cost time: ");
                sb.append(jElapsedRealtime2);
                C932530aGW.LJ("LiveTabPreloadIdleTaskManager", StringBuilderCache.release(sb));
                return true;
            }

            {
                Intrinsics.checkNotNullParameter(this, "idleManager");
                this.LIZ = this;
            }
        };
        this.LIZJ = new LinkedList<>();
    }

    @Override // X.InterfaceC931810aFM
    public final void LIZ(final AbstractRunnableC939990aSY task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            LIZIZ(task);
        } else {
            this.LIZ.post(new Runnable() { // from class: X.0aSd
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZIZ(task);
                }
            });
        }
    }

    public final void LIZIZ(AbstractRunnableC939990aSY abstractRunnableC939990aSY) {
        this.LIZJ.offer(abstractRunnableC939990aSY);
        if (!this.LIZLLL) {
            Looper.myQueue().removeIdleHandler(this.LIZIZ);
            Looper.myQueue().addIdleHandler(this.LIZIZ);
            this.LIZLLL = true;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("addTask task:");
        sb.append(abstractRunnableC939990aSY.a);
        sb.append(", ");
        sb.append(abstractRunnableC939990aSY);
        C932530aGW.LJ("LiveTabPreloadIdleTaskManager", StringBuilderCache.release(sb));
    }
}
