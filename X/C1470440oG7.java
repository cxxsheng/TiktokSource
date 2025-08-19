package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oG7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1470440oG7 {

    @SerializedName("max_shelves_pages_num")
    public final int LIZ;

    @SerializedName("anchor_api_list")
    public final List<String> LIZIZ;

    @SerializedName("audience_api_list")
    public final List<String> LIZJ;

    @SerializedName("show_card_hot_sale")
    public final boolean LIZLLL;

    @SerializedName("card_atmosphere_priority_list")
    public final List<Integer> LJ;

    @SerializedName("can_see_new_slot_component")
    public final int LJFF;

    @SerializedName("card_add_show_duration_compare")
    public final boolean LJI;

    @SerializedName("explain_card_top_icon_url_default")
    public final String LJII;

    @SerializedName("explain_card_top_icon_url_coexist")
    public final String LJIIIIZZ;

    @SerializedName("explain_card_tag_type_default")
    public final String LJIIIZ;

    @SerializedName("explain_card_tag_type_coexist")
    public final String LJIIJ;

    @SerializedName("show_anchor_live_data")
    public final int LJIIJJI;

    @SerializedName("show_anchor_explain_card_live_data")
    public final int LJIIL;

    @SerializedName("shelf_card_expand_type")
    public final int LJIILIIL;

    @SerializedName("shelf_card_lable_priority_list")
    public final List<Integer> LJIILJJIL;

    @SerializedName("shelf_fixed_height")
    public final int LJIILL;

    @SerializedName("enable_lynx_shelf")
    public final boolean LJIILLIIL;

    @SerializedName("bootconfig_offline")
    public final boolean LJIIZILJ;

    @SerializedName("enable_optimize_microapp_anchor_edit_shelf")
    public final boolean LJIJ;

    @SerializedName("selling_point_enable")
    public final boolean LJIJI;

    @SerializedName("enable_audience_selling_point")
    public final boolean LJIJJ;

    @SerializedName("enable_new_poster_cover")
    public final boolean LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1470440oG7)) {
            return false;
        }
        C1470440oG7 c1470440oG7 = (C1470440oG7) obj;
        return this.LIZ == c1470440oG7.LIZ && Intrinsics.areEqual(this.LIZIZ, c1470440oG7.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1470440oG7.LIZJ) && this.LIZLLL == c1470440oG7.LIZLLL && Intrinsics.areEqual(this.LJ, c1470440oG7.LJ) && this.LJFF == c1470440oG7.LJFF && this.LJI == c1470440oG7.LJI && Intrinsics.areEqual(this.LJII, c1470440oG7.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1470440oG7.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1470440oG7.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1470440oG7.LJIIJ) && this.LJIIJJI == c1470440oG7.LJIIJJI && this.LJIIL == c1470440oG7.LJIIL && this.LJIILIIL == c1470440oG7.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c1470440oG7.LJIILJJIL) && this.LJIILL == c1470440oG7.LJIILL && this.LJIILLIIL == c1470440oG7.LJIILLIIL && this.LJIIZILJ == c1470440oG7.LJIIZILJ && this.LJIJ == c1470440oG7.LJIJ && this.LJIJI == c1470440oG7.LJIJI && this.LJIJJ == c1470440oG7.LJIJJ && this.LJIJJLI == c1470440oG7.LJIJJLI;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        List<String> list = this.LIZIZ;
        int iHashCode = (i + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        List<Integer> list3 = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31) + this.LJFF) * 31) + (this.LJI ? 1231 : 1237)) * 31;
        String str = this.LJII;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIZ;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJ;
        int iHashCode7 = (((((((iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL) * 31;
        List<Integer> list4 = this.LJIILJJIL;
        return ((((((((((((((iHashCode7 + (list4 != null ? list4.hashCode() : 0)) * 31) + this.LJIILL) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31) + (this.LJIJJLI ? 1231 : 1237);
    }

    public final String toString() {
        return "OpenPlatformMicroAppConfig(maxShelvesPagesNum=" + this.LIZ + ", anchorApiList=" + this.LIZIZ + ", audienceApiList=" + this.LIZJ + ", showExplainCardHotAtmosphere=" + this.LIZLLL + ", explainCardSupplementInfoPriorityList=" + this.LJ + ", canSeeNewSlotComponent=" + this.LJFF + ", explainCardAddShowDurationCompare=" + this.LJI + ", explainCardTopIconUrlDefault=" + this.LJII + ", explainCardTopIconUrlCoexist=" + this.LJIIIIZZ + ", explainCardTagTypeDefault=" + this.LJIIIZ + ", explainCardTagTypeCoexist=" + this.LJIIJ + ", showAnchorLiveData=" + this.LJIIJJI + ", showAnchorExplainCardLiveData=" + this.LJIIL + ", shelfCardExpandType=" + this.LJIILIIL + ", shelfCardLabelPriorityList=" + this.LJIILJJIL + ", shelfFixedHeight=" + this.LJIILL + ", enableLynxShelf=" + this.LJIILLIIL + ", bootconfigOffline=" + this.LJIIZILJ + ", enableShelfEditOpt=" + this.LJIJ + ", shelfSellingPointEnabled=" + this.LJIJI + ", enableAudienceShelfSellingPoint=" + this.LJIJJ + ", enableShelfNewPosterCover=" + this.LJIJJLI + ')';
    }

    public final List<String> LIZ() {
        return this.LIZIZ;
    }

    public final List<String> LIZIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LJIIZILJ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LJIJJ;
    }

    public final boolean LJFF() {
        return this.LJIILLIIL;
    }

    public final boolean LJI() {
        return this.LJIJ;
    }

    public final boolean LJII() {
        return this.LJIJJLI;
    }

    public final boolean LJIIIIZZ() {
        return this.LJI;
    }

    public final List<Integer> LJIIIZ() {
        return this.LJ;
    }

    public final String LJIIJ() {
        return this.LJIIJ;
    }

    public final String LJIIJJI() {
        return this.LJIIIZ;
    }

    public final String LJIIL() {
        return this.LJIIIIZZ;
    }

    public final String LJIILIIL() {
        return this.LJII;
    }

    public final int LJIILJJIL() {
        return this.LIZ;
    }

    public final int LJIILL() {
        return this.LJIILIIL;
    }

    public final List<Integer> LJIILLIIL() {
        return this.LJIILJJIL;
    }

    public final int LJIIZILJ() {
        return this.LJIILL;
    }

    public final boolean LJIJ() {
        return this.LJIJI;
    }

    public final int LJIJI() {
        return this.LJIIL;
    }

    public final int LJIJJ() {
        return this.LJIIJJI;
    }

    public final boolean LJIJJLI() {
        return this.LIZLLL;
    }

    public C1470440oG7() {
        this(20, null, null, true, null, 0, false, null, null, null, null, 0, 0, 0, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{1, 2, 4, 5, 3}), 0, false, false, false, false, false, false);
    }

    public C1470440oG7(int i, List<String> list, List<String> list2, boolean z, List<Integer> list3, int i2, boolean z2, String str, String str2, String str3, String str4, int i3, int i4, int i5, List<Integer> list4, int i6, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8) {
        this.LIZ = i;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = z;
        this.LJ = list3;
        this.LJFF = i2;
        this.LJI = z2;
        this.LJII = str;
        this.LJIIIIZZ = str2;
        this.LJIIIZ = str3;
        this.LJIIJ = str4;
        this.LJIIJJI = i3;
        this.LJIIL = i4;
        this.LJIILIIL = i5;
        this.LJIILJJIL = list4;
        this.LJIILL = i6;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = z4;
        this.LJIJ = z5;
        this.LJIJI = z6;
        this.LJIJJ = z7;
        this.LJIJJLI = z8;
    }
}
