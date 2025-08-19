package X;

import Y.AComparatorS804S0100000_23;
import com.bytedance.locallife.aweme.groupon.basicmodule.task.constants.TaskState;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.PriorityBlockingQueue;
import kotlin.jvm.internal.AFLambdaS436S0000000_23;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bTe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979110bTe {
    public final ConcurrentHashMap<String, PriorityBlockingQueue<InterfaceC979120bTf<?>>> LIZ;
    public final C979130bTg LIZIZ;
    public final PriorityBlockingQueue<InterfaceC979120bTf<?>> LIZJ;
    public final List<InterfaceC979120bTf<?>> LIZLLL;
    public final List<InterfaceC979120bTf<?>> LJ;

    public final void LIZIZ(InterfaceC979120bTf<?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        task.LIZ(TaskState.Cancelled);
        ((ArrayList) this.LJ).add(task);
    }

    public C979110bTe(C979040bTX context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = new ConcurrentHashMap<>(5);
        this.LIZIZ = new C979130bTg(this);
        this.LIZJ = new PriorityBlockingQueue<>(5, new Comparator() { // from class: X.0bTh
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                if (((InterfaceC979120bTf) obj).priority() >= ((InterfaceC979120bTf) obj2).priority()) {
                    return 1;
                }
                return -1;
            }
        });
        this.LIZLLL = new ArrayList();
        this.LJ = new ArrayList();
    }

    public final void LIZJ(InterfaceC979120bTf<?> task) {
        PriorityBlockingQueue<InterfaceC979120bTf<?>> priorityBlockingQueue;
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZ.containsKey(task.triggerType().getTrigger()) && (priorityBlockingQueue = this.LIZ.get(task.triggerType().getTrigger())) != null) {
            priorityBlockingQueue.remove(task);
        }
        ((ArrayList) this.LIZLLL).remove(task);
    }

    public final void LIZ(InterfaceC979120bTf<?> task) {
        Intrinsics.checkNotNullParameter(task, "task");
        if (this.LIZ.containsKey(task.triggerType().getTrigger())) {
            PriorityBlockingQueue<InterfaceC979120bTf<?>> priorityBlockingQueue = this.LIZ.get(task.triggerType().getTrigger());
            if (priorityBlockingQueue != null) {
                Iterator<InterfaceC979120bTf<?>> it = priorityBlockingQueue.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    InterfaceC979120bTf<?> next = it.next();
                    if (Intrinsics.areEqual(next.getUniqueKey(), task.getUniqueKey())) {
                        if (next != null) {
                            priorityBlockingQueue.remove(next);
                        }
                    }
                }
                task.LIZ(TaskState.Pending);
                priorityBlockingQueue.add(task);
            }
        } else {
            ConcurrentHashMap<String, PriorityBlockingQueue<InterfaceC979120bTf<?>>> concurrentHashMap = this.LIZ;
            String trigger = task.triggerType().getTrigger();
            PriorityBlockingQueue<InterfaceC979120bTf<?>> priorityBlockingQueue2 = new PriorityBlockingQueue<>(5, new AComparatorS804S0100000_23(AFLambdaS436S0000000_23.get$arr$(0), 0));
            task.LIZ(TaskState.Pending);
            priorityBlockingQueue2.add(task);
            concurrentHashMap.put(trigger, priorityBlockingQueue2);
        }
        if (task.LIZJ() != null) {
            ((ArrayList) this.LIZLLL).add(task);
        }
    }
}
