package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13HE, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13HE {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public final int LJI;
    public final int LJII;
    public final String LJIIIIZZ;
    public final int LJIIIZ;
    public final int LJIIJ;
    public final long LJIIJJI;
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C13HE)) {
            return false;
        }
        C13HE c13he = (C13HE) obj;
        return Intrinsics.areEqual(this.LIZ, c13he.LIZ) && Intrinsics.areEqual(this.LIZIZ, c13he.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c13he.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c13he.LIZLLL) && this.LJ == c13he.LJ && this.LJFF == c13he.LJFF && this.LJI == c13he.LJI && this.LJII == c13he.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c13he.LJIIIIZZ) && this.LJIIIZ == c13he.LJIIIZ && this.LJIIJ == c13he.LJIIJ && this.LJIIJJI == c13he.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c13he.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        long j = this.LJIIJJI;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        String str6 = this.LJIIL;
        return i + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        return "AdGapInfoMobParams(awemeId=" + this.LIZ + ", adId=" + this.LIZIZ + ", creativeId=" + this.LIZJ + ", logExtra=" + this.LIZLLL + ", isHardAd=" + this.LJ + ", awemeType=" + this.LJFF + ", originalItemGap=" + this.LJI + ", pullType=" + this.LJII + ", requestId=" + this.LJIIIIZZ + ", strategyType=" + this.LJIIIZ + ", showIndex=" + this.LJIIJ + ", showTimeStamp=" + this.LJIIJJI + ", itemPitayaParam=" + this.LJIIL + ')';
    }

    public C13HE(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, String str5, int i5, int i6, long j, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = i5;
        this.LJIIJ = i6;
        this.LJIIJJI = j;
        this.LJIIL = str6;
    }
}
