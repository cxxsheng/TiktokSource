package X;

import com.bytedance.android.live.profit.fansclub.GuardStatus;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.17X0, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17X0 {
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public C17X0() {
        this(0, 0L, 15);
    }

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C17X0) {
            return CheckNpe.checkEqual(((C17X0) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GuardInfo:%s,%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        int i = this.LIZ;
        if (i == GuardStatus.NotParticipateGuard.getValue()) {
            return "nonactivated";
        }
        if (i == GuardStatus.ActiveGuard.getValue()) {
            return "activated";
        }
        if (i != GuardStatus.InactiveGuard.getValue()) {
            return "nonactivated";
        }
        return "expired";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C17X0(int i, long j, int i2) {
        long j2;
        long j3;
        long j4 = j;
        int value = (i2 & 1) != 0 ? GuardStatus.NoGuard.getValue() : i;
        if ((i2 & 2) != 0) {
            j2 = -1;
        } else {
            j2 = 0;
        }
        if ((i2 & 4) != 0) {
            j3 = -1;
        } else {
            j3 = 0;
        }
        this(value, j2, j3, (i2 & 8) != 0 ? -1L : j4);
    }

    public C17X0(int i, long j, long j2, long j3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = j3;
    }
}
