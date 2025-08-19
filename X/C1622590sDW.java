package X;

import com.bytedance.android.livesdk.arch.task.TaskFailureException;
import com.bytedance.android.livesdk.arch.task.TaskId;
import com.bytedance.android.livesdk.arch.task.TaskResult;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sDW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1622590sDW extends TaskResult {
    public final TaskFailureException LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1622590sDW(TaskId taskId, TaskFailureException error) {
        super(taskId);
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZLLL = error;
    }
}
