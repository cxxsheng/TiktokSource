package X;

import com.bytedance.android.live.core.tetris.task.TaskState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GQ5, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GQ5 implements C1GQ0 {
    public CallbackRunnable _d_p;
    public final String a;
    public final TaskState<C1GQ5> b;
    public final HashMap<String, C1GQ6> c;
    public final C1GQ7 d;

    @Override // X.C1GQ0
    public final String getId() {
        return this.a;
    }

    @Override // X.C1GQ0
    public final boolean isComplete() {
        return this.b.LIZ();
    }

    public final void LIZ() {
        HashMap<String, C1GQ6> map = this.c;
        if (!map.isEmpty()) {
            Iterator<Map.Entry<String, C1GQ6>> it = map.entrySet().iterator();
            while (it.hasNext()) {
                if (!it.next().getValue().isComplete()) {
                    return;
                }
            }
        }
        this.b.LIZLLL.transition(C1GQB.LIZ, null);
    }

    @Override // java.lang.Runnable
    public final void run() {
        for (Map.Entry<String, C1GQ6> entry : this.c.entrySet()) {
            entry.getValue().LIZ(this.d);
            entry.getValue().b.LIZLLL.transition(C1GQA.LIZ, null);
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GQ7] */
    public C1GQ5(String id, C1GQ2 taskStateListener) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        this.a = id;
        TaskState<C1GQ5> taskState = new TaskState<>();
        this.b = taskState;
        taskState.LIZ = this;
        C1GQW c1gqw = new C1GQW(taskStateListener);
        taskState.LIZIZ = c1gqw;
        c1gqw.LIZJ(this);
        this.c = new HashMap<>();
        this.d = new InterfaceC2336181GQb<C1GQ6>() { // from class: X.1GQ7
            @Override // X.InterfaceC2336181GQb
            public final void LIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZJ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZIZ(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                this.LIZ.LIZ();
            }

            @Override // X.InterfaceC2336181GQb
            public final void LIZLLL(C1GQ0 task) {
                Intrinsics.checkNotNullParameter(task, "task");
                this.LIZ.LIZ();
            }
        };
    }
}
