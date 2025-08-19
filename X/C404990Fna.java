package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Fna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C404990Fna {
    public final double LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Double.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C404990Fna) {
            return CheckNpe.checkEqual(((C404990Fna) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewVisibilityInfo:%s,%s,%s,%s,%s", LIZ());
    }

    public C404990Fna(double d, boolean z, boolean z2, boolean z3, boolean z4) {
        this.LIZ = d;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = z3;
        this.LJ = z4;
    }
}
