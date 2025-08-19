package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jeL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1293260jeL {
    public final Integer LIZ;
    public final Long LIZIZ;
    public final Long LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public String LJFF;
    public final Integer LJI;
    public String LJII;
    public String LJIIIIZZ;
    public final C0M5B LJIIIZ;
    public final Boolean LJIIJ;
    public final String LJIIJJI;
    public final String LJIIL;
    public final String LJIILIIL;
    public String LJIILJJIL;
    public final Boolean LJIILL;
    public final int LJIILLIIL;
    public final Map<String, String> LJIIZILJ;
    public String LJIJ;
    public String LJIJI;
    public final boolean LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public boolean LJJ;
    public int LJJI;

    public C1293260jeL() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1293260jeL)) {
            return false;
        }
        C1293260jeL c1293260jeL = (C1293260jeL) obj;
        return Intrinsics.areEqual(this.LIZ, c1293260jeL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1293260jeL.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1293260jeL.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1293260jeL.LIZLLL) && Intrinsics.areEqual(this.LJ, c1293260jeL.LJ) && Intrinsics.areEqual(this.LJFF, c1293260jeL.LJFF) && Intrinsics.areEqual(this.LJI, c1293260jeL.LJI) && Intrinsics.areEqual(this.LJII, c1293260jeL.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1293260jeL.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1293260jeL.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1293260jeL.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1293260jeL.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1293260jeL.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1293260jeL.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1293260jeL.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1293260jeL.LJIILL) && this.LJIILLIIL == c1293260jeL.LJIILLIIL && Intrinsics.areEqual(this.LJIIZILJ, c1293260jeL.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c1293260jeL.LJIJ) && Intrinsics.areEqual(this.LJIJI, c1293260jeL.LJIJI) && this.LJIJJ == c1293260jeL.LJIJJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        String str = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str == null ? 0 : str.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C0M5B c0m5b = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (c0m5b == null ? 0 : c0m5b.hashCode())) * 31;
        Boolean bool = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str7 == null ? 0 : str7.hashCode())) * 31;
        Boolean bool2 = this.LJIILL;
        int iHashCode16 = (((iHashCode15 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + this.LJIILLIIL) * 31;
        Map<String, String> map = this.LJIIZILJ;
        int iHashCode17 = (iHashCode16 + (map == null ? 0 : map.hashCode())) * 31;
        String str8 = this.LJIJ;
        int iHashCode18 = (iHashCode17 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIJI;
        return ((iHashCode18 + (str9 != null ? str9.hashCode() : 0)) * 31) + (this.LJIJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "RecommendApiParam(type=" + this.LIZ + ", max=" + this.LIZIZ + ", min=" + this.LIZJ + ", count=" + this.LIZLLL + ", feedStyle=" + this.LJ + ", awemeId=" + this.LJFF + ", pullType=" + this.LJI + ", awemeIds=" + this.LJII + ", pushParams=" + this.LJIIIIZZ + ", localCache=" + this.LJIIIZ + ", isFirst=" + this.LJIIJ + ", biddingInfo=" + this.LJIIJJI + ", showIds=" + this.LJIIL + ", cachedIds=" + this.LJIILIIL + ", gdLabel=" + this.LJIILJJIL + ", cachePb=" + this.LJIILL + ", smartClientType=" + this.LJIILLIIL + ", extraParam=" + this.LJIIZILJ + ", feedLiveShareRoomId=" + this.LJIJ + ", feedLiveShareRoomMode=" + this.LJIJI + ", ignoreRelieve=" + this.LJIJJ + ')';
    }

    public C1293260jeL(Integer num, Long l, Long l2, Integer num2, Integer num3, String str, Integer num4, String str2, String str3, C0M5B c0m5b, Boolean bool, String str4, String str5, String str6, String str7, Boolean bool2, int i, Map<String, String> map, String str8, String str9, boolean z) {
        this.LIZ = num;
        this.LIZIZ = l;
        this.LIZJ = l2;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = str;
        this.LJI = num4;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = c0m5b;
        this.LJIIJ = bool;
        this.LJIIJJI = str4;
        this.LJIIL = str5;
        this.LJIILIIL = str6;
        this.LJIILJJIL = str7;
        this.LJIILL = bool2;
        this.LJIILLIIL = i;
        this.LJIIZILJ = map;
        this.LJIJ = str8;
        this.LJIJI = str9;
        this.LJIJJ = z;
        this.LJJI = -1;
    }
}
