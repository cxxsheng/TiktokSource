package X;

import android.net.Uri;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.route_preload.exp.PreloadTaskMatcherDowngradeConfigExp;
import com.ss.android.ugc.aweme.route_preload.task.PreloadTaskStatus;
import com.ss.android.ugc.aweme.route_preload.task.WorkThread;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iea, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1254970iea {
    public static List<InterfaceC1255000ied> LIZ;
    public static final Map<String, AbstractC2276421Dwj<?>> LIZIZ = new ConcurrentHashMap();
    public static final TransmitThreadPoolExecutor LIZJ = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: X.0GwK
        public final ThreadGroup a = ThreadMethodProxy.currentThread().getThreadGroup();

        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(this.a, runnable, "routePreloadThread", 0L);
            if (transmitThread.isDaemon()) {
                transmitThread.setDaemon(false);
            }
            if (transmitThread.getPriority() != 10) {
                ThreadMethodProxy.setPriority(transmitThread, 10);
            }
            return transmitThread;
        }
    });

    public static List LIZJ() {
        if (LIZ == null) {
            LIZ = new ArrayList();
            C1253790icg c1253790icg = C1253790icg.LIZIZ;
            if (c1253790icg.LIZIZ()) {
                Iterator it = c1253790icg.LIZLLL().iterator();
                while (it.hasNext()) {
                    LIZ((InterfaceC1255000ied) it.next());
                }
            }
        }
        return LIZ;
    }

    public static AbstractC2276421Dwj LIZIZ(String preloadTicket) {
        Intrinsics.checkNotNullParameter(preloadTicket, "preloadTicket");
        Object obj = ((ConcurrentHashMap) LIZIZ).get(preloadTicket);
        if (obj instanceof AbstractC2276421Dwj) {
            return (AbstractC2276421Dwj) obj;
        }
        return null;
    }

    public static void LIZLLL(AbstractC2276421Dwj abstractC2276421Dwj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preloadTask execute finished: task = ");
        sb.append(abstractC2276421Dwj);
        sb.append(", result = ");
        sb.append(abstractC2276421Dwj.LIZJ);
        CrashlyticsWrapper.log(4, "RoutePreloadManager", StringBuilderCache.release(sb));
    }

    public static void LIZ(InterfaceC1255000ied preloadTaskMatcher) {
        Object next;
        Intrinsics.checkNotNullParameter(preloadTaskMatcher, "preloadTaskMatcher");
        List listLIZJ = LIZJ();
        Intrinsics.checkNotNull(listLIZJ);
        synchronized (listLIZJ) {
            List listLIZJ2 = LIZJ();
            Intrinsics.checkNotNull(listLIZJ2);
            Iterator it = listLIZJ2.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(((InterfaceC1255000ied) next).getId(), preloadTaskMatcher.getId())) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InterfaceC1255000ied interfaceC1255000ied = (InterfaceC1255000ied) next;
            if (interfaceC1255000ied != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("preloadTaskMatcher#id can not duplicate, same id preloadTaskMatcher is ");
                sb.append(interfaceC1255000ied.getClass().getName());
                sb.append(' ');
                CrashlyticsWrapper.logException(new IllegalArgumentException(StringBuilderCache.release(sb)));
            } else {
                List listLIZJ3 = LIZJ();
                Intrinsics.checkNotNull(listLIZJ3);
                listLIZJ3.add(preloadTaskMatcher);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static String LJ(InterfaceC1255020ief preloadContext) {
        boolean z;
        final AbstractC2276421Dwj<?> abstractC2276421DwjLIZ;
        boolean z2;
        Intrinsics.checkNotNullParameter(preloadContext, "preloadContext");
        String routeUrl = preloadContext.LIZIZ();
        Intrinsics.checkNotNullParameter(routeUrl, "routeUrl");
        if (routeUrl.length() == 0) {
            z = true;
        } else {
            z = false;
        }
        String str = "";
        if (!z) {
            try {
                String queryParameter = Uri.parse(routeUrl).getQueryParameter("__route_preload_task_tickets__");
                if (queryParameter != null) {
                    str = queryParameter;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.rou3.pre54", "gpretic1frouur", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        if (((ConcurrentHashMap) LIZIZ).get(str) == null) {
            List listLIZJ = LIZJ();
            Intrinsics.checkNotNull(listLIZJ);
            synchronized (listLIZJ) {
                List listLIZJ2 = LIZJ();
                Intrinsics.checkNotNull(listLIZJ2);
                ArrayList arrayList = new ArrayList();
                Iterator it = listLIZJ2.iterator();
                while (true) {
                    abstractC2276421DwjLIZ = null;
                    if (!it.hasNext()) {
                        break;
                    }
                    Object next = it.next();
                    InterfaceC1255000ied preloadTaskMatcher = (InterfaceC1255000ied) next;
                    ArrayList<String> arrayList2 = PreloadTaskMatcherDowngradeConfigExp.LIZ;
                    Intrinsics.checkNotNullParameter(preloadTaskMatcher, "preloadTaskMatcher");
                    Iterator it2 = ((List) PreloadTaskMatcherDowngradeConfigExp.LIZIZ.getValue()).iterator();
                    while (true) {
                        if (!it2.hasNext()) {
                            break;
                        }
                        Object next2 = it2.next();
                        if (Intrinsics.areEqual((String) next2, preloadTaskMatcher.getId())) {
                            abstractC2276421DwjLIZ = next2;
                            break;
                        }
                    }
                    if (abstractC2276421DwjLIZ != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    if (!z2) {
                        arrayList.add(next);
                    }
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext() && (abstractC2276421DwjLIZ = ((InterfaceC1255000ied) it3.next()).LIZ(preloadContext)) == null) {
                }
            }
            if (abstractC2276421DwjLIZ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("schedulePreloadTask() called with: preloadTask = ");
                sb.append(abstractC2276421DwjLIZ);
                CrashlyticsWrapper.log(4, "RoutePreloadManager", StringBuilderCache.release(sb));
                WorkThread workThread = WorkThread.SUB_THREAD;
                abstractC2276421DwjLIZ.LJ(PreloadTaskStatus.IN_EXECUTOR);
                if (workThread == WorkThread.MAIN_THREAD) {
                    MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0ieb
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC2276421DwjLIZ.LIZIZ();
                            List<InterfaceC1255000ied> list = C1254970iea.LIZ;
                            C1254970iea.LIZLLL(abstractC2276421DwjLIZ);
                        }
                    });
                } else {
                    LIZJ.execute(new Runnable() { // from class: X.0iec
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            abstractC2276421DwjLIZ.LIZIZ();
                            List<InterfaceC1255000ied> list = C1254970iea.LIZ;
                            C1254970iea.LIZLLL(abstractC2276421DwjLIZ);
                        }
                    });
                }
                long jElapsedRealtime = SystemClock.elapsedRealtime();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append(jElapsedRealtime);
                sb2.append('_');
                sb2.append(new Object());
                String strRelease = StringBuilderCache.release(sb2);
                ((ConcurrentHashMap) LIZIZ).put(strRelease, abstractC2276421DwjLIZ);
                return strRelease;
            }
        }
        return str;
    }
}
