package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0vEp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738720vEp {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1738720vEp) {
            return CheckNpe.checkEqual(((C1738720vEp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("RedPointReporterStatusInfo:%s,%s,%s,%s", LIZ());
    }

    public C1738720vEp() {
        this(false, false, false, 0);
    }

    public C1738720vEp(boolean z, boolean z2, boolean z3, int i) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
    }
}
