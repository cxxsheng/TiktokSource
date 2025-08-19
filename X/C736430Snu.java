package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Snu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C736430Snu {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ), Integer.valueOf(this.LJFF), Integer.valueOf(this.LJI)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C736430Snu) {
            return CheckNpe.checkEqual(((C736430Snu) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContainerCoordinate:%s,%s,%s,%s,%s,%s,%s", LIZIZ());
    }

    public C736430Snu(int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
        this.LJFF = i6;
        this.LJI = i7;
    }

    public static C736430Snu LIZ(C736430Snu c736430Snu, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
        int i9 = i7;
        int i10 = i6;
        int i11 = i5;
        int i12 = i4;
        int i13 = i3;
        int i14 = i2;
        int i15 = i;
        if ((i8 & 1) != 0) {
            i15 = c736430Snu.LIZ;
        }
        if ((i8 & 2) != 0) {
            i14 = c736430Snu.LIZIZ;
        }
        if ((i8 & 4) != 0) {
            i13 = c736430Snu.LIZJ;
        }
        if ((i8 & 8) != 0) {
            i12 = c736430Snu.LIZLLL;
        }
        if ((i8 & 16) != 0) {
            i11 = c736430Snu.LJ;
        }
        if ((i8 & 32) != 0) {
            i10 = c736430Snu.LJFF;
        }
        if ((i8 & 64) != 0) {
            i9 = c736430Snu.LJI;
        }
        c736430Snu.getClass();
        return new C736430Snu(i15, i14, i13, i12, i11, i10, i9);
    }
}
