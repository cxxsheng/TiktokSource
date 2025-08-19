package X;

import com.ss.ugc.live.sdk.msg.utils.task.TaskState;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DKR, reason: invalid class name */
/* loaded from: classes44.dex */
public abstract class C1DKR<INPUT, OUTPUT> implements AnonymousClass1813<INPUT, OUTPUT> {
    public final TaskState<INPUT, OUTPUT, C1DKR<INPUT, OUTPUT>> LIZ;
    public final AbstractC2257781DIn LIZIZ;

    public C1DKR(AbstractC2257781DIn id) {
        Intrinsics.checkNotNullParameter(id, "id");
        this.LIZIZ = id;
        this.LIZ = new TaskState<>();
    }

    public final void LIZIZ(AbstractC1607270roo<? extends OUTPUT, ? extends Throwable> result) {
        Intrinsics.checkNotNullParameter(result, "result");
        TaskState<INPUT, OUTPUT, C1DKR<INPUT, OUTPUT>> taskState = this.LIZ;
        taskState.getClass();
        taskState.LIZLLL.LIZLLL(new C1DKS(result));
    }
}
