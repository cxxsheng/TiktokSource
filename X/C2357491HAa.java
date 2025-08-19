package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import rx.exceptions.Exceptions;
import rx.internal.schedulers.ScheduledAction;
import rx.internal.util.RxThreadFactory;

/* renamed from: X.1HAa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public class C2357491HAa extends C1HAL {
    public static final boolean c;
    public static volatile Object g;
    public final ScheduledExecutorService a;
    public volatile boolean b;
    public static final Object h = new Object();
    public static final ConcurrentHashMap<ScheduledThreadPoolExecutor, ScheduledThreadPoolExecutor> e = new ConcurrentHashMap<>();
    public static final AtomicReference<ScheduledExecutorService> f = new AtomicReference<>();
    public static final int d = Integer.getInteger("rx.scheduler.jdk6.purge-frequency-millis", 1000).intValue();

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.b;
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.b = true;
        this.a.shutdownNow();
        e.remove(this.a);
    }

    static {
        boolean z;
        boolean z2 = Boolean.getBoolean("rx.scheduler.jdk6.purge-force");
        int i = C1292110jcU.LIZ;
        if (!z2 && (i == 0 || i >= 21)) {
            z = true;
        } else {
            z = false;
        }
        c = z;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZIZ(C1H48 c1h48) {
        return LIZJ(c1h48, 0L, null);
    }

    public C2357491HAa(ThreadFactory threadFactory) {
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1, threadFactory);
        if (!LJII(scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool) && (scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool instanceof ScheduledThreadPoolExecutor)) {
            LJFF((ScheduledThreadPoolExecutor) scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool);
        }
        this.a = scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
    }

    public static Method LJ(ScheduledExecutorService scheduledExecutorService) throws SecurityException {
        for (Method method : scheduledExecutorService.getClass().getMethods()) {
            if (method.getName().equals("setRemoveOnCancelPolicy")) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length == 1 && parameterTypes[0] == Boolean.TYPE) {
                    return method;
                }
            }
        }
        return null;
    }

    public static void LJFF(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor) {
        ScheduledExecutorService scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool;
        loop0: while (true) {
            AtomicReference<ScheduledExecutorService> atomicReference = f;
            if (atomicReference.get() != null) {
                break;
            }
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(1, new RxThreadFactory("RxSchedulerPurge-"));
            while (!atomicReference.compareAndSet(null, scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool)) {
                if (atomicReference.get() != null) {
                    break;
                }
            }
            Runnable runnable = new Runnable() { // from class: X.1H2S
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws Throwable {
                    try {
                        Iterator<ScheduledThreadPoolExecutor> it = C2357491HAa.e.keySet().iterator();
                        while (it.hasNext()) {
                            ScheduledThreadPoolExecutor next = it.next();
                            if (!next.isShutdown()) {
                                next.purge();
                            } else {
                                it.remove();
                            }
                        }
                    } catch (Throwable th) {
                        Exceptions.throwIfFatal(th);
                        C2356161H4x.LIZ(th);
                    }
                }
            };
            int i = d;
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.scheduleAtFixedRate(runnable, i, i, TimeUnit.MILLISECONDS);
            break loop0;
            scheduledExecutorServiceCom_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool.shutdownNow();
        }
        e.putIfAbsent(scheduledThreadPoolExecutor, scheduledThreadPoolExecutor);
    }

    public static boolean LJII(ScheduledExecutorService scheduledExecutorService) throws SecurityException {
        Method methodLJ;
        if (c) {
            if (scheduledExecutorService instanceof ScheduledThreadPoolExecutor) {
                Object obj = g;
                Object obj2 = h;
                if (obj == obj2) {
                    return false;
                }
                if (obj == null) {
                    methodLJ = LJ(scheduledExecutorService);
                    if (methodLJ != null) {
                        obj2 = methodLJ;
                    }
                    g = obj2;
                } else {
                    methodLJ = (Method) obj;
                }
            } else {
                methodLJ = LJ(scheduledExecutorService);
            }
            if (methodLJ != null) {
                try {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(methodLJ, scheduledExecutorService, new Object[]{Boolean.TRUE});
                    return true;
                } catch (IllegalAccessException e2) {
                    C2356161H4x.LIZ(e2);
                    return false;
                } catch (IllegalArgumentException e3) {
                    C2356161H4x.LIZ(e3);
                } catch (InvocationTargetException e4) {
                    C2356161H4x.LIZ(e4);
                    return false;
                }
            }
        }
        return false;
    }

    @Override // X.C1HAL
    public final InterfaceC2356081H4p LIZJ(C1H48 c1h48, long j, TimeUnit timeUnit) {
        if (this.b) {
            return C2357671HAs.LIZ;
        }
        return LJI(c1h48, j, timeUnit);
    }

    public final ScheduledAction LJI(C1H48 c1h48, long j, TimeUnit timeUnit) {
        Future<?> futureSchedule;
        C2356161H4x.LIZJ(c1h48);
        ScheduledAction scheduledAction = new ScheduledAction(c1h48);
        if (j <= 0) {
            futureSchedule = this.a.submit(scheduledAction);
        } else {
            futureSchedule = this.a.schedule(scheduledAction, j, timeUnit);
        }
        scheduledAction.add(futureSchedule);
        return scheduledAction;
    }
}
