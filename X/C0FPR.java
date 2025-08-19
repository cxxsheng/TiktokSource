package X;

import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FPR, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FPR {
    public static final C0FPV LJIIJ = new Object() { // from class: X.0FPV
    };
    public static int LJIIJJI;
    public final String LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;
    public final C390040FAx LJFF;
    public final long LJI;
    public final int LJII;
    public final boolean LJIIIIZZ;
    public final int LJIIIZ;

    public final int hashCode() {
        int i;
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF.hashCode()) * 31;
        long j = this.LJI;
        int i2 = C0FBA.LJIIIIZZ;
        int iM2052hashCodeimpl = (((iHashCode + ULong.m2052hashCodeimpl(j)) * 31) + this.LJII) * 31;
        if (this.LJIIIIZZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iM2052hashCodeimpl + i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0FPR)) {
            return false;
        }
        C0FPR c0fpr = (C0FPR) obj;
        if (!Intrinsics.areEqual(this.LIZ, c0fpr.LIZ) || !C386750EzG.LIZIZ(this.LIZIZ, c0fpr.LIZIZ) || !C386750EzG.LIZIZ(this.LIZJ, c0fpr.LIZJ) || this.LIZLLL != c0fpr.LIZLLL || this.LJ != c0fpr.LJ || !Intrinsics.areEqual(this.LJFF, c0fpr.LJFF)) {
            return false;
        }
        long j = this.LJI;
        long j2 = c0fpr.LJI;
        int i = C0FBA.LJIIIIZZ;
        if (ULong.m2047equalsimpl0(j, j2) && this.LJII == c0fpr.LJII && this.LJIIIIZZ == c0fpr.LJIIIIZZ) {
            return true;
        }
        return false;
    }

    public C0FPR(String str, float f, float f2, float f3, float f4, C390040FAx c390040FAx, long j, int i, boolean z) {
        int i2;
        synchronized (LJIIJ) {
            i2 = LJIIJJI;
            LJIIJJI = i2 + 1;
        }
        this.LIZ = str;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
        this.LJFF = c390040FAx;
        this.LJI = j;
        this.LJII = i;
        this.LJIIIIZZ = z;
        this.LJIIIZ = i2;
    }
}
