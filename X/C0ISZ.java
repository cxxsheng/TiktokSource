package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ISZ, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0ISZ {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0ISZ) {
            return CheckNpe.checkEqual(((C0ISZ) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MultiLinkGameStartEvent:%s", LIZ());
    }

    public C0ISZ() {
        this(0L);
    }

    public C0ISZ(long j) {
        this.LIZ = j;
    }
}
