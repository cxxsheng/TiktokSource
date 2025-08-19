package X;

import android.os.Message;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolService;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.BdpTrace;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.PoolStatus;
import com.bytedance.bdp.appbase.base.bdptask.SubmitType;
import com.bytedance.bdp.appbase.base.bdptask.TaskExecuteStatusListener;
import com.bytedance.bdp.appbase.base.bdptask.TracePoint;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.defaults.thread.BdpThreadService;
import java.lang.Thread;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357811HBg implements BdpPoolService {
    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final <T> List<Future<T>> invokeAll(BdpTask task) {
        Intrinsics.checkNotNullParameter(task, "task");
        return null;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final Thread.UncaughtExceptionHandler getUncaughtExceptionHandler() {
        return BdpPoolImpl.LJI;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final BdpTask getThreadTask() {
        return BdpPoolImpl.LIZIZ.LIZJ.get();
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void preStartPoolThreads() {
        Object obj = BdpPoolImpl.LIZ;
        ((BdpThreadService) BdpManager.getInst().getService(BdpThreadService.class)).preStartAllCoreThreads();
        BdpPoolImpl.LIZIZ.LJIIJ.prestartAllCoreThreads();
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void triggerMainTask() {
        C1HBW<?> c1hbwPeek;
        LinkedList<TracePoint> linkedList;
        Object obj = BdpPoolImpl.LIZ;
        C2357821HBh c2357821HBh = BdpPoolImpl.LIZIZ;
        while (!c2357821HBh.LIZLLL && (c1hbwPeek = c2357821HBh.LJII.peek()) != null && c1hbwPeek.a.mainUrgent) {
            BdpTask bdpTask = c2357821HBh.LIZJ.get();
            boolean z = BdpTrace.ENABLE;
            if (z) {
                linkedList = C2270171Dme.LIZIZ.get();
            } else {
                linkedList = null;
            }
            try {
                c2357821HBh.LJ().handleMessage(c2357821HBh.LJ().obtainMessage(1, c1hbwPeek.a.trace));
                c2357821HBh.LIZJ.set(bdpTask);
                if (z) {
                    C2270171Dme.LIZIZ.set(linkedList);
                }
            } catch (Throwable th) {
                c2357821HBh.LIZJ.set(bdpTask);
                if (BdpTrace.ENABLE) {
                    C2270171Dme.LIZIZ.set(linkedList);
                }
                throw th;
            }
        }
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void setTaskExecuteStatusListener(TaskExecuteStatusListener taskExecuteStatusListener) {
        Object obj = BdpPoolImpl.LIZ;
        BdpPoolImpl.LJIILJJIL = taskExecuteStatusListener;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void setUncaughtExceptionHandler(Thread.UncaughtExceptionHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Object obj = BdpPoolImpl.LIZ;
        BdpPoolImpl.LJI = handler;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void updateLifecycle(int i) {
        BdpTask bdpTaskLJFF = BdpPoolImpl.LJFF(i);
        if (bdpTaskLJFF != null) {
            BdpPoolImpl.LJIILIIL(bdpTaskLJFF);
        }
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final <T> void cancelAll(List<? extends Future<T>> futures) {
        Intrinsics.checkNotNullParameter(futures, "futures");
        Object obj = BdpPoolImpl.LIZ;
        Iterator<T> it = futures.iterator();
        while (it.hasNext()) {
            ((Future) it.next()).cancel(true);
        }
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final Object futureGet(int i) {
        C1HBW<?> c1hbw;
        BdpTask bdpTaskLJFF = BdpPoolImpl.LJFF(i);
        if (bdpTaskLJFF != null && (c1hbw = bdpTaskLJFF.futureTask) != null) {
            return c1hbw.get();
        }
        return null;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final int getMaxConcurrentAndReset(BdpTask.TaskType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = BdpPoolImpl.LIZ;
        C2357821HBh c2357821HBh = BdpPoolImpl.LIZIZ;
        c2357821HBh.getClass();
        int i = C1HBP.LIZ[type.ordinal()];
        int i2 = 1;
        if (i == 1 || i == 2 || i == 3) {
            BlockingQueueC2357841HBj<C1HBW<?>> blockingQueueC2357841HBjLJI = c2357821HBh.LJI();
            blockingQueueC2357841HBjLJI.getClass();
            i2 = 0;
            if (type == BdpTask.TaskType.IO) {
                int i3 = blockingQueueC2357841HBjLJI.c;
                blockingQueueC2357841HBjLJI.c = 0;
                return i3;
            }
            if (type == BdpTask.TaskType.CPU) {
                int i4 = blockingQueueC2357841HBjLJI.d;
                blockingQueueC2357841HBjLJI.d = 0;
                return i4;
            }
            if (type == BdpTask.TaskType.OWN) {
                int i5 = blockingQueueC2357841HBjLJI.e;
                blockingQueueC2357841HBjLJI.e = 0;
                return i5;
            }
        }
        return i2;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final PoolStatus getPoolStatus(BdpTask.TaskType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Object obj = BdpPoolImpl.LIZ;
        C2357821HBh c2357821HBh = BdpPoolImpl.LIZIZ;
        c2357821HBh.getClass();
        int i = C1HBP.LIZ[type.ordinal()];
        if (i != 1 && i != 2 && i != 3) {
            if (i != 4) {
                if (i == 5) {
                    return new PoolStatus(type, 1, c2357821HBh.LJII.size());
                }
                throw new NoWhenBranchMatchedException();
            }
            return new PoolStatus(type, 1, c2357821HBh.LJI.size());
        }
        BlockingQueueC2357841HBj<C1HBW<?>> blockingQueueC2357841HBjLJI = c2357821HBh.LJI();
        return new PoolStatus(type, blockingQueueC2357841HBjLJI.LIZ(type).get(), ((BlockingQueueC2357861HBl) ((ArrayList) blockingQueueC2357841HBjLJI.b).get(blockingQueueC2357841HBjLJI.a.LIZJ(type))).size());
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final int execute(BdpTask task) {
        ConcurrentHashMap<Integer, BdpTask> concurrentHashMap;
        Intrinsics.checkNotNullParameter(task, "task");
        Object obj = BdpPoolImpl.LIZ;
        long j = 1000;
        task.createTimeUs = System.nanoTime() / j;
        GroupConfig groupConfig = task.group;
        if (groupConfig != null && (concurrentHashMap = groupConfig.LIZ) != null) {
            concurrentHashMap.put(Integer.valueOf(task.taskId), task);
        }
        if (task.syncSubmit() || (task.priorityLevel.level <= 0 && BdpPoolImpl.LJII.isEmpty() && BdpPoolImpl.LJIIIIZZ.isEmpty() && BdpPoolImpl.LIZLLL.get() == 0 && task.delayMillis == 0)) {
            task.submitType = SubmitType.Sync;
            BdpPoolImpl.LIZ(task);
            BdpPoolImpl.LJIIL(task);
        } else {
            if (task.taskType != BdpTask.TaskType.OWN && !task.queueHead && task.priorityLevel.level >= 0) {
                task.submitType = SubmitType.HAsync;
                BdpPoolImpl.LIZ(task);
                if (BdpPoolImpl.LJII.offer(task)) {
                    BdpPoolImpl.LJIIIZ.incrementAndGet();
                }
            } else {
                task.submitType = SubmitType.Async;
                BdpPoolImpl.LIZ(task);
                if (BdpPoolImpl.LJIIIIZZ.offer(task)) {
                    BdpPoolImpl.LJIIIZ.incrementAndGet();
                }
            }
            if (BdpPoolImpl.LIZJ.compareAndSet(false, true)) {
                Message messageObtainMessage = BdpPoolImpl.LIZLLL().obtainMessage(2, null);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mDelayHandler.obtainMessage(SUBMIT_CODE, null)");
                BdpPoolImpl.LIZLLL().sendMessage(messageObtainMessage);
            }
        }
        task.submitTimeUs = System.nanoTime() / j;
        return task.taskId;
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void cancelTask(int i, boolean z) {
        BdpPoolImpl.LIZIZ(i, z);
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void cancelTask(BdpTask task, boolean z) {
        Intrinsics.checkNotNullParameter(task, "task");
        BdpPoolImpl.LIZJ(task, z);
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void cancelGroup(GroupConfig group, boolean z) {
        Intrinsics.checkNotNullParameter(group, "group");
        Object obj = BdpPoolImpl.LIZ;
        for (Map.Entry<Integer, BdpTask> entry : group.LIZ.entrySet()) {
            Object obj2 = BdpPoolImpl.LIZ;
            BdpPoolImpl.LIZJ(entry.getValue(), z);
        }
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final void cancelRunnable(Runnable runnable, boolean z) {
        Object obj = BdpPoolImpl.LIZ;
        if (runnable != null) {
            List listLJI = BdpPoolImpl.LJI(runnable);
            if (listLJI != null) {
                Iterator it = listLJI.iterator();
                while (it.hasNext()) {
                    BdpPoolImpl.LIZIZ(((Number) it.next()).intValue(), z);
                }
            }
            Message messageObtainMessage = BdpPoolImpl.LIZLLL().obtainMessage(4, TuplesKt.to(runnable, Boolean.valueOf(z)));
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "mDelayHandler.obtainMess…to mayInterruptIfRunning)");
            BdpPoolImpl.LIZLLL().sendMessage(messageObtainMessage);
        }
    }

    @Override // com.bytedance.bdp.appbase.base.bdptask.BdpPoolService
    public final Object futureGet(int i, long j, TimeUnit unit) {
        C1HBW<?> c1hbw;
        Intrinsics.checkNotNullParameter(unit, "unit");
        Object obj = BdpPoolImpl.LIZ;
        BdpTask bdpTaskLJFF = BdpPoolImpl.LJFF(i);
        if (bdpTaskLJFF != null && (c1hbw = bdpTaskLJFF.futureTask) != null) {
            return c1hbw.get(j, unit);
        }
        return null;
    }
}
