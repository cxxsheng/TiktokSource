package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0byF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C998080byF {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C998080byF) {
            return CheckNpe.checkEqual(((C998080byF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TTIMonitor$RequestTimingInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C998080byF(long j, long j2, long j3, long j4, String serverLatency) {
        Intrinsics.checkNotNullParameter(serverLatency, "serverLatency");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = serverLatency;
    }
}
