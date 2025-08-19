package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JiK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C503650JiK {
    public final String LIZ;
    public final long LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C503650JiK) {
            return CheckNpe.checkEqual(((C503650JiK) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskInfo:%s,%s,%s", LIZ());
    }

    public C503650JiK(String taskName, long j, Function0<Unit> block) {
        Intrinsics.checkNotNullParameter(taskName, "taskName");
        Intrinsics.checkNotNullParameter(block, "block");
        this.LIZ = taskName;
        this.LIZIZ = j;
        this.LIZJ = block;
    }
}
