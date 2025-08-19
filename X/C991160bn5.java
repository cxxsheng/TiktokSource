package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0bn5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C991160bn5 {
    public final long LIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C991160bn5) {
            return CheckNpe.checkEqual(((C991160bn5) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TTIMonitor$ComponentTimingInfo:%s", LIZ());
    }

    public C991160bn5(long j) {
        this.LIZ = j;
    }
}
