package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1ICR, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1ICR {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public C1ICR() {
        this(0);
    }

    public final Object[] LIZIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), Integer.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1ICR) {
            return CheckNpe.checkEqual(((C1ICR) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniCompilerDataCollectUtils$Data:%s,%s,%s,%s,%s", LIZIZ());
    }

    public /* synthetic */ C1ICR(int i) {
        this(0, 0, 0, 0, 0);
    }

    public C1ICR(int i, int i2, int i3, int i4, int i5) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = i5;
    }

    public static C1ICR LIZ(C1ICR c1icr, int i, int i2, int i3, int i4, int i5, int i6) {
        int i7 = i5;
        int i8 = i4;
        int i9 = i3;
        int i10 = i2;
        int i11 = i;
        if ((i6 & 1) != 0) {
            i11 = c1icr.LIZ;
        }
        if ((i6 & 2) != 0) {
            i10 = c1icr.LIZIZ;
        }
        if ((i6 & 4) != 0) {
            i9 = c1icr.LIZJ;
        }
        if ((i6 & 8) != 0) {
            i8 = c1icr.LIZLLL;
        }
        if ((i6 & 16) != 0) {
            i7 = c1icr.LJ;
        }
        c1icr.getClass();
        return new C1ICR(i11, i10, i9, i8, i7);
    }
}
