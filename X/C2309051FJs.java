package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FJs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2309051FJs {

    @SerializedName("enable")
    public Boolean LIZ;

    @SerializedName("mask_width")
    public Integer LIZIZ;

    @SerializedName("top_left_entrance_margin_left")
    public Integer LIZJ;

    @SerializedName("top_left_entrance_margin_right")
    public Integer LIZLLL;

    @SerializedName("top_right_entrance_margin_left")
    public Integer LJ;

    @SerializedName("top_right_entrance_margin_right")
    public Integer LJFF;

    @SerializedName("top_right_tool_margin_left")
    public Integer LJI;

    @SerializedName("top_right_tool_margin_right")
    public Integer LJII;

    @SerializedName("tab_padding_min")
    public Integer LJIIIIZZ;

    @SerializedName("tab_padding_max")
    public Integer LJIIIZ;

    @SerializedName("tab_redpoint_degrade_padding")
    public Integer LJIIJ;

    @SerializedName("tab_text_size")
    public Integer LJIIJJI;

    @SerializedName("endtab_exposure_distance_min")
    public Integer LJIIL;

    @SerializedName("endtab_exposure_distance_max")
    public Integer LJIILIIL;

    @SerializedName("loading_view_margin_right")
    public Integer LJIILJJIL;

    @SerializedName("v2_config")
    public C2309061FJt LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2309051FJs)) {
            return false;
        }
        C2309051FJs c2309051FJs = (C2309051FJs) obj;
        return Intrinsics.areEqual(this.LIZ, c2309051FJs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2309051FJs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2309051FJs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2309051FJs.LIZLLL) && Intrinsics.areEqual(this.LJ, c2309051FJs.LJ) && Intrinsics.areEqual(this.LJFF, c2309051FJs.LJFF) && Intrinsics.areEqual(this.LJI, c2309051FJs.LJI) && Intrinsics.areEqual(this.LJII, c2309051FJs.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2309051FJs.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2309051FJs.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c2309051FJs.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c2309051FJs.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c2309051FJs.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c2309051FJs.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c2309051FJs.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c2309051FJs.LJIILL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num7 == null ? 0 : num7.hashCode())) * 31;
        Integer num8 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num8 == null ? 0 : num8.hashCode())) * 31;
        Integer num9 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num9 == null ? 0 : num9.hashCode())) * 31;
        Integer num10 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (num10 == null ? 0 : num10.hashCode())) * 31;
        Integer num11 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (num11 == null ? 0 : num11.hashCode())) * 31;
        Integer num12 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (num12 == null ? 0 : num12.hashCode())) * 31;
        Integer num13 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (num13 == null ? 0 : num13.hashCode())) * 31;
        Integer num14 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (num14 == null ? 0 : num14.hashCode())) * 31;
        C2309061FJt c2309061FJt = this.LJIILL;
        return iHashCode15 + (c2309061FJt != null ? c2309061FJt.hashCode() : 0);
    }

    public final String toString() {
        return "MainTitleBarConfig(enable=" + this.LIZ + ", maskWidth=" + this.LIZIZ + ", topLeftEntranceMarginLeft=" + this.LIZJ + ", topLeftEntranceMarginRight=" + this.LIZLLL + ", topRightEntranceMarginLeft=" + this.LJ + ", topRightEntranceMarginRight=" + this.LJFF + ", topRightToolMarginLeft=" + this.LJI + ", topRightToolMarginRight=" + this.LJII + ", tabPaddingMin=" + this.LJIIIIZZ + ", tabPaddingMax=" + this.LJIIIZ + ", tabRedpointDegradePadding=" + this.LJIIJ + ", tabTextSize=" + this.LJIIJJI + ", endtabExposureDistanceMin=" + this.LJIIL + ", endtabExposureDistanceMax=" + this.LJIILIIL + ", loadingViewMarginRight=" + this.LJIILJJIL + ", v2Config=" + this.LJIILL + ')';
    }

    public final Boolean LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LJIILIIL;
    }

    public final Integer LIZJ() {
        return this.LJIIL;
    }

    public final Integer LIZLLL() {
        return this.LJIILJJIL;
    }

    public final Integer LJ() {
        return this.LIZIZ;
    }

    public final Integer LJFF() {
        return this.LJIIIZ;
    }

    public final Integer LJI() {
        return this.LJIIIIZZ;
    }

    public final Integer LJII() {
        return this.LJIIJ;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final Integer LJIIIZ() {
        return this.LIZJ;
    }

    public final Integer LJIIJ() {
        return this.LIZLLL;
    }

    public final Integer LJIIJJI() {
        return this.LJ;
    }

    public final Integer LJIIL() {
        return this.LJFF;
    }

    public final Integer LJIILIIL() {
        return this.LJI;
    }

    public final Integer LJIILJJIL() {
        return this.LJII;
    }

    public final C2309061FJt LJIILL() {
        return this.LJIILL;
    }

    public C2309051FJs() {
        this(null, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, new C2309061FJt(false, new C2309031FJq(2, 8, 3, 6, null, 20, null)));
    }

    public C2309051FJs(Boolean bool, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7, Integer num8, Integer num9, Integer num10, Integer num11, Integer num12, Integer num13, Integer num14, C2309061FJt c2309061FJt) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = num2;
        this.LIZLLL = num3;
        this.LJ = num4;
        this.LJFF = num5;
        this.LJI = num6;
        this.LJII = num7;
        this.LJIIIIZZ = num8;
        this.LJIIIZ = num9;
        this.LJIIJ = num10;
        this.LJIIJJI = num11;
        this.LJIIL = num12;
        this.LJIILIIL = num13;
        this.LJIILJJIL = num14;
        this.LJIILL = c2309061FJt;
    }
}
