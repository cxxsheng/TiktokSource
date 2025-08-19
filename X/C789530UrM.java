package X;

import com.GlobalProxyLancet;
import com.bytedance.android.anniex.scene.handler.idle.IdleSignalCenter;
import com.bytedance.android.anniex.scene.handler.idle.TaskStatus;
import com.bytedance.android.anniex.scene.handler.idle.TaskType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.PriorityQueue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C789530UrM {
    public static final C789530UrM LIZ = new C789530UrM();
    public static final PriorityQueue<AbstractC789500UrJ<?>> LIZIZ = new PriorityQueue<>();
    public static final Set<String> LIZJ = new LinkedHashSet();
    public static final ScheduledExecutorService LIZLLL = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadScheduledExecutor();
    public static final ScheduledExecutorService LJ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newScheduledThreadPool(3);
    public static final AtomicBoolean LJFF = new AtomicBoolean(false);
    public static final ConcurrentHashMap<Pair<TaskType, String>, TaskStatus> LJI = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<TaskType, List<InterfaceC789460UrF>> LJII = new ConcurrentHashMap<>();

    public final void LIZLLL() {
        final AbstractC789500UrJ<?> abstractC789500UrJLIZJ;
        boolean zIsEmpty;
        AtomicBoolean atomicBoolean = LJFF;
        int i = 0;
        if (!atomicBoolean.get() && (abstractC789500UrJLIZJ = LIZJ(false)) != null) {
            atomicBoolean.set(true);
            IdleSignalCenter idleSignalCenter = IdleSignalCenter.LIZ;
            synchronized (idleSignalCenter) {
                idleSignalCenter.LIZIZ();
                zIsEmpty = ((ArrayList) IdleSignalCenter.LIZIZ).isEmpty();
            }
            if (!zIsEmpty) {
                atomicBoolean.set(false);
                LIZLLL.schedule(new Runnable() { // from class: X.0UrN
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C789530UrM.LIZ.LIZLLL();
                    }
                }, 1000L, TimeUnit.MILLISECONDS);
            } else {
                LIZLLL.execute(new Runnable() { // from class: X.0UrL
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        boolean z;
                        TaskStatus taskStatus;
                        long jLongValue;
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        C789530UrM c789530UrM = C789530UrM.LIZ;
                        C789530UrM.LIZIZ(abstractC789500UrJLIZJ, TaskStatus.RUNNING);
                        try {
                            AbstractC789500UrJ<?> abstractC789500UrJ = abstractC789500UrJLIZJ;
                            Intrinsics.checkNotNull(abstractC789500UrJ, "null cannot be cast to non-null type com.bytedance.android.anniex.scene.handler.idle.IdleTask<kotlin.Any>");
                            abstractC789500UrJ.LIZIZ(abstractC789500UrJLIZJ.h);
                            z = true;
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.ann1.sce.ha.idl1.IdleTaskQueue$executeSerialTask$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                            z = false;
                        }
                        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                        C789530UrM c789530UrM2 = C789530UrM.LIZ;
                        AbstractC789500UrJ<?> abstractC789500UrJ2 = abstractC789500UrJLIZJ;
                        if (z) {
                            taskStatus = TaskStatus.SUCCESS;
                        } else {
                            taskStatus = TaskStatus.FAILED;
                        }
                        C789530UrM.LIZIZ(abstractC789500UrJ2, taskStatus);
                        HybridLogger hybridLogger = HybridLogger.INSTANCE;
                        String str = "[Serial] " + abstractC789500UrJLIZJ.b + '-' + abstractC789500UrJLIZJ.a + " duration=" + jCurrentTimeMillis2 + "ms";
                        hybridLogger.getClass();
                        HybridLogger.LIZIZ("IdleTaskQueue", str, null, null);
                        C789530UrM.LJFF.set(false);
                        Long lValueOf = Long.valueOf(abstractC789500UrJLIZJ.f);
                        if (lValueOf.longValue() > 0) {
                            jLongValue = lValueOf.longValue();
                        } else {
                            jLongValue = 1000;
                        }
                        C789530UrM.LIZLLL.schedule(new Runnable() { // from class: X.0UrO
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                C789530UrM.LIZ.LIZLLL();
                            }
                        }, jLongValue, TimeUnit.MILLISECONDS);
                    }
                });
            }
        }
        do {
            final AbstractC789500UrJ<?> abstractC789500UrJLIZJ2 = LIZJ(true);
            if (abstractC789500UrJLIZJ2 != null) {
                if (!IdleSignalCenter.LIZ.LIZ()) {
                    LIZIZ(abstractC789500UrJLIZJ2, TaskStatus.TIMEOUT);
                } else {
                    LJ.execute(new Runnable() { // from class: X.0UrK
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            boolean z;
                            TaskStatus taskStatus;
                            long jCurrentTimeMillis = System.currentTimeMillis();
                            C789530UrM c789530UrM = C789530UrM.LIZ;
                            C789530UrM.LIZIZ(abstractC789500UrJLIZJ2, TaskStatus.RUNNING);
                            try {
                                AbstractC789500UrJ<?> abstractC789500UrJ = abstractC789500UrJLIZJ2;
                                Intrinsics.checkNotNull(abstractC789500UrJ, "null cannot be cast to non-null type com.bytedance.android.anniex.scene.handler.idle.IdleTask<kotlin.Any>");
                                abstractC789500UrJ.LIZIZ(abstractC789500UrJLIZJ2.h);
                                z = true;
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.ann1.sce.ha.idl1.IdleTaskQueue$executeParallelTask$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                                z = false;
                            }
                            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
                            C789530UrM c789530UrM2 = C789530UrM.LIZ;
                            AbstractC789500UrJ<?> abstractC789500UrJ2 = abstractC789500UrJLIZJ2;
                            if (z) {
                                taskStatus = TaskStatus.SUCCESS;
                            } else {
                                taskStatus = TaskStatus.FAILED;
                            }
                            C789530UrM.LIZIZ(abstractC789500UrJ2, taskStatus);
                            HybridLogger hybridLogger = HybridLogger.INSTANCE;
                            String str = "[Parallel] " + abstractC789500UrJLIZJ2.b + '-' + abstractC789500UrJLIZJ2.a + " duration=" + jCurrentTimeMillis2 + "ms";
                            hybridLogger.getClass();
                            HybridLogger.LIZIZ("IdleTaskQueue", str, null, null);
                        }
                    });
                }
                i++;
            } else {
                return;
            }
        } while (i < 3);
    }

    public final synchronized void LIZ(AbstractC789500UrJ task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Set<String> set = LIZJ;
        if (set.contains(task.a)) {
            return;
        }
        if (task.i != null && System.currentTimeMillis() > task.i.longValue()) {
            return;
        }
        LIZIZ.offer(task);
        set.add(task.a);
        LIZIZ(task, TaskStatus.QUEUED);
        LIZLLL();
    }

    public final AbstractC789500UrJ<?> LIZJ(boolean z) {
        PriorityQueue<AbstractC789500UrJ<?>> priorityQueue;
        AbstractC789500UrJ<?> abstractC789500UrJPeek;
        synchronized (this) {
            while (true) {
                priorityQueue = LIZIZ;
                abstractC789500UrJPeek = priorityQueue.peek();
                if (abstractC789500UrJPeek == null) {
                    return null;
                }
                if (abstractC789500UrJPeek.i == null || System.currentTimeMillis() <= abstractC789500UrJPeek.i.longValue()) {
                    break;
                }
                priorityQueue.poll();
                LIZJ.remove(abstractC789500UrJPeek.a);
                LIZIZ(abstractC789500UrJPeek, TaskStatus.TIMEOUT);
            }
            if (abstractC789500UrJPeek.g != z) {
                return null;
            }
            priorityQueue.poll();
            LIZJ.remove(abstractC789500UrJPeek.a);
            return abstractC789500UrJPeek;
        }
    }

    public static void LIZIZ(AbstractC789500UrJ abstractC789500UrJ, TaskStatus taskStatus) {
        LJI.put(TuplesKt.to(abstractC789500UrJ.b, abstractC789500UrJ.a), taskStatus);
        HybridLogger hybridLogger = HybridLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Status [");
        sb.append(abstractC789500UrJ.b);
        sb.append("][");
        sb.append(abstractC789500UrJ.a);
        sb.append("] -> ");
        sb.append(taskStatus);
        String strRelease = StringBuilderCache.release(sb);
        hybridLogger.getClass();
        HybridLogger.LIZIZ("IdleTaskQueue", strRelease, null, null);
        List<InterfaceC789460UrF> list = LJII.get(abstractC789500UrJ.b);
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC789460UrF) it.next()).LIZ(abstractC789500UrJ.b, abstractC789500UrJ.a, abstractC789500UrJ.c, abstractC789500UrJ.d, taskStatus);
            }
        }
        if (taskStatus == TaskStatus.SUCCESS || taskStatus == TaskStatus.FAILED || taskStatus == TaskStatus.TIMEOUT) {
            TaskType taskType = abstractC789500UrJ.b;
            String str = abstractC789500UrJ.d;
            HybridLogger hybridLogger2 = HybridLogger.INSTANCE;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("Report: type=");
            sb2.append(taskType);
            sb2.append(" tag=");
            sb2.append(str);
            sb2.append(" status=");
            sb2.append(taskStatus);
            String strRelease2 = StringBuilderCache.release(sb2);
            hybridLogger2.getClass();
            HybridLogger.LIZIZ("TaskReport", strRelease2, null, null);
        }
    }
}
