package X;

import com.ss.android.ugc.aweme.task.core.api.ITask;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ehV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1103020ehV {
    public final ITask LIZ;
    public final AbstractC1103060ehZ LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1103020ehV) {
            return CheckNpe.checkEqual(((C1103020ehV) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskRulePair:%s,%s", LIZ());
    }

    public C1103020ehV(ITask task, AbstractC1103060ehZ rule) {
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(rule, "rule");
        this.LIZ = task;
        this.LIZIZ = rule;
    }
}
