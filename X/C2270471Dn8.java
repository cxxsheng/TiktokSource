package X;

import com.bytedance.android.livesdk.room.Task.base.LiveTask;
import com.bytedance.android.livesdk.room.Task.execute.ExecutorHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270471Dn8 {
    public final ExecutorService LIZ;
    public final Map<String, LiveTask> LIZIZ;
    public final Map<String, ArrayList<LiveTask>> LIZJ;
    public final CountDownLatch LIZLLL;
    public final List<LiveTask> LJ;
    public final List<LiveTask> LJFF;
    public final int LJI;
    public final AtomicInteger LJII;
    public final CopyOnWriteArrayList<InterfaceC2270541DnF> LJIIIIZZ;
    public final C2270511DnC LJIIIZ;
    public final CopyOnWriteArrayList<InterfaceC2270551DnG> LJIIJ;

    public C2270471Dn8(C2270481Dn9 c2270481Dn9) {
        Object value = ExecutorHelper.LIZ.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        this.LIZ = (ExecutorService) value;
        this.LIZIZ = c2270481Dn9.LIZJ;
        this.LIZJ = c2270481Dn9.LIZLLL;
        CountDownLatch countDownLatch = c2270481Dn9.LJI;
        if (countDownLatch == null) {
            Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
            countDownLatch = null;
        }
        this.LIZLLL = countDownLatch;
        this.LJ = c2270481Dn9.LJ;
        this.LJFF = c2270481Dn9.LJFF;
        this.LJI = ((ArrayList) c2270481Dn9.LIZIZ).size();
        this.LJII = new AtomicInteger(0);
        this.LJIIIIZZ = new CopyOnWriteArrayList<>();
        this.LJIIIZ = new C2270511DnC(c2270481Dn9.LIZ);
        this.LJIIJ = c2270481Dn9.LJIIIIZZ;
    }

    public final void LIZIZ(final LiveTask task) {
        C04QF c04qfLJI;
        long jLIZIZ;
        Intrinsics.checkNotNullParameter(task, "task");
        ArrayList arrayList = (ArrayList) ((HashMap) this.LIZJ).get(task.taskID());
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                LiveTask liveTask = (LiveTask) ((HashMap) this.LIZIZ).get(((LiveTask) it.next()).taskID());
                if (liveTask != null) {
                    synchronized (liveTask) {
                        if (liveTask.LIZ == null) {
                            liveTask.LIZ = new CountDownLatch(liveTask.LIZLLL().size());
                        }
                    }
                    CountDownLatch countDownLatch = liveTask.LIZ;
                    if (countDownLatch == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("countDownLatch");
                        countDownLatch = null;
                    }
                    countDownLatch.countDown();
                }
            }
        }
        this.LIZLLL.countDown();
        C1984207jB.LIZ(new Runnable() { // from class: X.1DnA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                CopyOnWriteArrayList<InterfaceC2270541DnF> copyOnWriteArrayList = this.a.LJIIIIZZ;
                LiveTask liveTask2 = task;
                Iterator<InterfaceC2270541DnF> it2 = copyOnWriteArrayList.iterator();
                while (it2.hasNext()) {
                    InterfaceC2270541DnF next = it2.next();
                    liveTask2.taskID();
                    next.LJFF();
                }
            }
        });
        this.LJII.incrementAndGet();
        if (this.LJII.get() == this.LJI) {
            C2270511DnC c2270511DnC = this.LJIIIZ;
            c2270511DnC.getClass();
            c2270511DnC.LIZLLL = System.currentTimeMillis() - c2270511DnC.LIZJ;
            C937430aOQ c937430aOQ = C937220aO5.LIZ;
            if (c937430aOQ != null && c937430aOQ.LIZ()) {
                Map<String, Long> map = c2270511DnC.LIZIZ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry : ((ConcurrentHashMap) map).entrySet()) {
                    entry.getKey();
                    long jLongValue = ((Number) entry.getValue()).longValue();
                    C937430aOQ c937430aOQ2 = C937220aO5.LIZ;
                    if (c937430aOQ2 != null) {
                        jLIZIZ = c937430aOQ2.LIZIZ();
                    } else {
                        jLIZIZ = 20;
                    }
                    if (jLongValue > jLIZIZ) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(linkedHashMap.size()));
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    linkedHashMap2.put(entry2.getKey(), String.valueOf(((Number) entry2.getValue()).longValue()));
                }
                C937430aOQ c937430aOQ3 = C937220aO5.LIZ;
                C937430aOQ c937430aOQ4 = C937220aO5.LIZ;
                if (c937430aOQ4 != null && c937430aOQ4.LIZ() && (c04qfLJI = C936980aNh.LJI()) != null) {
                    c04qfLJI.sendLog("livesdk_task_execute_log", linkedHashMap2, new Object[0]);
                }
            }
            C2270521DnD c2270521DnD = C2270521DnD.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Group: ");
            sb.append(c2270511DnC.LIZ);
            sb.append(":::::   group execute finish, cost :  ");
            sb.append(c2270511DnC.LIZLLL);
            String strRelease = StringBuilderCache.release(sb);
            c2270521DnD.getClass();
            C2270521DnD.LIZ(strRelease);
            C1984207jB.LIZ(new Runnable() { // from class: X.1DnB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Iterator<InterfaceC2270551DnG> it2 = this.a.LJIIJ.iterator();
                    while (it2.hasNext()) {
                        InterfaceC2270551DnG next = it2.next();
                        if (next != null) {
                            next.LIZIZ();
                            next.LIZ();
                        }
                    }
                    Iterator<InterfaceC2270541DnF> it3 = this.a.LJIIIIZZ.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZIZ();
                    }
                }
            });
        }
    }

    public final void LIZ(long j, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        C2270511DnC c2270511DnC = this.LJIIIZ;
        c2270511DnC.getClass();
        ((ConcurrentHashMap) c2270511DnC.LIZIZ).put(taskName, Long.valueOf(j));
        C2270521DnD c2270521DnD = C2270521DnD.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Group: ");
        sb.append(c2270511DnC.LIZ);
        sb.append(":::::   TaskID:  ");
        sb.append(taskName);
        sb.append("  cost :  ");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        c2270521DnD.getClass();
        C2270521DnD.LIZ(strRelease);
    }
}
