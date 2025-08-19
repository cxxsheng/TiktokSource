package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0mY2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404670mY2 {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    public C1404670mY2() {
        this(false, false, false, 31);
    }

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1404670mY2) {
            return CheckNpe.checkEqual(((C1404670mY2) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ExclusiveMomentScope:%s,%s,%s,%s,%s", LIZ());
    }

    public C1404670mY2(boolean z, boolean z2, boolean z3, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 16) != 0 ? true : z3;
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = false;
        this.LIZLLL = false;
        this.LJ = z3;
    }
}
