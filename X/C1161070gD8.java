package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gD8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1161070gD8 {
    public final int LIZ;
    public final String LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1161070gD8) {
            return CheckNpe.checkEqual(((C1161070gD8) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskStatus:%s,%s", LIZ());
    }

    public C1161070gD8(int i, String taskName) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        this.LIZ = i;
        this.LIZIZ = taskName;
    }
}
