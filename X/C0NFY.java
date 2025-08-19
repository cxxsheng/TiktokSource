package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NFY, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NFY {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final String LJIIIZ;
    public final Map<String, Object> LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public final String LJIILJJIL;
    public final Integer LJIILL;

    public C0NFY() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, 65535);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NFY)) {
            return false;
        }
        C0NFY c0nfy = (C0NFY) obj;
        return Intrinsics.areEqual(this.LIZ, c0nfy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0nfy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0nfy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0nfy.LIZLLL) && Intrinsics.areEqual(this.LJ, c0nfy.LJ) && Intrinsics.areEqual(this.LJFF, c0nfy.LJFF) && Intrinsics.areEqual(this.LJI, c0nfy.LJI) && Intrinsics.areEqual(this.LJII, c0nfy.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c0nfy.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c0nfy.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c0nfy.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c0nfy.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c0nfy.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c0nfy.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c0nfy.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c0nfy.LJIILL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        Map<String, Object> map = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (map == null ? 0 : map.hashCode())) * 31;
        String str11 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str13 == null ? 0 : str13.hashCode())) * 31;
        String str14 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str14 == null ? 0 : str14.hashCode())) * 31;
        Integer num = this.LJIILL;
        return iHashCode15 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        return "MallEnterEventData(enterFrom=" + this.LIZ + ", enterMethod=" + this.LIZIZ + ", previousPage=" + this.LIZJ + ", gid=" + this.LIZLLL + ", tabName=" + this.LJ + ", isLogin=" + this.LJFF + ", enterWithToast=" + this.LJI + ", isToastShowing=" + this.LJII + ", videoGuideMall=" + this.LJIIIIZZ + ", btmId=" + this.LJIIIZ + ", btmParamsMap=" + this.LJIIJ + ", xtabToastInfo=" + this.LJIIJJI + ", hasRedDot=" + this.LJIIL + ", dotType=" + this.LJIILIIL + ", dotComponentId=" + this.LJIILJJIL + ", hasForeignization=" + this.LJIILL + ')';
    }

    public C0NFY(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Map map, String str9, String str10, String str11, String str12, Integer num, int i) {
        String str13 = str3;
        String str14 = str2;
        String str15 = str5;
        String str16 = str4;
        String str17 = str7;
        String str18 = str6;
        Map map2 = map;
        String str19 = str8;
        String str20 = str10;
        String str21 = str9;
        String str22 = str12;
        String str23 = str11;
        Integer num2 = num;
        String str24 = (i & 1) != 0 ? null : str;
        str14 = (i & 2) != 0 ? null : str14;
        str13 = (i & 4) != 0 ? null : str13;
        str16 = (i & 8) != 0 ? null : str16;
        str15 = (i & 64) != 0 ? null : str15;
        str18 = (i & 128) != 0 ? null : str18;
        str17 = (i & 256) != 0 ? null : str17;
        str19 = (i & 512) != 0 ? null : str19;
        map2 = (i & 1024) != 0 ? null : map2;
        str21 = (i & 2048) != 0 ? null : str21;
        str20 = (i & 4096) != 0 ? null : str20;
        str23 = (i & 8192) != 0 ? null : str23;
        str22 = (i & 16384) != 0 ? null : str22;
        num2 = (i & 32768) != 0 ? null : num2;
        this.LIZ = str24;
        this.LIZIZ = str14;
        this.LIZJ = str13;
        this.LIZLLL = str16;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = str15;
        this.LJII = str18;
        this.LJIIIIZZ = str17;
        this.LJIIIZ = str19;
        this.LJIIJ = map2;
        this.LJIIJJI = str21;
        this.LJIIL = str20;
        this.LJIILIIL = str23;
        this.LJIILJJIL = str22;
        this.LJIILL = num2;
    }
}
