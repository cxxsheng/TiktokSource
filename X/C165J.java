package X;

import com.bytedance.locallife.model.poi.resp.PoiDistanceModel;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.JsonObject;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.poi.model.AlbumTabListModel;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.165J, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C165J {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("show_head_image")
    public final boolean LIZIZ;

    @SerializedName("head_image_start_offset")
    public final PoiDistanceModel LIZJ;

    @SerializedName("lynx_url")
    public final String LIZLLL;

    @SerializedName("lynx_data")
    public final JsonObject LJ;

    @SerializedName("album_bottom_bar_params")
    public final JsonObject LJFF;

    @SerializedName("show_trip_native_head_image")
    public final Integer LJI;

    @SerializedName("head_image_tag_opt")
    public final Boolean LJII;

    @SerializedName("show_album_text")
    public final Boolean LJIIIIZZ;

    @SerializedName("show_share_icon")
    public final Boolean LJIIIZ;

    @SerializedName("show_tag_lab")
    public final Boolean LJIIJ;

    @SerializedName("show_more_icon_only")
    public final Boolean LJIIJJI;

    @SerializedName("show_multi_pager")
    public final Boolean LJIIL;

    @SerializedName("anchor_pager_type")
    public final String LJIILIIL;

    @SerializedName("should_force_show")
    public final Boolean LJIILJJIL;

    @SerializedName("poi_page_layout_style")
    public final String LJIILL;

    @SerializedName("poi_enable_corner")
    public final Boolean LJIILLIIL;

    @SerializedName("photo_page_tab_list")
    public final List<AlbumTabListModel> LJIIZILJ;

    @SerializedName("poi_ui_enhance_content_style")
    public final Integer LJIJ;

    @SerializedName("use_content_container")
    public final boolean LJIJI;

    @SerializedName("tab_list")
    public final List<C20646215jt> LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C165J)) {
            return false;
        }
        C165J c165j = (C165J) obj;
        return this.LIZ == c165j.LIZ && this.LIZIZ == c165j.LIZIZ && Intrinsics.areEqual(this.LIZJ, c165j.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c165j.LIZLLL) && Intrinsics.areEqual(this.LJ, c165j.LJ) && Intrinsics.areEqual(this.LJFF, c165j.LJFF) && Intrinsics.areEqual(this.LJI, c165j.LJI) && Intrinsics.areEqual(this.LJII, c165j.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c165j.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c165j.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c165j.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c165j.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c165j.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c165j.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c165j.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c165j.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c165j.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c165j.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c165j.LJIJ) && this.LJIJI == c165j.LJIJI && Intrinsics.areEqual(this.LJIJJ, c165j.LJIJJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        PoiDistanceModel poiDistanceModel = this.LIZJ;
        int iHashCode = (i + (poiDistanceModel == null ? 0 : poiDistanceModel.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        JsonObject jsonObject = this.LJ;
        int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
        JsonObject jsonObject2 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (jsonObject2 == null ? 0 : jsonObject2.hashCode())) * 31;
        Integer num = this.LJI;
        int iHashCode5 = (iHashCode4 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJII;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        String str2 = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool7 = this.LJIILJJIL;
        int iHashCode13 = (iHashCode12 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        String str3 = this.LJIILL;
        int iHashCode14 = (iHashCode13 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool8 = this.LJIILLIIL;
        int iHashCode15 = (iHashCode14 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        List<AlbumTabListModel> list = this.LJIIZILJ;
        int iHashCode16 = (iHashCode15 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num2 = this.LJIJ;
        int iHashCode17 = (((iHashCode16 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIJI ? 1231 : 1237)) * 31;
        List<C20646215jt> list2 = this.LJIJJ;
        return iHashCode17 + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        return "PoiQuickPageHeadImageData(type=" + this.LIZ + ", showHeadImage=" + this.LIZIZ + ", headImageStartOffset=" + this.LIZJ + ", lynxUrl=" + this.LIZLLL + ", lynxData=" + this.LJ + ", bottomBarParams=" + this.LJFF + ", showTripNativeHeadImage=" + this.LJI + ", headImageTagOpt=" + this.LJII + ", showAlbumText=" + this.LJIIIIZZ + ", showShareIcon=" + this.LJIIIZ + ", showTagLab=" + this.LJIIJ + ", showMoreIconOnly=" + this.LJIIJJI + ", showMultiPager=" + this.LJIIL + ", anchorPagerType=" + this.LJIILIIL + ", shouldForceShow=" + this.LJIILJJIL + ", poiPageLayoutStyle=" + this.LJIILL + ", poiEnableCorner=" + this.LJIILLIIL + ", photoTabList=" + this.LJIIZILJ + ", poiUiEnhanceContentStyle=" + this.LJIJ + ", useContentContainer=" + this.LJIJI + ", contentTabList=" + this.LJIJJ + ')';
    }

    public final JsonObject LIZ() {
        return this.LJFF;
    }

    public final List<C20646215jt> LIZIZ() {
        return this.LJIJJ;
    }

    public final PoiDistanceModel LIZJ() {
        return this.LIZJ;
    }

    public final Boolean LIZLLL() {
        return this.LJII;
    }

    public final JsonObject LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final List<AlbumTabListModel> LJI() {
        return this.LJIIZILJ;
    }

    public final Boolean LJII() {
        return this.LJIILLIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJIILL;
    }

    public final Integer LJIIIZ() {
        return this.LJIJ;
    }

    public final Boolean LJIIJ() {
        return this.LJIILJJIL;
    }

    public final Boolean LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIIL() {
        return this.LIZIZ;
    }

    public final Boolean LJIILIIL() {
        return this.LJIIIZ;
    }

    public final Boolean LJIILJJIL() {
        return this.LJIIJ;
    }

    public final Integer LJIILL() {
        return this.LJI;
    }

    public final int LJIILLIIL() {
        return this.LIZ;
    }

    public final boolean LJIIZILJ() {
        return this.LJIJI;
    }

    public C165J() {
        this(0, true, null, null, null, null, null, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, UGCMonitor.TYPE_PHOTO, Boolean.FALSE, "0", Boolean.TRUE, null, 0, false, null);
    }

    public C165J(int i, boolean z, PoiDistanceModel poiDistanceModel, String str, JsonObject jsonObject, JsonObject jsonObject2, Integer num, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, String str2, Boolean bool7, String str3, Boolean bool8, List<AlbumTabListModel> list, Integer num2, boolean z2, List<C20646215jt> list2) {
        this.LIZ = i;
        this.LIZIZ = z;
        this.LIZJ = poiDistanceModel;
        this.LIZLLL = str;
        this.LJ = jsonObject;
        this.LJFF = jsonObject2;
        this.LJI = num;
        this.LJII = bool;
        this.LJIIIIZZ = bool2;
        this.LJIIIZ = bool3;
        this.LJIIJ = bool4;
        this.LJIIJJI = bool5;
        this.LJIIL = bool6;
        this.LJIILIIL = str2;
        this.LJIILJJIL = bool7;
        this.LJIILL = str3;
        this.LJIILLIIL = bool8;
        this.LJIIZILJ = list;
        this.LJIJ = num2;
        this.LJIJI = z2;
        this.LJIJJ = list2;
    }
}
