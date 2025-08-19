package X;

import android.util.SparseArray;
import com.bytedance.bdp.appbase.base.bdptask.BdpPoolImpl;
import com.bytedance.bdp.appbase.base.bdptask.BdpTask;
import com.bytedance.bdp.appbase.base.bdptask.GroupConfig;
import com.bytedance.bdp.appbase.base.bdptask.TaskExecuteStatusListener;
import com.bytedance.bdp.appbase.base.bdptask.TaskLifecycle;
import java.util.HashMap;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357831HBi implements InterfaceC2357921HBr {
    @Override // X.InterfaceC2357921HBr
    public final boolean LIZ(BdpTask task) {
        TaskExecuteStatusListener taskExecuteStatusListener;
        Intrinsics.checkNotNullParameter(task, "task");
        TaskLifecycle taskLifecycle = task.lifecycle;
        if (taskLifecycle != null && !Intrinsics.areEqual(taskLifecycle.getCurState(), TaskLifecycle.State.Start.INSTANCE)) {
            task.queueTimeUs = 0L;
            return true;
        }
        if (!task.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.EXECUTE)) {
            return true;
        }
        Object obj = BdpPoolImpl.LIZ;
        if (BdpPoolImpl.LJIILJJIL != null && task.taskType != BdpTask.TaskType.MAIN && (taskExecuteStatusListener = BdpPoolImpl.LJIILJJIL) != null) {
            taskExecuteStatusListener.taskStart(task);
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC2357921HBr
    public final void LIZIZ(BdpTask task) {
        TaskExecuteStatusListener taskExecuteStatusListener;
        Intrinsics.checkNotNullParameter(task, "task");
        if (!task.nonCancel()) {
            Object obj = BdpPoolImpl.LIZ;
            int i = task.taskId;
            ReentrantLock reentrantLock = BdpPoolImpl.LJIIL;
            reentrantLock.lock();
            try {
                SparseArray<BdpTask> sparseArray = BdpPoolImpl.LJIIJ;
                BdpTask bdpTask = sparseArray.get(i);
                if (bdpTask != null) {
                    HashMap<Object, Set<Integer>> map = BdpPoolImpl.LJIIJJI;
                    Set<Integer> set = map.get(BdpPoolImpl.LJ(bdpTask));
                    if (set != null) {
                        set.remove(Integer.valueOf(i));
                        if (set.isEmpty()) {
                            map.remove(BdpPoolImpl.LJ(bdpTask));
                        }
                    }
                    sparseArray.remove(i);
                }
                reentrantLock.unlock();
            } catch (Throwable th) {
                BdpPoolImpl.LJIIL.unlock();
                throw th;
            }
        }
        boolean taskStage$bdp_infrastructure_release = task.setTaskStage$bdp_infrastructure_release(BdpTask.Stage.FINISH);
        GroupConfig groupConfig = task.group;
        if (groupConfig != null) {
            groupConfig.LIZ.remove(Integer.valueOf(task.taskId));
            groupConfig.LIZLLL.lock();
            try {
                if (groupConfig.LIZIZ.get() > 0) {
                    groupConfig.LIZIZ.decrementAndGet();
                }
                groupConfig.LIZLLL.unlock();
                Object obj2 = BdpPoolImpl.LIZ;
                BdpTask bdpTaskLIZ = groupConfig.LIZ();
                if (bdpTaskLIZ != null) {
                    BdpPoolImpl.LJIIIIZZ(bdpTaskLIZ);
                }
            } catch (Throwable th2) {
                groupConfig.LIZLLL.unlock();
                throw th2;
            }
        }
        if (taskStage$bdp_infrastructure_release && task.runTimeUs > 0) {
            Object obj3 = BdpPoolImpl.LIZ;
            if (BdpPoolImpl.LJIILJJIL != null && task.taskType != BdpTask.TaskType.MAIN && (taskExecuteStatusListener = BdpPoolImpl.LJIILJJIL) != null) {
                taskExecuteStatusListener.taskFinish(task);
            }
        }
        AtomicInteger atomicInteger = BdpPoolImpl.LJIIIZ;
        if (atomicInteger.get() > 1) {
            AtomicBoolean atomicBoolean = BdpPoolImpl.LJ;
            if (atomicBoolean.compareAndSet(false, true)) {
                try {
                    BdpTask bdpTaskPoll = BdpPoolImpl.LJIIIIZZ.poll();
                    if (bdpTaskPoll == null && (bdpTaskPoll = BdpPoolImpl.LJII.poll()) == null) {
                        atomicBoolean.set(false);
                        return;
                    }
                    atomicInteger.decrementAndGet();
                    BdpPoolImpl.LJIIL(bdpTaskPoll);
                    atomicBoolean.set(false);
                } catch (Throwable th3) {
                    BdpPoolImpl.LJ.set(false);
                    throw th3;
                }
            }
        }
    }
}
