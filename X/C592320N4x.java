package X;

import com.bytedance.android.shopping.api.mall.IECMallGeckoService;
import com.bytedance.geckox.GeckoGlobalConfig;
import com.bytedance.geckox.GeckoGlobalManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ECMallGeckoService;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C592320N4x {

    @SerializedName("mall_second_floor_low_device_image_size_limit")
    public final int LIZ;

    @SerializedName("mall_second_floor_cache_expiration_time")
    public final long LIZIZ;

    @SerializedName("mall_second_floor_low_device_score")
    public final float LIZJ;

    @SerializedName("mall_second_floor_show_guide_times_limit")
    public final int LIZLLL;

    @SerializedName("mall_second_floor_B_distance")
    public final double LJ;

    @SerializedName("mall_second_floor_B_damp")
    public final float LJFF;

    @SerializedName("mall_homepage_live_card_observe_tab_change")
    public final boolean LJI;

    @SerializedName("mall_homepage_video_card_enter_detail_continue_play_mob")
    public final boolean LJII;

    @SerializedName("native_mall_bundle_config_url")
    public final String LJIIIIZZ;

    @SerializedName("native_mall_bundle_config_url_ppe")
    public final String LJIIIZ;

    @SerializedName("native_mall_page_card_schema")
    public final String LJIIJ;

    @SerializedName("native_mall_page_card_schema_ppe")
    public final String LJIIJJI;

    @SerializedName("native_mall_page_card_dynamic_param_timeout")
    public final Long LJIIL;

    @SerializedName("native_mall_loadmore_rangesize")
    public final Integer LJIILIIL;

    @SerializedName("native_mall_video_card_smooth_enter")
    public final Boolean LJIILJJIL;

    @SerializedName("mall_opt_continue_play_live")
    public final Boolean LJIILL;

    @SerializedName("mall_enable_report_slardar")
    public final Integer LJIILLIIL;

    @SerializedName("mall_enable_engine_parent_control")
    public final boolean LJIIZILJ;

    @SerializedName("native_mall_last_action_len")
    public final Integer LJIJ;

    @SerializedName("mallScrollTimeInterval")
    public final int LJIJI;

    @SerializedName("mall_open_video_guide_tomall")
    public final boolean LJIJJ;

    @SerializedName("mall_update_suggest_world_by_lynx_card")
    public final Boolean LJIJJLI;

    @SerializedName("native_mall_remove_storage_keys")
    public final Map<String, Long> LJIL;

    @SerializedName("mall_fps_monitor_after_first_screen")
    public final boolean LJJ;

    @SerializedName("dismiss_popup_when_leave_mall")
    public final boolean LJJI;

    @SerializedName("mall_use_lynx_back_top")
    public final Boolean LJJIFFI;

    @SerializedName("mall_main_popup_preconnect_url_list")
    public final List<String> LJJII;

    @SerializedName("dance_capture_host_list")
    public final List<String> LJJIII;

    @SerializedName("dance_capture_biz_tag_list")
    public final List<String> LJJIIJ;
    public String LJJIIJZLJL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C592320N4x)) {
            return false;
        }
        C592320N4x c592320N4x = (C592320N4x) obj;
        return this.LIZ == c592320N4x.LIZ && this.LIZIZ == c592320N4x.LIZIZ && Float.compare(this.LIZJ, c592320N4x.LIZJ) == 0 && this.LIZLLL == c592320N4x.LIZLLL && Double.compare(this.LJ, c592320N4x.LJ) == 0 && Float.compare(this.LJFF, c592320N4x.LJFF) == 0 && this.LJI == c592320N4x.LJI && this.LJII == c592320N4x.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c592320N4x.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c592320N4x.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c592320N4x.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c592320N4x.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c592320N4x.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c592320N4x.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c592320N4x.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c592320N4x.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c592320N4x.LJIILLIIL) && this.LJIIZILJ == c592320N4x.LJIIZILJ && Intrinsics.areEqual(this.LJIJ, c592320N4x.LJIJ) && this.LJIJI == c592320N4x.LJIJI && this.LJIJJ == c592320N4x.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, c592320N4x.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c592320N4x.LJIL) && this.LJJ == c592320N4x.LJJ && this.LJJI == c592320N4x.LJJI && Intrinsics.areEqual(this.LJJIFFI, c592320N4x.LJJIFFI) && Intrinsics.areEqual(this.LJJII, c592320N4x.LJJII) && Intrinsics.areEqual(this.LJJIII, c592320N4x.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, c592320N4x.LJJIIJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int iFloatToIntBits = (((((i + ((int) (j ^ (j >>> 32)))) * 31) + Float.floatToIntBits(this.LIZJ)) * 31) + this.LIZLLL) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJ);
        int iFloatToIntBits2 = (((((((iFloatToIntBits + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + Float.floatToIntBits(this.LJFF)) * 31) + (this.LJI ? 1231 : 1237)) * 31) + (this.LJII ? 1231 : 1237)) * 31;
        String str = this.LJIIIIZZ;
        int iHashCode = (iFloatToIntBits2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIIIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIJJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Long l = this.LJIIL;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num = this.LJIILIIL;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool = this.LJIILJJIL;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LJIILL;
        int iHashCode8 = (iHashCode7 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num2 = this.LJIILLIIL;
        int iHashCode9 = (((iHashCode8 + (num2 == null ? 0 : num2.hashCode())) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31;
        Integer num3 = this.LJIJ;
        int iHashCode10 = (((((iHashCode9 + (num3 == null ? 0 : num3.hashCode())) * 31) + this.LJIJI) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31;
        Boolean bool3 = this.LJIJJLI;
        int iHashCode11 = (iHashCode10 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Map<String, Long> map = this.LJIL;
        int iHashCode12 = (((((iHashCode11 + (map == null ? 0 : map.hashCode())) * 31) + (this.LJJ ? 1231 : 1237)) * 31) + (this.LJJI ? 1231 : 1237)) * 31;
        Boolean bool4 = this.LJJIFFI;
        int iHashCode13 = (iHashCode12 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        List<String> list = this.LJJII;
        int iHashCode14 = (iHashCode13 + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LJJIII;
        int iHashCode15 = (iHashCode14 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LJJIIJ;
        return iHashCode15 + (list3 != null ? list3.hashCode() : 0);
    }

    public final String toString() {
        return "MallMainConfig(mallSecondFloorLowDeviceImageSizeLimit=" + this.LIZ + ", mallSecondFloorCacheExpiationTime=" + this.LIZIZ + ", mallSecondFloorLowDeviceScore=" + this.LIZJ + ", mallSecondFloorShowGuideTimesLimit=" + this.LIZLLL + ", mallSecondFloorBDistance=" + this.LJ + ", mallSecondFloorBDamp=" + this.LJFF + ", mallHomepageLiveCardObserveTabChange=" + this.LJI + ", mallHomepageVideoCardEnterDetailContinuePlayMob=" + this.LJII + ", bundleConfigUrl=" + this.LJIIIIZZ + ", bundleConfigUrlPpe=" + this.LJIIIZ + ", pageCardSchema=" + this.LJIIJ + ", pageCardSchemaPpe=" + this.LJIIJJI + ", pageCardDynamicParamTimeout=" + this.LJIIL + ", loadMoreRangeSize=" + this.LJIILIIL + ", videoSmoothEnter=" + this.LJIILJJIL + ", liveSmoothEnter=" + this.LJIILL + ", reportSlardar=" + this.LJIILLIIL + ", enableEngineParentControl=" + this.LJIIZILJ + ", nativeMallLastActionLen=" + this.LJIJ + ", mallScrollTimeInterval=" + this.LJIJI + ", openVideoGuideToMall=" + this.LJIJJ + ", mallUpdateSuggestWorldByLynxCard=" + this.LJIJJLI + ", naMallRemoveStorageKeys=" + this.LJIL + ", mallFPSMonitorAfterFirstScreen=" + this.LJJ + ", dismiss_popup_when_leave_mall=" + this.LJJI + ", mallUseLynxBackTop=" + this.LJJIFFI + ", popupPreconnectList=" + this.LJJII + ", danceCaptureHostList=" + this.LJJIII + ", danceCaptureBizTagList=" + this.LJJIIJ + ')';
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final boolean LIZJ() {
        return this.LJIIZILJ;
    }

    public final Boolean LIZLLL() {
        return this.LJIILL;
    }

    public final Integer LJ() {
        return this.LJIILIIL;
    }

    public final boolean LJFF() {
        return this.LJJ;
    }

    public final boolean LJI() {
        return this.LJI;
    }

    public final boolean LJII() {
        return this.LJII;
    }

    public final int LJIIIIZZ() {
        return this.LJIJI;
    }

    public final Boolean LJIIIZ() {
        return this.LJIJJLI;
    }

    public final Boolean LJIIJ() {
        return this.LJJIFFI;
    }

    public final Integer LJIIJJI() {
        return this.LJIJ;
    }

    public final boolean LJIIL() {
        return this.LJIJJ;
    }

    public final Long LJIILIIL() {
        return this.LJIIL;
    }

    public final List<String> LJIILL() {
        return this.LJJII;
    }

    public final Integer LJIILLIIL() {
        return this.LJIILLIIL;
    }

    public final Boolean LJIIZILJ() {
        return this.LJIILJJIL;
    }

    public final String LIZ() {
        String str;
        String str2 = this.LJJIIJZLJL;
        if (str2 != null && str2.length() != 0) {
            return this.LJJIIJZLJL;
        }
        IECMallGeckoService iECMallGeckoServiceLIZJ = ECMallGeckoService.LIZJ();
        if ((iECMallGeckoServiceLIZJ != null && iECMallGeckoServiceLIZJ.LIZ()) || GeckoGlobalManager.inst().getGlobalConfig().getEnv() == GeckoGlobalConfig.ENVType.PROD) {
            str = this.LJIIIIZZ;
        } else {
            str = this.LJIIIZ;
        }
        this.LJJIIJZLJL = str;
        return str;
    }

    public final String LJIILJJIL() {
        IECMallGeckoService iECMallGeckoServiceLIZJ = ECMallGeckoService.LIZJ();
        if ((iECMallGeckoServiceLIZJ != null && iECMallGeckoServiceLIZJ.LIZ()) || GeckoGlobalManager.inst().getGlobalConfig().getEnv() == GeckoGlobalConfig.ENVType.PROD) {
            return this.LJIIJ;
        }
        return this.LJIIJJI;
    }

    public C592320N4x() {
        this(10485760, 86400L, 6.5f, 1, 160.0d, 0.42f, true, true, null, null, null, null, 200L, null, Boolean.TRUE, Boolean.TRUE, 0, true, 0, 150, false, Boolean.FALSE, null, false, false, null, null, null, null);
    }

    public C592320N4x(int i, long j, float f, int i2, double d, float f2, boolean z, boolean z2, String str, String str2, String str3, String str4, Long l, Integer num, Boolean bool, Boolean bool2, Integer num2, boolean z3, Integer num3, int i3, boolean z4, Boolean bool3, Map<String, Long> map, boolean z5, boolean z6, Boolean bool4, List<String> list, List<String> list2, List<String> list3) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = f;
        this.LIZLLL = i2;
        this.LJ = d;
        this.LJFF = f2;
        this.LJI = z;
        this.LJII = z2;
        this.LJIIIIZZ = str;
        this.LJIIIZ = str2;
        this.LJIIJ = str3;
        this.LJIIJJI = str4;
        this.LJIIL = l;
        this.LJIILIIL = num;
        this.LJIILJJIL = bool;
        this.LJIILL = bool2;
        this.LJIILLIIL = num2;
        this.LJIIZILJ = z3;
        this.LJIJ = num3;
        this.LJIJI = i3;
        this.LJIJJ = z4;
        this.LJIJJLI = bool3;
        this.LJIL = map;
        this.LJJ = z5;
        this.LJJI = z6;
        this.LJJIFFI = bool4;
        this.LJJII = list;
        this.LJJIII = list2;
        this.LJJIIJ = list3;
    }
}
