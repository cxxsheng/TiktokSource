package X;

import O.O;
import com.bytedance.apm6.util.timetask.AsyncTaskManagerType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitScheduledThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* renamed from: X.0iyo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1267510iyo {
    public static final Map<AsyncTaskManagerType, C1267510iyo> LJ = new HashMap();
    public final TransmitScheduledThreadPoolExecutor LIZ;
    public final ConcurrentHashMap<AbstractRunnableC1267520iyp, ScheduledFuture> LIZIZ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<AbstractRunnableC1267520iyp, Runnable> LIZJ = new ConcurrentHashMap<>();
    public final ConcurrentHashMap<AbstractRunnableC1267520iyp, Runnable> LIZLLL = new ConcurrentHashMap<>();

    public final void LIZIZ() {
        ConcurrentHashMap<AbstractRunnableC1267520iyp, Runnable> concurrentHashMap = this.LIZJ;
        if (concurrentHashMap != null && this.LIZIZ != null) {
            synchronized (concurrentHashMap) {
                try {
                    for (AbstractRunnableC1267520iyp abstractRunnableC1267520iyp : this.LIZJ.keySet()) {
                        if (abstractRunnableC1267520iyp.isLoop()) {
                            this.LIZ.remove(this.LIZJ.get(abstractRunnableC1267520iyp));
                            ScheduledFuture scheduledFutureRemove = this.LIZIZ.remove(abstractRunnableC1267520iyp);
                            if (scheduledFutureRemove != null) {
                                scheduledFutureRemove.cancel(true);
                            }
                            this.LIZLLL.put(abstractRunnableC1267520iyp, this.LIZJ.get(abstractRunnableC1267520iyp));
                        }
                    }
                } finally {
                }
            }
        }
    }

    public final void LIZLLL() {
        synchronized (this.LIZLLL) {
            try {
                for (AbstractRunnableC1267520iyp abstractRunnableC1267520iyp : this.LIZLLL.keySet()) {
                    ScheduledFuture<?> scheduledFutureScheduleWithFixedDelay = this.LIZ.scheduleWithFixedDelay(this.LIZLLL.get(abstractRunnableC1267520iyp), abstractRunnableC1267520iyp.getInitialDelay(), abstractRunnableC1267520iyp.getLoopInterval(), TimeUnit.MILLISECONDS);
                    this.LIZJ.put(abstractRunnableC1267520iyp, this.LIZLLL.get(abstractRunnableC1267520iyp));
                    this.LIZIZ.put(abstractRunnableC1267520iyp, scheduledFutureScheduleWithFixedDelay);
                }
                this.LIZLLL.clear();
            } finally {
            }
        }
    }

    public C1267510iyo(String str) {
        this.LIZ = new TransmitScheduledThreadPoolExecutor(1, new C0H9J(str));
    }

    public static synchronized C1267510iyo LIZ(AsyncTaskManagerType asyncTaskManagerType) {
        C1267510iyo c1267510iyo;
        if (asyncTaskManagerType != null) {
            Map<AsyncTaskManagerType, C1267510iyo> map = LJ;
            c1267510iyo = (C1267510iyo) ((HashMap) map).get(asyncTaskManagerType);
            if (c1267510iyo == null) {
                c1267510iyo = new C1267510iyo(asyncTaskManagerType.name());
                ((HashMap) map).put(asyncTaskManagerType, c1267510iyo);
            }
        } else {
            throw new IllegalArgumentException("AsyncTaskManagerType must be not null!");
        }
        return c1267510iyo;
    }

    public final void LIZJ(AbstractRunnableC1267520iyp abstractRunnableC1267520iyp) {
        try {
            this.LIZ.remove(this.LIZJ.remove(abstractRunnableC1267520iyp));
            ScheduledFuture scheduledFutureRemove = this.LIZIZ.remove(abstractRunnableC1267520iyp);
            if (scheduledFutureRemove != null) {
                scheduledFutureRemove.cancel(true);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.uti.timetask.AsyncTaskManager", "remta", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ("APM-AsyncTask", "removeTask failed", th);
        }
    }

    public final void LJ(final AbstractRunnableC1267520iyp abstractRunnableC1267520iyp) {
        ScheduledFuture<?> scheduledFutureSchedule;
        if (abstractRunnableC1267520iyp == null) {
            return;
        }
        try {
            Runnable runnable = new Runnable(abstractRunnableC1267520iyp) { // from class: X.0iyn
                public CallbackRunnable _d_p;
                public final AbstractRunnableC1267520iyp a;

                @Override // java.lang.Runnable
                public final void run() {
                    try {
                        this.a.run();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.apm6.uti.timetask.AsyncTaskManager$InnerRunnable", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C1284320jPv.LIZJ("APM-AsyncTask", O.C("thread ", ThreadMethodProxy.currentThread().getName(), " exception"), th);
                    }
                }

                {
                    this.a = abstractRunnableC1267520iyp;
                }
            };
            if (abstractRunnableC1267520iyp.isLoop()) {
                scheduledFutureSchedule = this.LIZ.scheduleWithFixedDelay(runnable, abstractRunnableC1267520iyp.getInitialDelay(), abstractRunnableC1267520iyp.getLoopInterval(), TimeUnit.MILLISECONDS);
            } else {
                scheduledFutureSchedule = this.LIZ.schedule(runnable, abstractRunnableC1267520iyp.getInitialDelay(), TimeUnit.MILLISECONDS);
            }
            this.LIZJ.put(abstractRunnableC1267520iyp, runnable);
            this.LIZIZ.put(abstractRunnableC1267520iyp, scheduledFutureSchedule);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.apm6.uti.timetask.AsyncTaskManager", "sendTask", "java/lang/Throwable", ProfileManager.VERSION);
            C1284320jPv.LIZJ("APM-AsyncTask", "sendTask failed.", th);
        }
    }
}
