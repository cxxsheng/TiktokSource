package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vlD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758800vlD {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758800vlD) {
            return CheckNpe.checkEqual(((C1758800vlD) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LotteryParticipateSuccessInfo:%s,%s,%s,%s", LIZ());
    }

    public C1758800vlD(long j, long j2, long j3, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
        this.LIZLLL = j3;
    }
}
