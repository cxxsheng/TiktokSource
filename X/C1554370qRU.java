package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qRU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1554370qRU {
    public Long LIZ;
    public String LIZIZ;
    public String LIZJ;
    public String LIZLLL;
    public String LJ;
    public final String LJFF;
    public int LJI;
    public int LJII;
    public String LJIIIIZZ;
    public int LJIIIZ;
    public int LJIIJ;
    public String LJIIJJI;

    public C1554370qRU() {
        this(null, null, null, null, null, null, 4095);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1554370qRU)) {
            return false;
        }
        C1554370qRU c1554370qRU = (C1554370qRU) obj;
        return Intrinsics.areEqual(this.LIZ, c1554370qRU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1554370qRU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1554370qRU.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1554370qRU.LIZLLL) && Intrinsics.areEqual(this.LJ, c1554370qRU.LJ) && Intrinsics.areEqual(this.LJFF, c1554370qRU.LJFF) && this.LJI == c1554370qRU.LJI && this.LJII == c1554370qRU.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1554370qRU.LJIIIIZZ) && this.LJIIIZ == c1554370qRU.LJIIIZ && this.LJIIJ == c1554370qRU.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1554370qRU.LJIIJJI);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (((((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJI) * 31) + this.LJII) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode7 = (((((iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        String str7 = this.LJIIJJI;
        return iHashCode7 + (str7 != null ? str7.hashCode() : 0);
    }

    public final String toString() {
        return "AdWebUrlData(creativeId=" + this.LIZ + ", logExtra=" + this.LIZIZ + ", downloadUrl=" + this.LIZJ + ", packageName=" + this.LIZLLL + ", appName=" + this.LJ + ", appIcon=" + this.LJFF + ", downloadMode=" + this.LJI + ", linkMode=" + this.LJII + ", adType=" + this.LJIIIIZZ + ", adSystemOrigin=" + this.LJIIIZ + ", appAdFrom=" + this.LJIIJ + ", openUrl=" + this.LJIIJJI + ')';
    }

    public C1554370qRU(Long l, String str, String str2, String str3, String str4, String str5, int i) {
        l = (i & 1) != 0 ? 0L : l;
        str = (i & 2) != 0 ? null : str;
        str2 = (i & 4) != 0 ? null : str2;
        str3 = (i & 8) != 0 ? null : str3;
        str4 = (i & 16) != 0 ? null : str4;
        str5 = (i & 32) != 0 ? null : str5;
        this.LIZ = l;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = 0;
        this.LJII = 0;
        this.LJIIIIZZ = null;
        this.LJIIIZ = 0;
        this.LJIIJ = 0;
        this.LJIIJJI = null;
    }
}
