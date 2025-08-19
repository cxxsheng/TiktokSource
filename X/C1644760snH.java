package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0snH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1644760snH {
    public final long LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;
    public final long LJ;

    public final Object[] LIZIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Long.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL), Long.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1644760snH) {
            return CheckNpe.checkEqual(((C1644760snH) obj).LIZIZ(), LIZIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GiftEventTime:%s,%s,%s,%s,%s", LIZIZ());
    }

    public C1644760snH(long j, long j2, long j3, long j4, long j5) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = j3;
        this.LIZLLL = j4;
        this.LJ = j5;
    }

    public static C1644760snH LIZ(C1644760snH c1644760snH, long j, long j2, long j3, long j4, int i) {
        long j5;
        long j6 = j4;
        long j7 = j3;
        long j8 = j2;
        long j9 = j;
        if ((i & 1) != 0) {
            j5 = c1644760snH.LIZ;
        } else {
            j5 = 0;
        }
        if ((i & 2) != 0) {
            j9 = c1644760snH.LIZIZ;
        }
        if ((i & 4) != 0) {
            j8 = c1644760snH.LIZJ;
        }
        if ((i & 8) != 0) {
            j7 = c1644760snH.LIZLLL;
        }
        if ((i & 16) != 0) {
            j6 = c1644760snH.LJ;
        }
        return new C1644760snH(j5, j9, j8, j7, j6);
    }
}
