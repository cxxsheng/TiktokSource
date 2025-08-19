package X;

import com.huawei.updatesdk.service.appmgr.bean.a;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18ii, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21403318ii {
    public int LIZ;
    public int LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final int LJFF;
    public String LJI;
    public String LJII;
    public String LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public final int LJIIJJI;
    public Integer LJIIL;
    public final int LJIILIIL;
    public final int LJIILJJIL;
    public Boolean LJIILL;
    public String LJIILLIIL;
    public int LJIIZILJ;
    public String LJIJ;
    public final boolean LJIJI;
    public final int LJIJJ;
    public final boolean LJIJJLI;
    public String LJIL;
    public String LJJ;
    public String LJJI;
    public int LJJIFFI;

    public C21403318ii() {
        this(0, 0, null, null, 0, 0, null, null, null, 0, 0, 0, false, 0, false, 67108863);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21403318ii)) {
            return false;
        }
        C21403318ii c21403318ii = (C21403318ii) obj;
        return this.LIZ == c21403318ii.LIZ && this.LIZIZ == c21403318ii.LIZIZ && Intrinsics.areEqual(this.LIZJ, c21403318ii.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21403318ii.LIZLLL) && this.LJ == c21403318ii.LJ && this.LJFF == c21403318ii.LJFF && Intrinsics.areEqual(this.LJI, c21403318ii.LJI) && Intrinsics.areEqual(this.LJII, c21403318ii.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21403318ii.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21403318ii.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21403318ii.LJIIJ) && this.LJIIJJI == c21403318ii.LJIIJJI && Intrinsics.areEqual(this.LJIIL, c21403318ii.LJIIL) && this.LJIILIIL == c21403318ii.LJIILIIL && this.LJIILJJIL == c21403318ii.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, c21403318ii.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c21403318ii.LJIILLIIL) && this.LJIIZILJ == c21403318ii.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c21403318ii.LJIJ) && this.LJIJI == c21403318ii.LJIJI && this.LJIJJ == c21403318ii.LJIJJ && this.LJIJJLI == c21403318ii.LJIJJLI && Intrinsics.areEqual(this.LJIL, c21403318ii.LJIL) && Intrinsics.areEqual(this.LJJ, c21403318ii.LJJ) && Intrinsics.areEqual(this.LJJI, c21403318ii.LJJI) && this.LJJIFFI == c21403318ii.LJJIFFI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode6 = (((iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIJJI) * 31;
        Integer num = this.LJIIL;
        int iHashCode7 = (((((iHashCode6 + (num == null ? 0 : num.hashCode())) * 31) + this.LJIILIIL) * 31) + this.LJIILJJIL) * 31;
        Boolean bool = this.LJIILL;
        int iHashCode8 = (iHashCode7 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str6 = this.LJIILLIIL;
        int iHashCode9 = (((iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.LJIIZILJ) * 31;
        String str7 = this.LJIJ;
        int iHashCode10 = (((((((iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + this.LJIJJ) * 31) + (this.LJIJJLI ? 1231 : 1237)) * 31;
        String str8 = this.LJIL;
        int iHashCode11 = (iHashCode10 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJJ;
        int iHashCode12 = (iHashCode11 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJJI;
        return ((iHashCode12 + (str10 != null ? str10.hashCode() : 0)) * 31) + this.LJJIFFI;
    }

    public final String toString() {
        return "AdProductExtraData(ad_rit=" + this.LIZ + ", pricing_type=" + this.LIZIZ + ", business_type=" + this.LIZJ + ", scene=" + this.LIZLLL + ", video_type=" + this.LJ + ", strategy_type=" + this.LJFF + ", column_type=" + this.LJI + ", anchor_id=" + this.LJII + ", room_id=" + this.LJIIIIZZ + ", poi_id=" + this.LJIIIZ + ", groupon_id=" + this.LJIIJ + ", pull_type=" + this.LJIIJJI + ", wc_skip_type=" + this.LJIIL + ", origin_system_origin=" + this.LJIILIIL + ", ad_source_type=" + this.LJIILJJIL + ", is_weak_style=" + this.LJIILL + ", comment_style=" + this.LJIILLIIL + ", card_type=" + this.LJIIZILJ + ", card_name=" + this.LJIJ + ", is_candidate_ad=" + this.LJIJI + ", min_show_button_seconds=" + this.LJIJJ + ", isSoftAd=" + this.LJIJJLI + ", mixId=" + this.LJIL + ", seriesId=" + this.LJJ + ", authorIesUserId=" + this.LJJI + ", show_pos=" + this.LJJIFFI + ')';
    }

    public C21403318ii(int i, int i2, String str, String str2, int i3, int i4, String str3, String str4, String str5, int i5, int i6, int i7, boolean z, int i8, boolean z2, int i9) {
        Boolean bool;
        int i10;
        int i11;
        int i12 = i3;
        String str6 = str;
        int i13 = i2;
        int i14 = i5;
        String str7 = str5;
        String str8 = str4;
        String str9 = str3;
        int i15 = i4;
        boolean z3 = z2;
        int i16 = i8;
        boolean z4 = z;
        int i17 = i7;
        int i18 = i6;
        int i19 = (i9 & 1) != 0 ? 0 : i;
        i13 = (i9 & 2) != 0 ? 0 : i13;
        str6 = (i9 & 4) != 0 ? "" : str6;
        String scene = (i9 & 8) == 0 ? str2 : "";
        i12 = (i9 & 16) != 0 ? -1 : i12;
        i15 = (i9 & 32) != 0 ? 0 : i15;
        str9 = (i9 & 64) != 0 ? null : str9;
        str8 = (i9 & 128) != 0 ? null : str8;
        str7 = (i9 & 256) != 0 ? null : str7;
        i14 = (i9 & 2048) != 0 ? -1 : i14;
        i18 = (i9 & 8192) != 0 ? -1 : i18;
        i17 = (i9 & 16384) != 0 ? -1 : i17;
        if ((32768 & i9) != 0) {
            bool = Boolean.FALSE;
        } else {
            bool = null;
        }
        if ((131072 & i9) != 0) {
            i10 = -1;
        } else {
            i10 = 0;
        }
        z4 = (524288 & i9) != 0 ? false : z4;
        i16 = (1048576 & i9) != 0 ? 0 : i16;
        z3 = (2097152 & i9) != 0 ? false : z3;
        if ((i9 & a.PARSE_IS_REMOVABLE_PREINSTALLED_APK) != 0) {
            i11 = -1;
        } else {
            i11 = 0;
        }
        String business_type = str6;
        Intrinsics.checkNotNullParameter(business_type, "business_type");
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = i19;
        this.LIZIZ = i13;
        this.LIZJ = str6;
        this.LIZLLL = scene;
        this.LJ = i12;
        this.LJFF = i15;
        this.LJI = str9;
        this.LJII = str8;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = null;
        this.LJIIJ = null;
        this.LJIIJJI = i14;
        this.LJIIL = null;
        this.LJIILIIL = i18;
        this.LJIILJJIL = i17;
        this.LJIILL = bool;
        this.LJIILLIIL = null;
        this.LJIIZILJ = i10;
        this.LJIJ = null;
        this.LJIJI = z4;
        this.LJIJJ = i16;
        this.LJIJJLI = z3;
        this.LJIL = null;
        this.LJJ = null;
        this.LJJI = null;
        this.LJJIFFI = i11;
    }
}
