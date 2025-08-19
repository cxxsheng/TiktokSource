package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0ITt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C471380ITt {
    public final int LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final boolean LJ;
    public final boolean LJFF;
    public final Long LJI;
    public final boolean LJII;
    public final boolean LIZLLL = false;
    public final String LJIIIIZZ = null;
    public final String LJIIIZ = null;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Boolean.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ), Boolean.valueOf(this.LJFF), this.LJI, Boolean.valueOf(this.LJII), this.LJIIIIZZ, this.LJIIIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C471380ITt) {
            return CheckNpe.checkEqual(((C471380ITt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TMReportCache$ApiCallEvent:%s,%s,%s,%s,%s,%s,%s,%s,%s,%s", LIZ());
    }

    public C471380ITt(int i, boolean z, boolean z2, boolean z3, boolean z4, Long l, boolean z5) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = l;
        this.LJII = z5;
    }
}
