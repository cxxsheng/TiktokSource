package X;

import com.ss.ugc.effectplatform.task.BaseTask;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fdj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2315601Fdj extends BaseTask {
    public final Function0<Unit> LJIIIZ;

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LJFF() {
    }

    @Override // com.ss.ugc.effectplatform.task.BaseTask
    public final void LIZLLL() {
        this.LJIIIZ.invoke();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2315601Fdj(Function0 task) {
        String taskId = C2316971Ffw.LIZ();
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(task, "task");
        super(taskId, null);
        this.LJIIIZ = task;
    }
}
