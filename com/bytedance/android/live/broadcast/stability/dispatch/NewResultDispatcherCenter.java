package com.bytedance.android.live.broadcast.stability.dispatch;

import X.AbstractC1455930nsi;
import X.C03U6;
import X.C1456000nsp;
import X.C1594080rTX;
import X.InterfaceC1456010nsq;
import X.InterfaceC1456030nss;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class NewResultDispatcherCenter implements InterfaceC1456030nss {
    public TaskLevel LIZJ;
    public final HashMap<Integer, PriorityQueue<InterfaceC1456010nsq>> LIZ = new HashMap<>();
    public final HashMap<AbstractC1455930nsi, InterfaceC1456010nsq> LIZIZ = new HashMap<>();
    public final CompositeDisposable LIZLLL = new CompositeDisposable();

    @Override // X.InterfaceC1456030nss
    public final void LIZIZ(DataCenter dataCenter, AnchorStrategyConfig config) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // X.InterfaceC1456030nss
    public final void onClear() {
        this.LIZLLL.clear();
        this.LIZ.clear();
        this.LIZIZ.clear();
    }

    @Override // X.InterfaceC1456030nss
    public final boolean LJ() {
        TaskLevel taskLevel = this.LIZJ;
        if (taskLevel != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("dispatch once. ");
            sb.append(taskLevel.getLevel());
            ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
            LJFF(this, taskLevel);
            return true;
        }
        ALogger.i("AnchorStableMode", "no level now.");
        return false;
    }

    public NewResultDispatcherCenter() {
        TaskLevel.Companion.getClass();
        Iterator<T> it = TaskLevel.levelAll$delegate.getValue().iterator();
        while (it.hasNext()) {
            this.LIZ.put(Integer.valueOf(((TaskLevel) it.next()).getLevel()), new PriorityQueue<>());
        }
    }

    @Override // X.InterfaceC1456030nss
    public final void LIZ(AbstractC1455930nsi type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<Map.Entry<Integer, PriorityQueue<InterfaceC1456010nsq>>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            C03U6.LIZ(it.next().getValue(), new ALambdaS914S0100000_30(type, 250));
        }
        this.LIZIZ.remove(type);
    }

    @Override // X.InterfaceC1456030nss
    public final void LIZJ(C1594080rTX c1594080rTX) {
        int level;
        if (c1594080rTX != null) {
            level = c1594080rTX.LIZIZ(TaskLevel.P_UNKNOWN.getLevel());
        } else {
            level = TaskLevel.P_UNKNOWN.getLevel();
        }
        TaskLevel.Companion.getClass();
        TaskLevel taskLevelLIZ = C1456000nsp.LIZ(level);
        LJFF(this, taskLevelLIZ);
        this.LIZJ = taskLevelLIZ;
    }

    @Override // X.InterfaceC1456030nss
    public final void LIZLLL(InterfaceC1456010nsq task) {
        TaskLevel taskLevel;
        Intrinsics.checkNotNullParameter(task, "task");
        for (TaskLevel taskLevel2 : task.getLevels()) {
            int level = taskLevel2.getLevel();
            if (this.LIZ.get(Integer.valueOf(level)) == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Error level ");
                sb.append(level);
                sb.append('.');
                ALogger.e("AnchorStableMode", StringBuilderCache.release(sb));
            }
            PriorityQueue<InterfaceC1456010nsq> priorityQueue = this.LIZ.get(Integer.valueOf(level));
            if (priorityQueue != null) {
                priorityQueue.add(task);
            }
            if (level > TaskLevel.P0.getLevel() && (taskLevel = this.LIZJ) != null && level == taskLevel.getLevel() && task.enable()) {
                task.E1(taskLevel2);
                this.LIZIZ.put(task.LJJII(), task);
            }
        }
    }

    public static void LJFF(NewResultDispatcherCenter newResultDispatcherCenter, TaskLevel taskLevel) {
        newResultDispatcherCenter.getClass();
        if (taskLevel != TaskLevel.P0) {
            PriorityQueue<InterfaceC1456010nsq> priorityQueue = newResultDispatcherCenter.LIZ.get(Integer.valueOf(taskLevel.getLevel()));
            if (priorityQueue != null) {
                Iterator<InterfaceC1456010nsq> it = priorityQueue.iterator();
                while (it.hasNext()) {
                    InterfaceC1456010nsq next = it.next();
                    String strLIZ = next.LJJII().LIZ();
                    boolean zContainsKey = newResultDispatcherCenter.LIZIZ.containsKey(next.LJJII());
                    boolean zOnlyOnce = next.onlyOnce();
                    if (next.enable()) {
                        if (zContainsKey && zOnlyOnce) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("not run task ");
                            sb.append(strLIZ);
                            sb.append(", is run once");
                            ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("run task ");
                            sb2.append(strLIZ);
                            ALogger.i("AnchorStableMode", StringBuilderCache.release(sb2));
                            Intrinsics.checkNotNull(next);
                            next.E1(taskLevel);
                            newResultDispatcherCenter.LIZIZ.put(next.LJJII(), next);
                        }
                    } else if (zContainsKey) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("recover ");
                        sb3.append(strLIZ);
                        sb3.append(" when disable");
                        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb3));
                        Intrinsics.checkNotNull(next);
                        InterfaceC1456010nsq interfaceC1456010nsqRemove = newResultDispatcherCenter.LIZIZ.remove(next.LJJII());
                        if (interfaceC1456010nsqRemove != null) {
                            interfaceC1456010nsqRemove.h1();
                        }
                    } else {
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("not run task ");
                        sb4.append(strLIZ);
                        sb4.append(", disable.");
                        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb4));
                    }
                }
                return;
            }
            return;
        }
        for (Map.Entry<AbstractC1455930nsi, InterfaceC1456010nsq> entry : newResultDispatcherCenter.LIZIZ.entrySet()) {
            StringBuilder sb5 = StringBuilderCache.get();
            sb5.append("recover ");
            sb5.append(entry.getValue().LJJII().LIZ());
            ALogger.i("AnchorStableMode", StringBuilderCache.release(sb5));
            entry.getValue().h1();
        }
        newResultDispatcherCenter.LIZIZ.clear();
        PriorityQueue<InterfaceC1456010nsq> priorityQueue2 = newResultDispatcherCenter.LIZ.get(Integer.valueOf(TaskLevel.P0.getLevel()));
        if (priorityQueue2 != null) {
            Iterator<InterfaceC1456010nsq> it2 = priorityQueue2.iterator();
            while (it2.hasNext()) {
                InterfaceC1456010nsq next2 = it2.next();
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append("run p0 task ");
                sb6.append(next2.LJJII().LIZ());
                ALogger.i("AnchorStableMode", StringBuilderCache.release(sb6));
                next2.E1(TaskLevel.P0);
            }
        }
    }
}
