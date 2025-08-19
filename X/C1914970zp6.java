package X;

import com.ss.android.ugc.aweme.newdetail.task.TaskStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zp6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1914970zp6 {
    public final String LIZ;
    public final String LIZIZ;
    public TaskStatus LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1914970zp6) {
            return CheckNpe.checkEqual(((C1914970zp6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PoiRenderTask:%s,%s,%s", LIZ());
    }

    public C1914970zp6(String name, String level) {
        TaskStatus status = TaskStatus.NOT_KNOWN;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(level, "level");
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = name;
        this.LIZIZ = level;
        this.LIZJ = status;
    }
}
