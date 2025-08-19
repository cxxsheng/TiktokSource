package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dce, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347250Dce {

    @SerializedName("load_more")
    public final C347240Dcd LIZ;

    @SerializedName("enable_ui_adapt")
    public final boolean LIZIZ;

    @SerializedName("big_font_switch")
    public final boolean LIZJ;

    @SerializedName("tab_list_widths")
    public final List<Integer> LIZLLL;

    @SerializedName("enable_lynx_typeface")
    public final boolean LJ;

    @SerializedName("enable_hit_slop")
    public final boolean LJFF;

    @SerializedName("counter_normal_hit_slop")
    public final List<Integer> LJI;

    @SerializedName("counter_btn_decrease_hit_slop")
    public final List<Integer> LJII;

    @SerializedName("counter_btn_increase_hit_slop")
    public final List<Integer> LJIIIIZZ;

    @SerializedName("click_debounce_switch")
    public final boolean LJIIIZ;

    @SerializedName("click_debounce_duration")
    public final int LJIIJ;

    @SerializedName("cartSkipExplicitLoadingTriggerList")
    public final List<String> LJIIJJI;

    @SerializedName("bottom_placeholder_enable_scenes")
    public final List<String> LJIIL;

    @SerializedName("enableEmptyAdjust")
    public final boolean LJIILIIL;

    @SerializedName("enableForbiddenDataCompareCopy")
    public final boolean LJIILJJIL;

    @SerializedName("enableNewPageViewLogic")
    public final boolean LJIILL;

    @SerializedName("enableAlignLoadingOpts")
    public final boolean LJIILLIIL;

    @SerializedName("enableQuestEventParallelExecute")
    public final boolean LJIIZILJ;

    @SerializedName("enableNewEventChainLogic")
    public final boolean LJIJ;

    @SerializedName("disable_incremental_facade")
    public final boolean LJIJI;

    @SerializedName("uplink_codes_need_reload")
    public final List<Integer> LJIJJ;

    @SerializedName("cache_valid_timestamp")
    public final int LJIJJLI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C347250Dce)) {
            return false;
        }
        C347250Dce c347250Dce = (C347250Dce) obj;
        return Intrinsics.areEqual(this.LIZ, c347250Dce.LIZ) && this.LIZIZ == c347250Dce.LIZIZ && this.LIZJ == c347250Dce.LIZJ && Intrinsics.areEqual(this.LIZLLL, c347250Dce.LIZLLL) && this.LJ == c347250Dce.LJ && this.LJFF == c347250Dce.LJFF && Intrinsics.areEqual(this.LJI, c347250Dce.LJI) && Intrinsics.areEqual(this.LJII, c347250Dce.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c347250Dce.LJIIIIZZ) && this.LJIIIZ == c347250Dce.LJIIIZ && this.LJIIJ == c347250Dce.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c347250Dce.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c347250Dce.LJIIL) && this.LJIILIIL == c347250Dce.LJIILIIL && this.LJIILJJIL == c347250Dce.LJIILJJIL && this.LJIILL == c347250Dce.LJIILL && this.LJIILLIIL == c347250Dce.LJIILLIIL && this.LJIIZILJ == c347250Dce.LJIIZILJ && this.LJIJ == c347250Dce.LJIJ && this.LJIJI == c347250Dce.LJIJI && Intrinsics.areEqual(this.LJIJJ, c347250Dce.LJIJJ) && this.LJIJJLI == c347250Dce.LJIJJLI;
    }

    public final int hashCode() {
        C347240Dcd c347240Dcd = this.LIZ;
        int iHashCode = (((((c347240Dcd == null ? 0 : c347240Dcd.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LIZLLL;
        int iHashCode2 = (((((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31) + (this.LJFF ? 1231 : 1237)) * 31;
        List<Integer> list2 = this.LJI;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Integer> list3 = this.LJII;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<Integer> list4 = this.LJIIIIZZ;
        int iHashCode5 = (((((iHashCode4 + (list4 == null ? 0 : list4.hashCode())) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31;
        List<String> list5 = this.LJIIJJI;
        int iHashCode6 = (iHashCode5 + (list5 == null ? 0 : list5.hashCode())) * 31;
        List<String> list6 = this.LJIIL;
        int iHashCode7 = (((((((((((((((iHashCode6 + (list6 == null ? 0 : list6.hashCode())) * 31) + (this.LJIILIIL ? 1231 : 1237)) * 31) + (this.LJIILJJIL ? 1231 : 1237)) * 31) + (this.LJIILL ? 1231 : 1237)) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        List<Integer> list7 = this.LJIJJ;
        return ((iHashCode7 + (list7 != null ? list7.hashCode() : 0)) * 31) + this.LJIJJLI;
    }

    public final String toString() {
        return "CartSettingConfig(loadMoreInfo=" + this.LIZ + ", enableUiAdapt=" + this.LIZIZ + ", bigFontSwitch=" + this.LIZJ + ", tabListWidths=" + this.LIZLLL + ", enableLynxTypeface=" + this.LJ + ", enableHitSlop=" + this.LJFF + ", counterNormalHitSlop=" + this.LJI + ", counterBtnDecreaseHitSlop=" + this.LJII + ", counterBtnIncreaseHitSlop=" + this.LJIIIIZZ + ", clickDebounceSwitch=" + this.LJIIIZ + ", clickDebounceDuration=" + this.LJIIJ + ", cartSkipExplicitLoadingTriggerList=" + this.LJIIJJI + ", bottomPlaceholderEnableScenes=" + this.LJIIL + ", enableEmptyAdjust=" + this.LJIILIIL + ", enableForbiddenDataCompareCopy=" + this.LJIILJJIL + ", enableNewPageViewLogic=" + this.LJIILL + ", enableAlignLoadingOpts=" + this.LJIILLIIL + ", enableQuestEventParallelExecute=" + this.LJIIZILJ + ", enableNewEventChainLogic=" + this.LJIJ + ", disableIncrementalFacade=" + this.LJIJI + ", uplinkCodesNeedReload=" + this.LJIJJ + ", cacheValidDuration=" + this.LJIJJLI + ')';
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public final List<String> LIZIZ() {
        return this.LJIIL;
    }

    public final int LIZJ() {
        return this.LJIJJLI;
    }

    public final List<String> LIZLLL() {
        return this.LJIIJJI;
    }

    public final int LJ() {
        return this.LJIIJ;
    }

    public final boolean LJFF() {
        return this.LJIIIZ;
    }

    public final List<Integer> LJI() {
        return this.LJII;
    }

    public final List<Integer> LJII() {
        return this.LJIIIIZZ;
    }

    public final List<Integer> LJIIIIZZ() {
        return this.LJI;
    }

    public final boolean LJIIIZ() {
        return this.LJFF;
    }

    public final boolean LJIIJ() {
        return this.LJ;
    }

    public final C347240Dcd LJIIJJI() {
        return this.LIZ;
    }

    public final List<Integer> LJIIL() {
        return this.LIZLLL;
    }

    public final List<Integer> LJIILIIL() {
        return this.LJIJJ;
    }

    public C347250Dce() {
        this(new C347240Dcd(4, "部分商品加载失败，请重试"), true, true, null, true, true, CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{12, 12, 12, 12}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{12, 12, 0, 12}), CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{0, 12, 12, 12}), false, 350, CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList(), true, true, true, true, true, false, false, null, 0);
    }

    public C347250Dce(C347240Dcd c347240Dcd, boolean z, boolean z2, List<Integer> list, boolean z3, boolean z4, List<Integer> list2, List<Integer> list3, List<Integer> list4, boolean z5, int i, List<String> list5, List<String> list6, boolean z6, boolean z7, boolean z8, boolean z9, boolean z10, boolean z11, boolean z12, List<Integer> list7, int i2) {
        this.LIZ = c347240Dcd;
        this.LIZIZ = z;
        this.LIZJ = z2;
        this.LIZLLL = list;
        this.LJ = z3;
        this.LJFF = z4;
        this.LJI = list2;
        this.LJII = list3;
        this.LJIIIIZZ = list4;
        this.LJIIIZ = z5;
        this.LJIIJ = i;
        this.LJIIJJI = list5;
        this.LJIIL = list6;
        this.LJIILIIL = z6;
        this.LJIILJJIL = z7;
        this.LJIILL = z8;
        this.LJIILLIIL = z9;
        this.LJIIZILJ = z10;
        this.LJIJ = z11;
        this.LJIJI = z12;
        this.LJIJJ = list7;
        this.LJIJJLI = i2;
    }
}
