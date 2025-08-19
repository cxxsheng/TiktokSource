package com.bytedance.android.live.broadcast.stability.dispatch;

import X.AbstractC1455930nsi;
import X.C03U6;
import X.C1456000nsp;
import X.C1594080rTX;
import X.InterfaceC1456010nsq;
import X.InterfaceC1456030nss;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.broadcast.api.stable.AnchorStrategyConfig;
import com.bytedance.android.live.broadcast.api.stable.TaskLevel;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.PriorityQueue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class ResultDispatcherCenter implements InterfaceC1456030nss {
    public TaskLevel LIZJ;
    public boolean LIZLLL;
    public final HashMap<Integer, PriorityQueue<InterfaceC1456010nsq>> LIZ = new HashMap<>();
    public final HashMap<String, InterfaceC1456010nsq> LIZIZ = new HashMap<>();
    public final CompositeDisposable LJ = new CompositeDisposable();

    @Override // X.InterfaceC1456030nss
    public final boolean LJ() {
        return true;
    }

    @Override // X.InterfaceC1456030nss
    public final void onClear() {
        this.LJ.clear();
        this.LIZ.clear();
        this.LIZIZ.clear();
    }

    public ResultDispatcherCenter() {
        TaskLevel.Companion.getClass();
        Iterator<T> it = TaskLevel.aboveP1$delegate.getValue().iterator();
        while (it.hasNext()) {
            this.LIZ.put(Integer.valueOf(((TaskLevel) it.next()).getLevel()), new PriorityQueue<>());
        }
    }

    @Override // X.InterfaceC1456030nss
    public final void LIZ(AbstractC1455930nsi type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Iterator<Map.Entry<Integer, PriorityQueue<InterfaceC1456010nsq>>> it = this.LIZ.entrySet().iterator();
        while (it.hasNext()) {
            C03U6.LIZ(it.next().getValue(), new ALambdaS914S0100000_30(type, 251));
        }
        this.LIZIZ.remove(type.LIZ);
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
        LJFF(taskLevelLIZ, false);
        this.LIZJ = taskLevelLIZ;
    }

    @Override // X.InterfaceC1456030nss
    public final void LIZLLL(InterfaceC1456010nsq task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Iterator<T> it = task.getLevels().iterator();
        while (it.hasNext()) {
            int level = ((TaskLevel) it.next()).getLevel();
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
        }
    }

    @Override // X.InterfaceC1456030nss
    public final void LIZIZ(DataCenter dataCenter, AnchorStrategyConfig config) {
        Disposable disposableSubscribe;
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZLLL = config.LIZLLL.invoke(dataCenter).booleanValue();
        Observable<Boolean> observable = config.LJ;
        if (observable != null && (disposableSubscribe = observable.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 252), 150))) != null) {
            RxUtilKt.LIZIZ(disposableSubscribe, this.LJ);
        }
    }

    public final void LJFF(TaskLevel taskLevel, boolean z) {
        if (taskLevel != TaskLevel.P0 && !z) {
            PriorityQueue<InterfaceC1456010nsq> priorityQueue = this.LIZ.get(Integer.valueOf(taskLevel.getLevel()));
            if (priorityQueue != null) {
                Iterator<InterfaceC1456010nsq> it = priorityQueue.iterator();
                while (it.hasNext()) {
                    InterfaceC1456010nsq next = it.next();
                    String str = next.LJJII().LIZ;
                    if (this.LIZIZ.containsKey(str) && next.onlyOnce()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("not run task ");
                        sb.append(str);
                        sb.append(", is run once");
                        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb));
                    } else if (next.enable()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("run task ");
                        sb2.append(str);
                        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb2));
                        next.E1(taskLevel);
                        this.LIZIZ.put(str, next);
                    } else {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("not run task ");
                        sb3.append(str);
                        sb3.append(", disable.");
                        ALogger.i("AnchorStableMode", StringBuilderCache.release(sb3));
                    }
                }
                return;
            }
            return;
        }
        for (Map.Entry<String, InterfaceC1456010nsq> entry : this.LIZIZ.entrySet()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("recover ");
            sb4.append(entry.getValue().LJJII().LIZ);
            ALogger.i("AnchorStableMode", StringBuilderCache.release(sb4));
            entry.getValue().h1();
        }
        this.LIZIZ.clear();
        PriorityQueue<InterfaceC1456010nsq> priorityQueue2 = this.LIZ.get(Integer.valueOf(TaskLevel.P0.getLevel()));
        if (priorityQueue2 != null) {
            Iterator<InterfaceC1456010nsq> it2 = priorityQueue2.iterator();
            while (it2.hasNext()) {
                InterfaceC1456010nsq next2 = it2.next();
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append("run p0 task ");
                sb5.append(next2.LJJII().LIZ);
                ALogger.i("AnchorStableMode", StringBuilderCache.release(sb5));
                next2.E1(TaskLevel.P0);
            }
        }
    }
}
