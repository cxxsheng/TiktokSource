package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kHR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1317500kHR {
    public final long LIZ;
    public final long LIZIZ;
    public final List<C1316590kFy> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1317500kHR) {
            return CheckNpe.checkEqual(((C1317500kHR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("UsagePeriod:%s,%s,%s", LIZ());
    }

    public C1317500kHR(long j, long j2, List<C1316590kFy> sessions) {
        Intrinsics.checkNotNullParameter(sessions, "sessions");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = sessions;
    }
}
