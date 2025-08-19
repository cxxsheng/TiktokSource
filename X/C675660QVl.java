package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0QVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C675660QVl {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C675660QVl) {
            return CheckNpe.checkEqual(((C675660QVl) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NavigationBarState:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C675660QVl(boolean z, boolean z2, int i, int i2, int i3) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = i3;
    }

    public static C675660QVl LIZ(C675660QVl c675660QVl, boolean z, boolean z2, int i, int i2) {
        int i3;
        int i4;
        int i5 = i;
        boolean z3 = z2;
        boolean z4 = z;
        if ((i2 & 1) != 0) {
            z4 = c675660QVl.LIZ;
        }
        if ((i2 & 2) != 0) {
            z3 = c675660QVl.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i3 = c675660QVl.LIZJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 8) != 0) {
            i5 = c675660QVl.LIZLLL;
        }
        if ((i2 & 16) != 0) {
            i4 = c675660QVl.LJ;
        } else {
            i4 = 0;
        }
        c675660QVl.getClass();
        return new C675660QVl(z4, z3, i3, i5, i4);
    }
}
