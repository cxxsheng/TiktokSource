package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.lego.experiment.RunnableSessionExperiment;
import com.ss.android.ugc.bytex.async.stack.delegate.AsyncStackCallable;
import com.ss.android.ugc.bytex.async.stack.delegate.AsyncStackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.nimbleworker.NimbleWorker;
import com.ss.android.ugc.nimbleworker.scheduler.helper.SessionHelper;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategy;
import com.ss.android.ugc.nimbleworker.scheduler.session.SessionStrategyHelper;
import com.ss.android.ugc.nimbleworker.task.IgnoreSessionWrapper;
import com.ss.android.ugc.nimbleworker.task.RunnableTrick;
import com.ss.android.ugc.nimbleworker.task.RunnableTrickScheduledFuture;
import java.util.concurrent.Callable;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iCK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1237450iCK implements IRunnableScheduler {
    public static final C1237450iCK LIZ = new C1237450iCK();
    public static volatile boolean LIZIZ = true;
    public static volatile ThreadPoolExecutor LIZJ;
    public static final Thread LIZLLL;
    public static final AtomicInteger LJ;

    static {
        Thread looperThread = ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        Intrinsics.checkNotNullExpressionValue(looperThread, "getThread(...)");
        LIZLLL = looperThread;
        LJ = new AtomicInteger(0);
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    public final <T> RunnableFuture<T> newTaskFor(Callable<T> callable, ThreadPoolExecutor threadPoolExecutor) {
        Callable<T> callableOrigin;
        SessionHelper.SessionPtr sessionPtrSessionLocal;
        SessionStrategy sessionStrategy;
        long j;
        long jAutoSessionKey;
        long j2;
        long j3;
        SessionHelper.SessionPtr sessionPtrSessionLocal2;
        ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
        Intrinsics.checkNotNullParameter(threadPoolExecutor2, "threadPoolExecutor");
        if (LIZIZ && callable != null && threadPoolExecutor2.getMaximumPoolSize() > 1) {
            if (callable instanceof AsyncStackCallable) {
                callableOrigin = ((AsyncStackCallable) callable).origin();
            } else {
                callableOrigin = callable;
            }
            if (callableOrigin instanceof RunnableTrick) {
                String str_$Trick$Key = ((RunnableTrick) callableOrigin)._$Trick$Key();
                if (str_$Trick$Key != null && NimbleWorker.shouldIntercept(str_$Trick$Key)) {
                    if (SessionHelper.enable && (sessionPtrSessionLocal2 = SessionHelper.sessionLocal()) != null) {
                        j3 = sessionPtrSessionLocal2.session;
                        jAutoSessionKey = SessionHelper.autoSessionKey(j3);
                        j = sessionPtrSessionLocal2.level;
                        j2 = sessionPtrSessionLocal2.strategy;
                    } else {
                        j = 0;
                        jAutoSessionKey = -1;
                        j2 = -1;
                        j3 = -1;
                    }
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor2 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture = NimbleWorker.getScheduledFuture(str_$Trick$Key, callable, 0L, 0L, timeUnit, j3, jAutoSessionKey, j, j2, callableOrigin, threadPoolExecutor2);
                    if (scheduledFuture == null) {
                        return null;
                    }
                    return scheduledFuture;
                }
            } else if (callableOrigin instanceof IgnoreSessionWrapper) {
                return null;
            }
            if (RunnableSessionExperiment.INSTANCE.getEnableRunnableSubmitCallable() && (sessionPtrSessionLocal = SessionHelper.sessionLocal()) != null) {
                long j4 = sessionPtrSessionLocal.strategy;
                if (j4 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j4)) != null && sessionStrategy.enable(sessionPtrSessionLocal.level)) {
                    TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                    long j5 = sessionPtrSessionLocal.session;
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey(j5);
                    long j6 = sessionPtrSessionLocal.level;
                    long j7 = sessionPtrSessionLocal.strategy;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor2 = null;
                    }
                    return NimbleWorker.getScheduledFuture(null, callable, 0L, 0L, timeUnit2, j5, jAutoSessionKey2, j6, j7, callableOrigin, threadPoolExecutor2);
                }
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0041  */
    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean execute(java.lang.Runnable r21, java.util.concurrent.ThreadPoolExecutor r22) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1237450iCK.execute(java.lang.Runnable, java.util.concurrent.ThreadPoolExecutor):boolean");
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    public final <T> RunnableFuture<T> newTaskFor(Runnable runnable, T t2, ThreadPoolExecutor threadPoolExecutor) {
        Runnable origin;
        SessionHelper.SessionPtr sessionPtrSessionLocal;
        SessionStrategy sessionStrategy;
        long j;
        long j2;
        long jAutoSessionKey;
        long j3;
        SessionHelper.SessionPtr sessionPtrSessionLocal2;
        ThreadPoolExecutor threadPoolExecutor2 = threadPoolExecutor;
        Intrinsics.checkNotNullParameter(threadPoolExecutor2, "threadPoolExecutor");
        if (LIZIZ && runnable != null && threadPoolExecutor2.getMaximumPoolSize() > 1) {
            if (runnable instanceof AsyncStackRunnable) {
                origin = ((AsyncStackRunnable) runnable).getOrigin();
            } else {
                origin = runnable;
            }
            if (origin instanceof RunnableTrick) {
                String str_$Trick$Key = ((RunnableTrick) origin)._$Trick$Key();
                if (str_$Trick$Key != null && NimbleWorker.shouldIntercept(str_$Trick$Key)) {
                    if (SessionHelper.enable && (sessionPtrSessionLocal2 = SessionHelper.sessionLocal()) != null) {
                        j2 = sessionPtrSessionLocal2.session;
                        jAutoSessionKey = SessionHelper.autoSessionKey(j2);
                        j = sessionPtrSessionLocal2.level;
                        j3 = sessionPtrSessionLocal2.strategy;
                    } else {
                        j = 0;
                        j2 = -1;
                        jAutoSessionKey = -1;
                        j3 = -1;
                    }
                    TimeUnit timeUnit = TimeUnit.NANOSECONDS;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor2 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture = NimbleWorker.getScheduledFuture(str_$Trick$Key, runnable, t2, 0L, 0L, timeUnit, j2, jAutoSessionKey, j, j3, origin, threadPoolExecutor2);
                    if (scheduledFuture == null) {
                        return null;
                    }
                    return scheduledFuture;
                }
            } else if (origin instanceof IgnoreSessionWrapper) {
                return null;
            }
            if (RunnableSessionExperiment.INSTANCE.getEnableRunnableSubmitRunnable() && (sessionPtrSessionLocal = SessionHelper.sessionLocal()) != null) {
                long j4 = sessionPtrSessionLocal.strategy;
                if (j4 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j4)) != null && sessionStrategy.enable(sessionPtrSessionLocal.level)) {
                    TimeUnit timeUnit2 = TimeUnit.NANOSECONDS;
                    long j5 = sessionPtrSessionLocal.session;
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey(j5);
                    long j6 = sessionPtrSessionLocal.level;
                    long j7 = sessionPtrSessionLocal.strategy;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor2 = null;
                    }
                    return NimbleWorker.getScheduledFuture(null, runnable, t2, 0L, 0L, timeUnit2, j5, jAutoSessionKey2, j6, j7, origin, threadPoolExecutor2);
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    public final ScheduledFuture<?> schedule(Runnable runnable, long j, TimeUnit timeUnit, ThreadPoolExecutor threadPoolExecutor) {
        Runnable origin;
        SessionHelper.SessionPtr sessionPtrSessionLocal;
        SessionStrategy sessionStrategy;
        long j2;
        long jAutoSessionKey;
        long j3;
        long j4;
        ThreadPoolExecutor threadPoolExecutor2;
        SessionHelper.SessionPtr sessionPtrSessionLocal2;
        ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor;
        Intrinsics.checkNotNullParameter(threadPoolExecutor3, "threadPoolExecutor");
        if (LIZIZ && runnable != null && timeUnit != null && threadPoolExecutor3.getMaximumPoolSize() > 1) {
            if (runnable instanceof AsyncStackRunnable) {
                origin = ((AsyncStackRunnable) runnable).getOrigin();
            } else {
                origin = runnable;
            }
            if (origin instanceof RunnableTrick) {
                String str_$Trick$Key = ((RunnableTrick) origin)._$Trick$Key();
                if (str_$Trick$Key != null && NimbleWorker.shouldIntercept(str_$Trick$Key)) {
                    if (SessionHelper.enable && (sessionPtrSessionLocal2 = SessionHelper.sessionLocal()) != null) {
                        j2 = sessionPtrSessionLocal2.session;
                        jAutoSessionKey = SessionHelper.autoSessionKey(j2);
                        j4 = sessionPtrSessionLocal2.level;
                        j3 = sessionPtrSessionLocal2.strategy;
                    } else {
                        j2 = -1;
                        jAutoSessionKey = -1;
                        j3 = -1;
                        j4 = 0;
                    }
                    if (SessionHelper.enable) {
                        threadPoolExecutor2 = threadPoolExecutor3;
                    } else {
                        threadPoolExecutor2 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture = NimbleWorker.getScheduledFuture(str_$Trick$Key, runnable, null, j, 0L, timeUnit, j2, jAutoSessionKey, j4, j3, origin, threadPoolExecutor2);
                    if (scheduledFuture != null) {
                        scheduledFuture.execute();
                        return scheduledFuture;
                    }
                }
            } else if (origin instanceof IgnoreSessionWrapper) {
                return null;
            }
            if (RunnableSessionExperiment.INSTANCE.getEnableRunnableScheduleRunnable() && (sessionPtrSessionLocal = SessionHelper.sessionLocal()) != null) {
                long j5 = sessionPtrSessionLocal.strategy;
                if (j5 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j5)) != null && sessionStrategy.enable(sessionPtrSessionLocal.level)) {
                    long j6 = sessionPtrSessionLocal.session;
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey(j6);
                    long j7 = sessionPtrSessionLocal.level;
                    long j8 = sessionPtrSessionLocal.strategy;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor3 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture2 = NimbleWorker.getScheduledFuture(null, runnable, null, j, 0L, timeUnit, j6, jAutoSessionKey2, j7, j8, origin, threadPoolExecutor3);
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.execute();
                        return scheduledFuture2;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    public final <V> ScheduledFuture<V> schedule(Callable<V> callable, long j, TimeUnit timeUnit, ThreadPoolExecutor threadPoolExecutor) {
        Callable<V> callableOrigin;
        SessionHelper.SessionPtr sessionPtrSessionLocal;
        SessionStrategy sessionStrategy;
        long j2;
        long jAutoSessionKey;
        long j3;
        long j4;
        ThreadPoolExecutor threadPoolExecutor2;
        SessionHelper.SessionPtr sessionPtrSessionLocal2;
        ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor;
        Intrinsics.checkNotNullParameter(threadPoolExecutor3, "threadPoolExecutor");
        if (LIZIZ && callable != null && timeUnit != null && threadPoolExecutor3.getMaximumPoolSize() > 1) {
            if (callable instanceof AsyncStackCallable) {
                callableOrigin = ((AsyncStackCallable) callable).origin();
            } else {
                callableOrigin = callable;
            }
            if (callableOrigin instanceof RunnableTrick) {
                String str_$Trick$Key = ((RunnableTrick) callableOrigin)._$Trick$Key();
                if (str_$Trick$Key != null && NimbleWorker.shouldIntercept(str_$Trick$Key)) {
                    if (SessionHelper.enable && (sessionPtrSessionLocal2 = SessionHelper.sessionLocal()) != null) {
                        j2 = sessionPtrSessionLocal2.session;
                        jAutoSessionKey = SessionHelper.autoSessionKey(j2);
                        j4 = sessionPtrSessionLocal2.level;
                        j3 = sessionPtrSessionLocal2.strategy;
                    } else {
                        j2 = -1;
                        jAutoSessionKey = -1;
                        j3 = -1;
                        j4 = 0;
                    }
                    if (SessionHelper.enable) {
                        threadPoolExecutor2 = threadPoolExecutor3;
                    } else {
                        threadPoolExecutor2 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture = NimbleWorker.getScheduledFuture(str_$Trick$Key, callable, j, 0L, timeUnit, j2, jAutoSessionKey, j4, j3, callableOrigin, threadPoolExecutor2);
                    if (scheduledFuture != null) {
                        scheduledFuture.execute();
                        return scheduledFuture;
                    }
                }
            } else if (callableOrigin instanceof IgnoreSessionWrapper) {
                return null;
            }
            if (RunnableSessionExperiment.INSTANCE.getEnableRunnableScheduleCallable() && (sessionPtrSessionLocal = SessionHelper.sessionLocal()) != null) {
                long j5 = sessionPtrSessionLocal.strategy;
                if (j5 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j5)) != null && sessionStrategy.enable(sessionPtrSessionLocal.level)) {
                    long j6 = sessionPtrSessionLocal.session;
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey(j6);
                    long j7 = sessionPtrSessionLocal.level;
                    long j8 = sessionPtrSessionLocal.strategy;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor3 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture2 = NimbleWorker.getScheduledFuture(null, callable, j, 0L, timeUnit, j6, jAutoSessionKey2, j7, j8, callableOrigin, threadPoolExecutor3);
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.execute();
                        return scheduledFuture2;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    public final ScheduledFuture<?> scheduleAtFixedRate(Runnable runnable, long j, long j2, TimeUnit timeUnit, ThreadPoolExecutor threadPoolExecutor) {
        Runnable origin;
        SessionHelper.SessionPtr sessionPtrSessionLocal;
        SessionStrategy sessionStrategy;
        long j3;
        long jAutoSessionKey;
        long j4;
        long j5;
        ThreadPoolExecutor threadPoolExecutor2;
        SessionHelper.SessionPtr sessionPtrSessionLocal2;
        ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor;
        Intrinsics.checkNotNullParameter(threadPoolExecutor3, "threadPoolExecutor");
        if (LIZIZ && runnable != null && j2 > 0 && timeUnit != null && threadPoolExecutor3.getMaximumPoolSize() > 1) {
            if (runnable instanceof AsyncStackRunnable) {
                origin = ((AsyncStackRunnable) runnable).getOrigin();
            } else {
                origin = runnable;
            }
            if (origin instanceof RunnableTrick) {
                String str_$Trick$Key = ((RunnableTrick) origin)._$Trick$Key();
                if (str_$Trick$Key != null && NimbleWorker.shouldIntercept(str_$Trick$Key)) {
                    if (SessionHelper.enable && (sessionPtrSessionLocal2 = SessionHelper.sessionLocal()) != null) {
                        j3 = sessionPtrSessionLocal2.session;
                        jAutoSessionKey = SessionHelper.autoSessionKey(j3);
                        j5 = sessionPtrSessionLocal2.level;
                        j4 = sessionPtrSessionLocal2.strategy;
                    } else {
                        j3 = -1;
                        jAutoSessionKey = -1;
                        j4 = -1;
                        j5 = 0;
                    }
                    if (SessionHelper.enable) {
                        threadPoolExecutor2 = threadPoolExecutor3;
                    } else {
                        threadPoolExecutor2 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture = NimbleWorker.getScheduledFuture(str_$Trick$Key, runnable, null, j, j2, timeUnit, j3, jAutoSessionKey, j5, j4, origin, threadPoolExecutor2);
                    if (scheduledFuture != null) {
                        scheduledFuture.execute();
                        return scheduledFuture;
                    }
                }
            } else if (origin instanceof IgnoreSessionWrapper) {
                return null;
            }
            if (RunnableSessionExperiment.INSTANCE.getEnableRunnableScheduleFixedRate() && (sessionPtrSessionLocal = SessionHelper.sessionLocal()) != null) {
                long j6 = sessionPtrSessionLocal.strategy;
                if (j6 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j6)) != null && sessionStrategy.enable(sessionPtrSessionLocal.level)) {
                    long j7 = sessionPtrSessionLocal.session;
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey(j7);
                    long j8 = sessionPtrSessionLocal.level;
                    long j9 = sessionPtrSessionLocal.strategy;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor3 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture2 = NimbleWorker.getScheduledFuture(null, runnable, null, j, j2, timeUnit, j7, jAutoSessionKey2, j8, j9, origin, threadPoolExecutor3);
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.execute();
                        return scheduledFuture2;
                    }
                }
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.bytex.pthread.base.convergence.external.IRunnableScheduler
    public final ScheduledFuture<?> scheduleWithFixedDelay(Runnable runnable, long j, long j2, TimeUnit timeUnit, ThreadPoolExecutor threadPoolExecutor) {
        Runnable origin;
        SessionHelper.SessionPtr sessionPtrSessionLocal;
        SessionStrategy sessionStrategy;
        long j3;
        long jAutoSessionKey;
        long j4;
        long j5;
        ThreadPoolExecutor threadPoolExecutor2;
        SessionHelper.SessionPtr sessionPtrSessionLocal2;
        ThreadPoolExecutor threadPoolExecutor3 = threadPoolExecutor;
        Intrinsics.checkNotNullParameter(threadPoolExecutor3, "threadPoolExecutor");
        if (LIZIZ && runnable != null && j2 > 0 && timeUnit != null && threadPoolExecutor3.getMaximumPoolSize() > 1) {
            if (runnable instanceof AsyncStackRunnable) {
                origin = ((AsyncStackRunnable) runnable).getOrigin();
            } else {
                origin = runnable;
            }
            if (origin instanceof RunnableTrick) {
                String str_$Trick$Key = ((RunnableTrick) origin)._$Trick$Key();
                if (str_$Trick$Key != null && NimbleWorker.shouldIntercept(str_$Trick$Key)) {
                    if (SessionHelper.enable && (sessionPtrSessionLocal2 = SessionHelper.sessionLocal()) != null) {
                        j3 = sessionPtrSessionLocal2.session;
                        jAutoSessionKey = SessionHelper.autoSessionKey(j3);
                        j5 = sessionPtrSessionLocal2.level;
                        j4 = sessionPtrSessionLocal2.strategy;
                    } else {
                        j3 = -1;
                        jAutoSessionKey = -1;
                        j4 = -1;
                        j5 = 0;
                    }
                    long j6 = -j2;
                    if (SessionHelper.enable) {
                        threadPoolExecutor2 = threadPoolExecutor3;
                    } else {
                        threadPoolExecutor2 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture = NimbleWorker.getScheduledFuture(str_$Trick$Key, runnable, null, j, j6, timeUnit, j3, jAutoSessionKey, j5, j4, origin, threadPoolExecutor2);
                    if (scheduledFuture != null) {
                        scheduledFuture.execute();
                        return scheduledFuture;
                    }
                }
            } else if (origin instanceof IgnoreSessionWrapper) {
                return null;
            }
            if (RunnableSessionExperiment.INSTANCE.getEnableRunnableScheduleFixedDelay() && (sessionPtrSessionLocal = SessionHelper.sessionLocal()) != null) {
                long j7 = sessionPtrSessionLocal.strategy;
                if (j7 >= 0 && (sessionStrategy = SessionStrategyHelper.get(j7)) != null && sessionStrategy.enable(sessionPtrSessionLocal.level)) {
                    long j8 = -j2;
                    long j9 = sessionPtrSessionLocal.session;
                    long jAutoSessionKey2 = SessionHelper.autoSessionKey(j9);
                    long j10 = sessionPtrSessionLocal.level;
                    long j11 = sessionPtrSessionLocal.strategy;
                    if (!SessionHelper.enable) {
                        threadPoolExecutor3 = null;
                    }
                    RunnableTrickScheduledFuture scheduledFuture2 = NimbleWorker.getScheduledFuture(null, runnable, null, j, j8, timeUnit, j9, jAutoSessionKey2, j10, j11, origin, threadPoolExecutor3);
                    if (scheduledFuture2 != null) {
                        scheduledFuture2.execute();
                        return scheduledFuture2;
                    }
                }
            }
        }
        return null;
    }
}
