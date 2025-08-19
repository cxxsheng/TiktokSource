package X;

import com.ss.android.ugc.aweme.watch_video_task.model.TaskState;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fpU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146410fpU {
    public final long LIZ;
    public final TaskState LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1146410fpU) {
            return CheckNpe.checkEqual(((C1146410fpU) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskInfo:%s,%s", LIZ());
    }

    public C1146410fpU() {
        this(0L, TaskState.UNKNOW);
    }

    public C1146410fpU(long j, TaskState curState) {
        Intrinsics.checkNotNullParameter(curState, "curState");
        this.LIZ = j;
        this.LIZIZ = curState;
    }
}
