package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dxd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1074580dxd {

    @SerializedName("container")
    public final C964420b5x LIZ;

    @SerializedName("head_icon")
    public final C964310b5m LIZIZ;

    @SerializedName("prefix_text")
    public final C964450b60 LIZJ;

    @SerializedName("delimiter1")
    public final C964340b5p LIZLLL;

    @SerializedName("word")
    public final C964450b60 LJ;

    @SerializedName("delimiter2")
    public final C964340b5p LJFF;

    @SerializedName("suffix_text")
    public final C964450b60 LJI;

    @SerializedName("tail_text")
    public final C964450b60 LJII;

    @SerializedName("tail_icon")
    public final C964310b5m LJIIIIZZ;

    @SerializedName("type")
    public final String LJIIIZ;

    @SerializedName("position")
    public final String LJIIJ;

    @SerializedName("schema")
    public final String LJIIJJI;

    @SerializedName("event")
    public final List<C965500b7h> LJIIL;

    @SerializedName("need_general_search_info")
    public final Boolean LJIILIIL;

    @SerializedName("need_cover_info")
    public final Integer LJIILJJIL;
    public int LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1074580dxd)) {
            return false;
        }
        C1074580dxd c1074580dxd = (C1074580dxd) obj;
        return Intrinsics.areEqual(this.LIZ, c1074580dxd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1074580dxd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1074580dxd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1074580dxd.LIZLLL) && Intrinsics.areEqual(this.LJ, c1074580dxd.LJ) && Intrinsics.areEqual(this.LJFF, c1074580dxd.LJFF) && Intrinsics.areEqual(this.LJI, c1074580dxd.LJI) && Intrinsics.areEqual(this.LJII, c1074580dxd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1074580dxd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1074580dxd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1074580dxd.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1074580dxd.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1074580dxd.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1074580dxd.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1074580dxd.LJIILJJIL) && this.LJIILL == c1074580dxd.LJIILL;
    }

    public final int hashCode() {
        C964420b5x c964420b5x = this.LIZ;
        int iHashCode = (c964420b5x == null ? 0 : c964420b5x.hashCode()) * 31;
        C964310b5m c964310b5m = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c964310b5m == null ? 0 : c964310b5m.hashCode())) * 31;
        C964450b60 c964450b60 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c964450b60 == null ? 0 : c964450b60.hashCode())) * 31;
        C964340b5p c964340b5p = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c964340b5p == null ? 0 : c964340b5p.hashCode())) * 31;
        C964450b60 c964450b602 = this.LJ;
        int iHashCode5 = (iHashCode4 + (c964450b602 == null ? 0 : c964450b602.hashCode())) * 31;
        C964340b5p c964340b5p2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (c964340b5p2 == null ? 0 : c964340b5p2.hashCode())) * 31;
        C964450b60 c964450b603 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c964450b603 == null ? 0 : c964450b603.hashCode())) * 31;
        C964450b60 c964450b604 = this.LJII;
        int iHashCode8 = (iHashCode7 + (c964450b604 == null ? 0 : c964450b604.hashCode())) * 31;
        C964310b5m c964310b5m2 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (c964310b5m2 == null ? 0 : c964310b5m2.hashCode())) * 31;
        String str = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<C965500b7h> list = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LJIILJJIL;
        return ((iHashCode14 + (num != null ? num.hashCode() : 0)) * 31) + this.LJIILL;
    }

    public final String toString() {
        return "CommonBarInfoModel(container=" + this.LIZ + ", headIcon=" + this.LIZIZ + ", prefixText=" + this.LIZJ + ", delimiter1=" + this.LIZLLL + ", word=" + this.LJ + ", delimiter2=" + this.LJFF + ", suffixText=" + this.LJI + ", tailText=" + this.LJII + ", tailIcon=" + this.LJIIIIZZ + ", type=" + this.LJIIIZ + ", position=" + this.LJIIJ + ", schema=" + this.LJIIJJI + ", events=" + this.LJIIL + ", needGeneralSearchInfo=" + this.LJIILIIL + ", needCoverInfo=" + this.LJIILJJIL + ", uiPosition=" + this.LJIILL + ')';
    }

    public final C964420b5x LIZ() {
        return this.LIZ;
    }

    public final C964340b5p LIZIZ() {
        return this.LIZLLL;
    }

    public final C964340b5p LIZJ() {
        return this.LJFF;
    }

    public final List<C965500b7h> LIZLLL() {
        return this.LJIIL;
    }

    public final C964310b5m LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LJIILJJIL;
    }

    public final Boolean LJI() {
        return this.LJIILIIL;
    }

    public final String LJII() {
        return this.LJIIJ;
    }

    public final C964450b60 LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LJIIJJI;
    }

    public final C964450b60 LJIIJ() {
        return this.LJI;
    }

    public final C964310b5m LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final C964450b60 LJIIL() {
        return this.LJII;
    }

    public final String LJIILIIL() {
        return this.LJIIIZ;
    }

    public final C964450b60 LJIILJJIL() {
        return this.LJ;
    }

    public C1074580dxd() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, Boolean.FALSE, null, -1);
    }

    public C1074580dxd(C964420b5x c964420b5x, C964310b5m c964310b5m, C964450b60 c964450b60, C964340b5p c964340b5p, C964450b60 c964450b602, C964340b5p c964340b5p2, C964450b60 c964450b603, C964450b60 c964450b604, C964310b5m c964310b5m2, String str, String str2, String str3, List<C965500b7h> list, Boolean bool, Integer num, int i) {
        this.LIZ = c964420b5x;
        this.LIZIZ = c964310b5m;
        this.LIZJ = c964450b60;
        this.LIZLLL = c964340b5p;
        this.LJ = c964450b602;
        this.LJFF = c964340b5p2;
        this.LJI = c964450b603;
        this.LJII = c964450b604;
        this.LJIIIIZZ = c964310b5m2;
        this.LJIIIZ = str;
        this.LJIIJ = str2;
        this.LJIIJJI = str3;
        this.LJIIL = list;
        this.LJIILIIL = bool;
        this.LJIILJJIL = num;
        this.LJIILL = i;
    }
}
