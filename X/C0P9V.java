package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P9V, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P9V {
    public final long LIZ;
    public final Function0<Unit> LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0P9V) {
            return CheckNpe.checkEqual(((C0P9V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskExecutor$TaskWrapper:%s,%s,%s", LIZ());
    }

    public C0P9V(long j, String taskInfo, Function0 task) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(taskInfo, "taskInfo");
        this.LIZ = j;
        this.LIZIZ = task;
        this.LIZJ = taskInfo;
    }
}
