package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0r2V, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1577320r2V {
    public final long LIZ;
    public final long LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1577320r2V) {
            return CheckNpe.checkEqual(((C1577320r2V) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DisplayTimeRecorder$TimeRecord:%s,%s", LIZ());
    }

    public C1577320r2V(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
