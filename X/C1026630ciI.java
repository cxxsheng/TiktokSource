package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026630ciI {

    @SerializedName("is_action")
    public final Boolean LIZ;

    @SerializedName("interest_level")
    public final Integer LIZIZ;

    @SerializedName("support_tab")
    public final Boolean LIZJ;

    @SerializedName("support_left_slide")
    public final Boolean LIZLLL;

    @SerializedName("left_slide_enter_style")
    public final Boolean LJ;

    @SerializedName("require_no_order")
    public final Boolean LJFF;

    @SerializedName("second")
    public final Integer LJI;

    @SerializedName("finish_timing")
    public final List<C392001Xn> LJII;

    @SerializedName("play_num")
    public final Integer LJIIIIZZ;

    @SerializedName("support_page")
    public final Boolean LJIIIZ;

    @SerializedName("implicit_actions")
    public final List<C1026610ciG> LJIIJ;

    @SerializedName("same_block_name")
    public final String LJIIJJI;

    @SerializedName("tab_id")
    public final String LJIIL;

    @SerializedName("traffic_from")
    public final String LJIILIIL;

    @SerializedName("is_strongly_recommend")
    public final String LJIILJJIL;

    @SerializedName("need_req")
    public final Boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1026630ciI)) {
            return false;
        }
        C1026630ciI c1026630ciI = (C1026630ciI) obj;
        return Intrinsics.areEqual(this.LIZ, c1026630ciI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1026630ciI.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1026630ciI.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1026630ciI.LIZLLL) && Intrinsics.areEqual(this.LJ, c1026630ciI.LJ) && Intrinsics.areEqual(this.LJFF, c1026630ciI.LJFF) && Intrinsics.areEqual(this.LJI, c1026630ciI.LJI) && Intrinsics.areEqual(this.LJII, c1026630ciI.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1026630ciI.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1026630ciI.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1026630ciI.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1026630ciI.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1026630ciI.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1026630ciI.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1026630ciI.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1026630ciI.LJIILL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Integer num2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C392001Xn> list = this.LJII;
        int iHashCode8 = (iHashCode7 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Boolean bool6 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        List<C1026610ciG> list2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool7 = this.LJIILL;
        return iHashCode15 + (bool7 != null ? bool7.hashCode() : 0);
    }

    public final String toString() {
        return "InterestAction(isAction=" + this.LIZ + ", interestLevel=" + this.LIZIZ + ", supportTab=" + this.LIZJ + ", supportLeftSlide=" + this.LIZLLL + ", leftSlideEnterStyle=" + this.LJ + ", requireNoOrder=" + this.LJFF + ", second=" + this.LJI + ", finishTiming=" + this.LJII + ", playNum=" + this.LJIIIIZZ + ", supportPage=" + this.LJIIIZ + ", implicitActions=" + this.LJIIJ + ", sameBlockName=" + this.LJIIJJI + ", tabId=" + this.LJIIL + ", trafficFrom=" + this.LJIILIIL + ", isStronglyRecommend=" + this.LJIILJJIL + ", needReq=" + this.LJIILL + ')';
    }

    public final List<C392001Xn> LIZ() {
        return this.LJII;
    }

    public final List<C1026610ciG> LIZIZ() {
        return this.LJIIJ;
    }

    public final Integer LIZJ() {
        return this.LIZIZ;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LJIILL;
    }

    public final Integer LJFF() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LJIIJJI;
    }

    public final Integer LJIIIIZZ() {
        return this.LJI;
    }

    public final Boolean LJIIIZ() {
        return this.LIZLLL;
    }

    public final Boolean LJIIJ() {
        return this.LJIIIZ;
    }

    public final Boolean LJIIJJI() {
        return this.LIZJ;
    }

    public final String LJIIL() {
        return this.LJIIL;
    }

    public final String LJIILIIL() {
        return this.LJIILIIL;
    }

    public final Boolean LJIILJJIL() {
        return this.LIZ;
    }

    public final String LJIILL() {
        return this.LJIILJJIL;
    }

    public C1026630ciI() {
        this(Boolean.FALSE, 0, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, null, null, null, null, null, null, null, null, null, null);
    }

    public C1026630ciI(Boolean bool, Integer num, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Integer num2, List<C392001Xn> list, Integer num3, Boolean bool6, List<C1026610ciG> list2, String str, String str2, String str3, String str4, Boolean bool7) {
        this.LIZ = bool;
        this.LIZIZ = num;
        this.LIZJ = bool2;
        this.LIZLLL = bool3;
        this.LJ = bool4;
        this.LJFF = bool5;
        this.LJI = num2;
        this.LJII = list;
        this.LJIIIIZZ = num3;
        this.LJIIIZ = bool6;
        this.LJIIJ = list2;
        this.LJIIJJI = str;
        this.LJIIL = str2;
        this.LJIILIIL = str3;
        this.LJIILJJIL = str4;
        this.LJIILL = bool7;
    }
}
