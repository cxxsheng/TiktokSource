package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ldV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1369620ldV {
    public final String LIZ;
    public final String LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final long LJIIIIZZ;
    public final long LJIIIZ;
    public final long LJIIJ;

    public C1369620ldV() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1369620ldV)) {
            return false;
        }
        C1369620ldV c1369620ldV = (C1369620ldV) obj;
        return Intrinsics.areEqual(this.LIZ, c1369620ldV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1369620ldV.LIZIZ) && Float.compare(this.LIZJ, c1369620ldV.LIZJ) == 0 && Float.compare(this.LIZLLL, c1369620ldV.LIZLLL) == 0 && this.LJ == c1369620ldV.LJ && this.LJFF == c1369620ldV.LJFF && this.LJI == c1369620ldV.LJI && this.LJII == c1369620ldV.LJII && this.LJIIIIZZ == c1369620ldV.LJIIIIZZ && this.LJIIIZ == c1369620ldV.LJIIIZ && this.LJIIJ == c1369620ldV.LJIIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((((((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + Float.floatToIntBits(this.LIZLLL)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31;
        long j = this.LJIIIIZZ;
        int i = (iHashCode2 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIIZ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJIIJ;
        return i2 + ((int) (j3 ^ (j3 >>> 32)));
    }

    public final String toString() {
        return "CreativeStyleIndicatorConfig(primaryText=" + this.LIZ + ", secondaryText=" + this.LIZIZ + ", primaryTextSize=" + this.LIZJ + ", secondaryTextSize=" + this.LIZLLL + ", primaryTextColor=" + this.LJ + ", secondaryTextColor=" + this.LJFF + ", primaryShadowColor=" + this.LJI + ", secondaryShadowColor=" + this.LJII + ", showDuration=" + this.LJIIIIZZ + ", showAnimationDuration=" + this.LJIIIZ + ", dismissAnimationDuration=" + this.LJIIJ + ')';
    }

    public C1369620ldV(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 28.0f;
        this.LIZLLL = 14.0f;
        this.LJ = -1;
        this.LJFF = -1;
        this.LJI = 1291845632;
        this.LJII = 1291845632;
        this.LJIIIIZZ = 510L;
        this.LJIIIZ = 160L;
        this.LJIIJ = 230L;
    }
}
