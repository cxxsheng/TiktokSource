package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LYb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C548940LYb {
    public final List<String> LIZ;
    public final Map<String, C548990LYg> LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C548940LYb) {
            return CheckNpe.checkEqual(((C548940LYb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TriggerRunningMsg:%s,%s,%s", LIZ());
    }

    public C548940LYb(int i, List showedTasks, Map taskRunningMsg) {
        Intrinsics.checkNotNullParameter(showedTasks, "showedTasks");
        Intrinsics.checkNotNullParameter(taskRunningMsg, "taskRunningMsg");
        this.LIZ = showedTasks;
        this.LIZIZ = taskRunningMsg;
        this.LIZJ = i;
    }
}
