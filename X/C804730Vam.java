package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Vam, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804730Vam {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C804730Vam) {
            return CheckNpe.checkEqual(((C804730Vam) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CalibrationRecord:%s,%s,%s,%s", LIZ());
    }

    public C804730Vam() {
        this(0L, 0L, 0L, -1);
    }

    public C804730Vam(long j, long j2, long j3, int i) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = i;
    }
}
