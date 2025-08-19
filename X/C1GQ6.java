package X;

import com.bytedance.android.live.core.tetris.task.TaskState;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GQ6, reason: invalid class name */
/* loaded from: classes48.dex */
public abstract class C1GQ6 implements C1GQ0 {
    public CallbackRunnable _d_p;
    public final String a;
    public final TaskState<C1GQ6> b;

    @Override // X.C1GQ0
    public final String getId() {
        return this.a;
    }

    @Override // X.C1GQ0
    public final boolean isComplete() {
        return this.b.LIZ();
    }

    public C1GQ6(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.a = id;
        this.b = new TaskState<>();
    }

    public final void LIZ(InterfaceC2336181GQb<C1GQ6> taskStateListener) {
        Intrinsics.checkNotNullParameter(taskStateListener, "taskStateListener");
        TaskState<C1GQ6> taskState = this.b;
        taskState.getClass();
        taskState.LIZ = this;
        C1GQW c1gqw = new C1GQW(taskStateListener);
        taskState.LIZIZ = c1gqw;
        c1gqw.LIZJ(this);
    }

    public final void LIZIZ(boolean z) {
        TaskState<C1GQ6> taskState = this.b;
        if (z) {
            taskState.LIZLLL.transition(C1GQB.LIZ, null);
        } else {
            taskState.LIZLLL.transition(C1GQ8.LIZ, null);
        }
    }
}
