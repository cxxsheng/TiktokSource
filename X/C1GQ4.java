package X;

import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GQ4, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GQ4 {
    public final String LIZ;
    public final Function0<Unit> LIZIZ;
    public final RunnableC2336161GPz LIZJ;
    public final C1GQ5 LIZLLL;
    public final HashMap<C1GQ0, C1GQ1> LJ;
    public final HashSet<C1GQ0> LJFF;

    public abstract long LIZ();

    public final void LIZIZ() {
        C1GQ5 c1gq5 = this.LIZLLL;
        c1gq5.b.LIZLLL.transition(C1GQA.LIZ, null);
        if (c1gq5.c.isEmpty()) {
            c1gq5.b.LIZLLL.transition(C1GQB.LIZ, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GPz] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.1GQ2] */
    public C1GQ4(String taskGroupId, Function0<Unit> widgetsLoadDone) {
        Intrinsics.checkNotNullParameter(taskGroupId, "taskGroupId");
        Intrinsics.checkNotNullParameter(widgetsLoadDone, "widgetsLoadDone");
        this.LIZ = taskGroupId;
        this.LIZIZ = widgetsLoadDone;
        this.LIZJ = new Runnable() { // from class: X.1GPz
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.lang.Runnable
            public final void run() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scheduler: ");
                sb.append(this.a.LIZ);
                sb.append(" timeout");
                C284470Ayg.LJI(StringBuilderCache.release(sb));
                HashMap<C1GQ0, C1GQ1> map = this.a.LJ;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry<C1GQ0, C1GQ1> entry : map.entrySet()) {
                    if (entry.getKey().isComplete()) {
                        linkedHashMap.put(entry.getKey(), entry.getValue());
                    }
                }
                C1GQ4 c1gq4 = this.a;
                for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                    c1gq4.LJFF.add(entry2.getKey());
                    ((C1GQ1) entry2.getValue()).onDone();
                }
            }
        };
        this.LIZLLL = new C1GQ5(taskGroupId, new InterfaceC2336181GQb<C1GQ5>() { // from class: X.1GQ2
            @Override // X.InterfaceC2336181GQb
            public final void LIZJ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                MainThreadPostUtils.LIZLLL(this.LIZ.LIZJ);
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                C1GQ4 c1gq4 = this.LIZ;
                System.currentTimeMillis();
                c1gq4.getClass();
                C1GQ4 c1gq42 = this.LIZ;
                MainThreadPostUtils.LIZJ(c1gq42.LIZJ, Math.max(0L, c1gq42.LIZ()));
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZLLL(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                MainThreadPostUtils.LIZLLL(this.LIZ.LIZJ);
                C1GQ4 c1gq4 = this.LIZ;
                for (Map.Entry<C1GQ0, C1GQ1> entry : c1gq4.LJ.entrySet()) {
                    if (!c1gq4.LJFF.contains(entry.getKey())) {
                        c1gq4.LJFF.add(entry.getKey());
                        entry.getValue().onDone();
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("scheduler: ");
                sb.append(this.LIZ.LIZ);
                sb.append(" finished");
                C284470Ayg.LJI(StringBuilderCache.release(sb));
                this.LIZ.LIZIZ.invoke();
            }
        });
        this.LJ = new HashMap<>();
        this.LJFF = new HashSet<>();
    }
}
