package X;

import android.os.Message;
import androidx.fragment.app.Fragment;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.TaskState;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.mob.AtomicTaskMob;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.parser.AtomicTaskTrigger;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.trigger.TriggerType;
import com.bytedance.locallife.aweme.groupon.bizmodule.halfdialog.NearbyHalfDialogManager;
import com.bytedance.locallife.aweme.groupon.container.impl.NearbyC2BaseFragment;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979100bTd implements WeakHandler.IHandler {
    public final C979040bTX a;
    public final C979110bTe b;
    public final C979150bTi c;

    @Override // com.bytedance.common.utility.collection.WeakHandler.IHandler
    public final void handleMsg(Message message) {
    }

    public C979100bTd(C979040bTX context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
        this.b = new C979110bTe(context);
        this.c = new C979150bTi(this);
    }

    public final void LIZ(List<? extends InterfaceC979120bTf<?>> tasks) {
        NearbyHalfDialogManager nearbyHalfDialogManagerFj;
        NearbyPageType nearbyPageType;
        Boolean boolValueOf;
        NearbyC2BaseFragment nearbyC2BaseFragment;
        NearbyC2BaseFragment nearbyC2BaseFragment2;
        Intrinsics.checkNotNullParameter(tasks, "tasks");
        C979110bTe c979110bTe = this.b;
        c979110bTe.getClass();
        Iterator<T> it = tasks.iterator();
        while (it.hasNext()) {
            c979110bTe.LIZ((InterfaceC979120bTf) it.next());
        }
        Iterator<T> it2 = tasks.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            if (((InterfaceC979120bTf) next).LIZLLL()) {
                if (next != null) {
                    LIZJ(TriggerType.Immediately, null);
                }
            }
        }
        for (Object obj : tasks) {
            if (Intrinsics.areEqual(((InterfaceC979120bTf) obj).triggerType().getTrigger(), TriggerType.onHalfScreenDialogCloseOrNotShow.getTrigger())) {
                Fragment fragment = this.a.LIZIZ;
                if ((fragment instanceof NearbyC2BaseFragment) && (nearbyC2BaseFragment2 = (NearbyC2BaseFragment) fragment) != null) {
                    nearbyHalfDialogManagerFj = nearbyC2BaseFragment2.fj();
                } else {
                    nearbyHalfDialogManagerFj = null;
                }
                Fragment fragment2 = this.a.LIZIZ;
                if (!(fragment2 instanceof NearbyC2BaseFragment) || (nearbyC2BaseFragment = (NearbyC2BaseFragment) fragment2) == null || (nearbyPageType = nearbyC2BaseFragment.f7938m) == null) {
                    nearbyPageType = NearbyPageType.TAB_GROUP_BUY;
                }
                if (nearbyHalfDialogManagerFj != null) {
                    boolValueOf = Boolean.valueOf(nearbyHalfDialogManagerFj.LJFF());
                } else {
                    boolValueOf = null;
                }
                if (!C547560LSt.LIZLLL(boolValueOf, false) && C989900bl3.LJIIIZ(nearbyPageType) == null) {
                    if (obj != null) {
                        LIZJ(TriggerType.onHalfScreenDialogCloseOrNotShow, null);
                        return;
                    }
                    return;
                }
            }
        }
    }

    public final void LIZIZ(TransmitHandler transmitHandler, final InterfaceC979120bTf interfaceC979120bTf) {
        Runnable runnable = new Runnable() { // from class: X.0bTZ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C979010bTU c979010bTULJI = interfaceC979120bTf.LJI(this.a);
                if (c979010bTULJI.LIZ) {
                    interfaceC979120bTf.LJIIJ(this.a);
                    String taskId = interfaceC979120bTf.getId();
                    Intrinsics.checkNotNullParameter(taskId, "taskId");
                    AtomicTaskMob.LIZJ("groupon_run_task_result", new C396701Zi(taskId, 300, "success").LIZ());
                    return;
                }
                interfaceC979120bTf.LJFF(this.a, c979010bTULJI);
                int i = C781520UeR.LIZ[c979010bTULJI.LIZIZ.ordinal()];
                if (i != 1) {
                    if (i == 2) {
                        this.b.LIZ(interfaceC979120bTf);
                        String taskId2 = interfaceC979120bTf.getId();
                        Intrinsics.checkNotNullParameter(taskId2, "taskId");
                        AtomicTaskMob.LIZJ("groupon_run_task_result", new C396701Zi(taskId2, 302, "error").LIZ());
                        return;
                    }
                    throw new NoWhenBranchMatchedException();
                }
                String taskId3 = interfaceC979120bTf.getId();
                Intrinsics.checkNotNullParameter(taskId3, "taskId");
                AtomicTaskMob.LIZJ("groupon_run_task_result", new C396701Zi(taskId3, 301, "error").LIZ());
            }
        };
        if (interfaceC979120bTf.LJIIJJI() > 0.0f) {
            transmitHandler.postDelayed(runnable, (long) (interfaceC979120bTf.LJIIJJI() * 1000));
        } else {
            transmitHandler.post(runnable);
        }
    }

    public final void LIZJ(TriggerType triggerType, C979280bTv c979280bTv) {
        boolean z;
        String str;
        String triggerType2;
        String triggerType3;
        String str2;
        Intrinsics.checkNotNullParameter(triggerType, "triggerType");
        C979110bTe c979110bTe = this.b;
        c979110bTe.getClass();
        if (!Intrinsics.areEqual(triggerType.getTrigger(), TriggerType.Immediately.getTrigger())) {
            Iterator it = ((ArrayList) c979110bTe.LIZLLL).iterator();
            while (it.hasNext()) {
                InterfaceC979120bTf<?> interfaceC979120bTf = (InterfaceC979120bTf) it.next();
                AtomicTaskTrigger atomicTaskTriggerLIZJ = interfaceC979120bTf.LIZJ();
                if (atomicTaskTriggerLIZJ != null) {
                    triggerType2 = atomicTaskTriggerLIZJ.getTriggerType();
                } else {
                    triggerType2 = null;
                }
                if (Intrinsics.areEqual(triggerType2, triggerType.getTrigger())) {
                    c979110bTe.LIZIZ.getClass();
                    if (C979130bTg.LIZIZ(interfaceC979120bTf, c979280bTv)) {
                        String taskId = interfaceC979120bTf.getId();
                        Intrinsics.checkNotNullParameter(taskId, "taskId");
                        AtomicTaskMob.LIZJ("groupon_trigger_task", new C396701Zi(taskId, 202, "error").LIZ());
                        c979110bTe.LIZIZ(interfaceC979120bTf);
                    }
                } else {
                    AtomicTaskTrigger atomicTaskTriggerLIZJ2 = interfaceC979120bTf.LIZJ();
                    if (atomicTaskTriggerLIZJ2 != null) {
                        triggerType3 = atomicTaskTriggerLIZJ2.getTriggerType();
                    } else {
                        triggerType3 = null;
                    }
                    if (Intrinsics.areEqual(triggerType3, TriggerType.triggerCombination.getTrigger())) {
                        c979110bTe.LIZIZ.getClass();
                        String trigger = triggerType.getTrigger();
                        if (c979280bTv != null) {
                            str2 = c979280bTv.LIZ;
                        } else {
                            str2 = null;
                        }
                        if (interfaceC979120bTf.LJ(trigger, str2)) {
                            String taskId2 = interfaceC979120bTf.getId();
                            Intrinsics.checkNotNullParameter(taskId2, "taskId");
                            AtomicTaskMob.LIZJ("groupon_trigger_task", new C396701Zi(taskId2, 202, "error").LIZ());
                            c979110bTe.LIZIZ(interfaceC979120bTf);
                        }
                    }
                }
            }
        }
        C979110bTe c979110bTe2 = this.b;
        c979110bTe2.getClass();
        if (c979110bTe2.LIZ.containsKey(triggerType.getTrigger())) {
            HashSet<String> hashSet = new HashSet<>();
            PriorityBlockingQueue<InterfaceC979120bTf<?>> priorityBlockingQueue = c979110bTe2.LIZ.get(triggerType.getTrigger());
            if (priorityBlockingQueue != null) {
                ArrayList arrayList = new ArrayList();
                Iterator<InterfaceC979120bTf<?>> it2 = priorityBlockingQueue.iterator();
                while (it2.hasNext()) {
                    InterfaceC979120bTf<?> next = it2.next();
                    InterfaceC979120bTf<?> task = next;
                    C979130bTg c979130bTg = c979110bTe2.LIZIZ;
                    Intrinsics.checkNotNull(task);
                    c979130bTg.getClass();
                    Intrinsics.checkNotNullParameter(task, "task");
                    if (task.LJIIIZ() == TaskState.Pending) {
                        arrayList.add(next);
                    }
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    Object next2 = it3.next();
                    InterfaceC979120bTf interfaceC979120bTf2 = (InterfaceC979120bTf) next2;
                    C979130bTg c979130bTg2 = c979110bTe2.LIZIZ;
                    Intrinsics.checkNotNull(interfaceC979120bTf2);
                    c979130bTg2.getClass();
                    if (C979130bTg.LIZIZ(interfaceC979120bTf2, c979280bTv)) {
                        arrayList2.add(next2);
                    }
                }
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = arrayList2.iterator();
                while (it4.hasNext()) {
                    Object next3 = it4.next();
                    InterfaceC979120bTf<?> interfaceC979120bTf3 = (InterfaceC979120bTf) next3;
                    C979130bTg c979130bTg3 = c979110bTe2.LIZIZ;
                    Intrinsics.checkNotNull(interfaceC979120bTf3);
                    if (c979130bTg3.LIZ(interfaceC979120bTf3, hashSet)) {
                        arrayList3.add(next3);
                    }
                }
                StringBuilder sb = new StringBuilder("AtomicQueue trigger: ");
                sb.append(triggerType.getTrigger());
                sb.append(" tasks: ");
                ArrayList arrayList4 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                Iterator it5 = arrayList3.iterator();
                while (it5.hasNext()) {
                    arrayList4.add(((InterfaceC979120bTf) it5.next()).getId());
                }
                sb.append(arrayList4);
                CrashlyticsWrapper.log(4, "AtomicTask", sb.toString());
                c979110bTe2.LIZJ.addAll(arrayList3);
                Iterator it6 = arrayList3.iterator();
                while (it6.hasNext()) {
                    AtomicTaskMob.LIZIZ(((InterfaceC979120bTf) it6.next()).getId());
                }
            }
        }
        HashSet<String> hashSet2 = new HashSet<>();
        PriorityBlockingQueue<InterfaceC979120bTf<?>> priorityBlockingQueue2 = c979110bTe2.LIZ.get(TriggerType.triggerCombination.getTrigger());
        if (priorityBlockingQueue2 != null) {
            ArrayList arrayList5 = new ArrayList();
            Iterator<InterfaceC979120bTf<?>> it7 = priorityBlockingQueue2.iterator();
            while (it7.hasNext()) {
                InterfaceC979120bTf<?> next4 = it7.next();
                InterfaceC979120bTf<?> task2 = next4;
                C979130bTg c979130bTg4 = c979110bTe2.LIZIZ;
                Intrinsics.checkNotNull(task2);
                c979130bTg4.getClass();
                Intrinsics.checkNotNullParameter(task2, "task");
                if (task2.LJIIIZ() == TaskState.Pending) {
                    arrayList5.add(next4);
                }
            }
            ArrayList arrayList6 = new ArrayList();
            Iterator it8 = arrayList5.iterator();
            while (it8.hasNext()) {
                Object next5 = it8.next();
                InterfaceC979120bTf interfaceC979120bTf4 = (InterfaceC979120bTf) next5;
                C979130bTg c979130bTg5 = c979110bTe2.LIZIZ;
                Intrinsics.checkNotNull(interfaceC979120bTf4);
                c979130bTg5.getClass();
                if (C979130bTg.LIZIZ(interfaceC979120bTf4, c979280bTv)) {
                    arrayList6.add(next5);
                }
            }
            ArrayList arrayList7 = new ArrayList();
            Iterator it9 = arrayList6.iterator();
            while (it9.hasNext()) {
                Object next6 = it9.next();
                InterfaceC979120bTf task3 = (InterfaceC979120bTf) next6;
                C979130bTg c979130bTg6 = c979110bTe2.LIZIZ;
                Intrinsics.checkNotNull(task3);
                c979130bTg6.getClass();
                Intrinsics.checkNotNullParameter(task3, "task");
                String trigger2 = triggerType.getTrigger();
                if (c979280bTv != null) {
                    str = c979280bTv.LIZ;
                    z = true;
                } else {
                    z = true;
                    str = null;
                }
                if (task3.LJIIIIZZ(trigger2, str, z)) {
                    arrayList7.add(next6);
                }
            }
            ArrayList arrayList8 = new ArrayList();
            Iterator it10 = arrayList7.iterator();
            while (it10.hasNext()) {
                Object next7 = it10.next();
                InterfaceC979120bTf<?> interfaceC979120bTf5 = (InterfaceC979120bTf) next7;
                C979130bTg c979130bTg7 = c979110bTe2.LIZIZ;
                Intrinsics.checkNotNull(interfaceC979120bTf5);
                if (c979130bTg7.LIZ(interfaceC979120bTf5, hashSet2)) {
                    arrayList8.add(next7);
                }
            }
            StringBuilder sb2 = new StringBuilder("AtomicQueue trigger: ");
            sb2.append(triggerType.getTrigger());
            sb2.append(" tasks: ");
            ArrayList arrayList9 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList8, 10));
            Iterator it11 = arrayList8.iterator();
            while (it11.hasNext()) {
                arrayList9.add(((InterfaceC979120bTf) it11.next()).getId());
            }
            sb2.append(arrayList9);
            CrashlyticsWrapper.log(4, "AtomicTask", sb2.toString());
            c979110bTe2.LIZJ.addAll(arrayList8);
            Iterator it12 = arrayList8.iterator();
            while (it12.hasNext()) {
                AtomicTaskMob.LIZIZ(((InterfaceC979120bTf) it12.next()).getId());
            }
        }
        C979110bTe c979110bTe3 = this.b;
        Iterator it13 = ((ArrayList) c979110bTe3.LJ).iterator();
        while (it13.hasNext()) {
            c979110bTe3.LIZJ((InterfaceC979120bTf) it13.next());
        }
        ((ArrayList) c979110bTe3.LJ).clear();
        while (!this.b.LIZJ.isEmpty()) {
            InterfaceC979120bTf<?> interfaceC979120bTfPoll = this.b.LIZJ.poll();
            if (interfaceC979120bTfPoll != null) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("AtomicDispatcher id: ");
                sb3.append(interfaceC979120bTfPoll.getId());
                sb3.append(" taskType: ");
                sb3.append(interfaceC979120bTfPoll.taskType());
                sb3.append(" priority: ");
                sb3.append(interfaceC979120bTfPoll.priority());
                sb3.append(' ');
                CrashlyticsWrapper.log(4, "AtomicTask", StringBuilderCache.release(sb3));
                interfaceC979120bTfPoll.LIZ(TaskState.Running);
                this.c.getClass();
                if (C774990ULm.LIZ[interfaceC979120bTfPoll.threadMode().ordinal()] == 1) {
                    C783450UhY c783450UhY = C783450UhY.LIZ;
                    if (C783450UhY.LIZIZ == null) {
                        synchronized (c783450UhY) {
                            if (C783450UhY.LIZIZ == null) {
                                PthreadHandlerThreadV2 pthreadHandlerThreadV2 = new PthreadHandlerThreadV2("AtomicTaskThread");
                                ThreadMethodProxy.start(pthreadHandlerThreadV2);
                                TransmitHandler transmitHandler = new TransmitHandler(pthreadHandlerThreadV2.getLooper());
                                QmiHandler.setName2(transmitHandler, "AtomicTaskExecutor_work_workHandler");
                                C783450UhY.LIZIZ = transmitHandler;
                            }
                        }
                    }
                    TransmitHandler transmitHandler2 = C783450UhY.LIZIZ;
                    Intrinsics.checkNotNull(transmitHandler2);
                    LIZIZ(transmitHandler2, interfaceC979120bTfPoll);
                } else {
                    LIZIZ(C783450UhY.LIZJ, interfaceC979120bTfPoll);
                }
                interfaceC979120bTfPoll.LIZ(TaskState.Finished);
                C979150bTi c979150bTi = this.c;
                c979150bTi.getClass();
                if (interfaceC979120bTfPoll.LIZIZ()) {
                    interfaceC979120bTfPoll.LIZ(TaskState.Pending);
                } else {
                    c979150bTi.LIZ.b.LIZJ(interfaceC979120bTfPoll);
                }
            }
        }
    }
}
