package X;

import com.ss.android.ugc.aweme.services.NitaOptAB;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0j1i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1269310j1i {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final int LIZJ;
    public final boolean LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;

    public C1269310j1i() {
        this(NitaOptAB.OPEN_ALL);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Boolean.valueOf(this.LJFF), Boolean.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1269310j1i) {
            return CheckNpe.checkEqual(((C1269310j1i) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("LeakCanary$Config:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C1269310j1i(int i) {
        boolean z;
        int i2;
        boolean z2;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 4) != 0) {
            i2 = 5;
        } else {
            i2 = 0;
        }
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        this(i2, z, false, z2, false, (i & 16) != 0 ? 7 : 0, false);
    }

    public static C1269310j1i LIZ(C1269310j1i c1269310j1i, boolean z, int i, int i2) {
        boolean z2;
        boolean z3;
        int i3;
        boolean z4;
        int i4 = i;
        boolean z5 = z;
        boolean z6 = false;
        if ((i2 & 1) != 0) {
            z2 = c1269310j1i.LIZ;
        } else {
            z2 = false;
        }
        if ((i2 & 2) != 0) {
            z5 = c1269310j1i.LIZIZ;
        }
        if ((i2 & 4) != 0) {
            i4 = c1269310j1i.LIZJ;
        }
        if ((i2 & 8) != 0) {
            z3 = c1269310j1i.LIZLLL;
        } else {
            z3 = false;
        }
        if ((i2 & 16) != 0) {
            i3 = c1269310j1i.LJ;
        } else {
            i3 = 0;
        }
        if ((i2 & 32) != 0) {
            z4 = c1269310j1i.LJFF;
        } else {
            z4 = false;
        }
        if ((i2 & 64) != 0) {
            z6 = c1269310j1i.LJI;
        }
        c1269310j1i.getClass();
        return new C1269310j1i(i4, z2, z5, z3, z4, i3, z6);
    }

    public C1269310j1i(int i, boolean z, boolean z2, boolean z3, boolean z4, int i2, boolean z5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = i;
        this.LIZLLL = z3;
        this.LJ = i2;
        this.LJFF = z4;
        this.LJI = z5;
    }
}
