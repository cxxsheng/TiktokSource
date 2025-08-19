package com.bytedance.android.ad.rewarded.settings;

import X.C19910612oX;
import X.C2005107mY;
import X.C2024407pf;
import X.C2060707vW;
import X.C21455518r8;
import X.C408730Ftc;
import X.C779570UbI;
import com.google.gson.annotations.SerializedName;
import com.ss.android.excitingvideo.view.LoadingDialogStyle;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes40.dex */
public final class BDARSettingsModel {

    @SerializedName("gecko_config")
    public final C2060707vW LIZ;

    @SerializedName("player_config")
    public final PlayerConfig LIZIZ;

    @SerializedName("scene_player_config")
    public final Map<String, PlayerConfig> LIZJ;

    @SerializedName("report_origin")
    public final String LIZLLL;

    @SerializedName("report_web_url")
    public final String LJ;

    @SerializedName("dislike_web_url")
    public final String LJFF;

    @SerializedName("report_lynx_scheme")
    public final String LJI;

    @SerializedName("enable_client_extra_params")
    public final boolean LJII;

    @SerializedName("enable_report_wifi_info")
    public final boolean LJIIIIZZ;

    @SerializedName("enable_default_state_view")
    public final boolean LJIIIZ;

    @SerializedName("enable_pack_template_data_cache")
    public final boolean LJIIJ;

    @SerializedName("enable_finish_restore_activity")
    public final boolean LJIIJJI;

    @SerializedName("enable_finish_restore_draw_activity")
    public final boolean LJIIL;

    @SerializedName("enable_ad_sdk_runtime")
    public final boolean LJIILIIL;

    @SerializedName("enable_upload_ad_response_to_slardar")
    public final boolean LJIILJJIL;

    @SerializedName("next_reward_pty_business_name")
    public final String LJIILL;

    @SerializedName("enable_inner_downloader")
    public final boolean LJIILLIIL;

    @SerializedName("enable_activity_lifecycle_session")
    public final boolean LJIIZILJ;

    @SerializedName("switch_to_runtime_video")
    public final boolean LJIJ;

    @SerializedName("enable_ahead_video_preload")
    public final boolean LJIJI;

    @SerializedName("switch_to_runtime_gecko")
    public final boolean LJIJJ;

    @SerializedName("request_loading_config")
    public final C2005107mY LJIJJLI;

    @SerializedName("enable_add_douyin_account_status")
    public final boolean LJIL;

    @SerializedName("migrate_sif_config")
    public final MigrateSifConfig LJJ;

    @SerializedName("enable_screen_shot_monitor")
    public final boolean LJJI;

    @SerializedName("enable_append_anti_cheat_params")
    public final boolean LJJIFFI;

    @SerializedName("enable_fix_preload_resource")
    public final boolean LJJII;

    @SerializedName("font_config")
    public final C408730Ftc LJJIII;

    @SerializedName("insert_screen_ad_config")
    public final C2024407pf LJJIIJ;

    @SerializedName("enable_thread_opt")
    public final boolean LJJIIJZLJL;

    @SerializedName("jsbridge_thread_opt_black_list")
    public final List<String> LJJIIZ;

    @SerializedName("enable_readable_map_opt")
    public final boolean LJJIIZI;

    @SerializedName("enable_ahead_ad_preload")
    public final boolean LJJIJ;

    @SerializedName("enable_release_on_close")
    public final boolean LJJIJIIJI;

    @SerializedName("keep_screen_on_config")
    public final C779570UbI LJJIJIIJIL;

    @SerializedName("reward_ad_shake_config")
    public final C19910612oX LJJIJIL;

    @SerializedName("type_ad_cache_duration")
    public final Map<String, Long> LJJIJL;

    @SerializedName("common_ad_cache_duration")
    public final Long LJJIJLIJ;

    @SerializedName("preload_live_preview_stream_type")
    public final int LJJIL;

    @SerializedName("use_new_ad_view_lifecycle")
    public final boolean LJJIZ;

    @SerializedName("duplicate_preload_request_error")
    public final boolean LJJJ;

    @SerializedName("draw_config")
    public final C21455518r8 LJJJI;

    @SerializedName("disable_promise_jsb")
    public final int disablePromiseJSB;

    @SerializedName("enable_force_animax")
    public final boolean enableForceAnimaX;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BDARSettingsModel)) {
            return false;
        }
        BDARSettingsModel bDARSettingsModel = (BDARSettingsModel) obj;
        return Intrinsics.areEqual(this.LIZ, bDARSettingsModel.LIZ) && Intrinsics.areEqual(this.LIZIZ, bDARSettingsModel.LIZIZ) && Intrinsics.areEqual(this.LIZJ, bDARSettingsModel.LIZJ) && Intrinsics.areEqual(this.LIZLLL, bDARSettingsModel.LIZLLL) && Intrinsics.areEqual(this.LJ, bDARSettingsModel.LJ) && Intrinsics.areEqual(this.LJFF, bDARSettingsModel.LJFF) && Intrinsics.areEqual(this.LJI, bDARSettingsModel.LJI) && this.LJII == bDARSettingsModel.LJII && this.LJIIIIZZ == bDARSettingsModel.LJIIIIZZ && this.LJIIIZ == bDARSettingsModel.LJIIIZ && this.LJIIJ == bDARSettingsModel.LJIIJ && this.LJIIJJI == bDARSettingsModel.LJIIJJI && this.LJIIL == bDARSettingsModel.LJIIL && this.LJIILIIL == bDARSettingsModel.LJIILIIL && this.LJIILJJIL == bDARSettingsModel.LJIILJJIL && Intrinsics.areEqual(this.LJIILL, bDARSettingsModel.LJIILL) && this.LJIILLIIL == bDARSettingsModel.LJIILLIIL && this.LJIIZILJ == bDARSettingsModel.LJIIZILJ && this.LJIJ == bDARSettingsModel.LJIJ && this.LJIJI == bDARSettingsModel.LJIJI && this.LJIJJ == bDARSettingsModel.LJIJJ && Intrinsics.areEqual(this.LJIJJLI, bDARSettingsModel.LJIJJLI) && this.LJIL == bDARSettingsModel.LJIL && Intrinsics.areEqual(this.LJJ, bDARSettingsModel.LJJ) && this.LJJI == bDARSettingsModel.LJJI && this.LJJIFFI == bDARSettingsModel.LJJIFFI && this.LJJII == bDARSettingsModel.LJJII && Intrinsics.areEqual(this.LJJIII, bDARSettingsModel.LJJIII) && Intrinsics.areEqual(this.LJJIIJ, bDARSettingsModel.LJJIIJ) && this.LJJIIJZLJL == bDARSettingsModel.LJJIIJZLJL && Intrinsics.areEqual(this.LJJIIZ, bDARSettingsModel.LJJIIZ) && this.LJJIIZI == bDARSettingsModel.LJJIIZI && this.LJJIJ == bDARSettingsModel.LJJIJ && this.LJJIJIIJI == bDARSettingsModel.LJJIJIIJI && Intrinsics.areEqual(this.LJJIJIIJIL, bDARSettingsModel.LJJIJIIJIL) && this.disablePromiseJSB == bDARSettingsModel.disablePromiseJSB && Intrinsics.areEqual(this.LJJIJIL, bDARSettingsModel.LJJIJIL) && Intrinsics.areEqual(this.LJJIJL, bDARSettingsModel.LJJIJL) && Intrinsics.areEqual(this.LJJIJLIJ, bDARSettingsModel.LJJIJLIJ) && this.LJJIL == bDARSettingsModel.LJJIL && this.enableForceAnimaX == bDARSettingsModel.enableForceAnimaX && this.LJJIZ == bDARSettingsModel.LJJIZ && this.LJJJ == bDARSettingsModel.LJJJ && Intrinsics.areEqual(this.LJJJI, bDARSettingsModel.LJJJI);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final int hashCode() {
        C2060707vW c2060707vW = this.LIZ;
        int iHashCode = (c2060707vW == null ? 0 : c2060707vW.hashCode()) * 31;
        PlayerConfig playerConfig = this.LIZIZ;
        int iHashCode2 = (iHashCode + (playerConfig == null ? 0 : playerConfig.hashCode())) * 31;
        Map<String, PlayerConfig> map = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        boolean z = this.LJII;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        int i2 = (iHashCode7 + i) * 31;
        boolean z2 = this.LJIIIIZZ;
        int i3 = z2;
        if (z2 != 0) {
            i3 = 1;
        }
        int i4 = (i2 + i3) * 31;
        boolean z3 = this.LJIIIZ;
        int i5 = z3;
        if (z3 != 0) {
            i5 = 1;
        }
        int i6 = (i4 + i5) * 31;
        boolean z4 = this.LJIIJ;
        int i7 = z4;
        if (z4 != 0) {
            i7 = 1;
        }
        int i8 = (i6 + i7) * 31;
        boolean z5 = this.LJIIJJI;
        int i9 = z5;
        if (z5 != 0) {
            i9 = 1;
        }
        int i10 = (i8 + i9) * 31;
        boolean z6 = this.LJIIL;
        int i11 = z6;
        if (z6 != 0) {
            i11 = 1;
        }
        int i12 = (i10 + i11) * 31;
        boolean z7 = this.LJIILIIL;
        int i13 = z7;
        if (z7 != 0) {
            i13 = 1;
        }
        int i14 = (i12 + i13) * 31;
        boolean z8 = this.LJIILJJIL;
        int i15 = z8;
        if (z8 != 0) {
            i15 = 1;
        }
        int i16 = (i14 + i15) * 31;
        String str5 = this.LJIILL;
        int iHashCode8 = (i16 + (str5 == null ? 0 : str5.hashCode())) * 31;
        boolean z9 = this.LJIILLIIL;
        int i17 = z9;
        if (z9 != 0) {
            i17 = 1;
        }
        int i18 = (iHashCode8 + i17) * 31;
        boolean z10 = this.LJIIZILJ;
        int i19 = z10;
        if (z10 != 0) {
            i19 = 1;
        }
        int i20 = (i18 + i19) * 31;
        boolean z11 = this.LJIJ;
        int i21 = z11;
        if (z11 != 0) {
            i21 = 1;
        }
        int i22 = (i20 + i21) * 31;
        boolean z12 = this.LJIJI;
        int i23 = z12;
        if (z12 != 0) {
            i23 = 1;
        }
        int i24 = (i22 + i23) * 31;
        boolean z13 = this.LJIJJ;
        int i25 = z13;
        if (z13 != 0) {
            i25 = 1;
        }
        int i26 = (i24 + i25) * 31;
        C2005107mY c2005107mY = this.LJIJJLI;
        int iHashCode9 = (i26 + (c2005107mY == null ? 0 : c2005107mY.hashCode())) * 31;
        boolean z14 = this.LJIL;
        int i27 = z14;
        if (z14 != 0) {
            i27 = 1;
        }
        int i28 = (iHashCode9 + i27) * 31;
        MigrateSifConfig migrateSifConfig = this.LJJ;
        int iHashCode10 = (i28 + (migrateSifConfig == null ? 0 : migrateSifConfig.hashCode())) * 31;
        boolean z15 = this.LJJI;
        int i29 = z15;
        if (z15 != 0) {
            i29 = 1;
        }
        int i30 = (iHashCode10 + i29) * 31;
        boolean z16 = this.LJJIFFI;
        int i31 = z16;
        if (z16 != 0) {
            i31 = 1;
        }
        int i32 = (i30 + i31) * 31;
        boolean z17 = this.LJJII;
        int i33 = z17;
        if (z17 != 0) {
            i33 = 1;
        }
        int i34 = (i32 + i33) * 31;
        C408730Ftc c408730Ftc = this.LJJIII;
        int iHashCode11 = (i34 + (c408730Ftc == null ? 0 : c408730Ftc.hashCode())) * 31;
        C2024407pf c2024407pf = this.LJJIIJ;
        int iHashCode12 = (iHashCode11 + (c2024407pf == null ? 0 : c2024407pf.hashCode())) * 31;
        boolean z18 = this.LJJIIJZLJL;
        int i35 = z18;
        if (z18 != 0) {
            i35 = 1;
        }
        int i36 = (iHashCode12 + i35) * 31;
        List<String> list = this.LJJIIZ;
        int iHashCode13 = (i36 + (list == null ? 0 : list.hashCode())) * 31;
        boolean z19 = this.LJJIIZI;
        int i37 = z19;
        if (z19 != 0) {
            i37 = 1;
        }
        int i38 = (iHashCode13 + i37) * 31;
        boolean z20 = this.LJJIJ;
        int i39 = z20;
        if (z20 != 0) {
            i39 = 1;
        }
        int i40 = (i38 + i39) * 31;
        boolean z21 = this.LJJIJIIJI;
        int i41 = z21;
        if (z21 != 0) {
            i41 = 1;
        }
        int i42 = (i40 + i41) * 31;
        C779570UbI c779570UbI = this.LJJIJIIJIL;
        int iHashCode14 = (((i42 + (c779570UbI == null ? 0 : c779570UbI.hashCode())) * 31) + this.disablePromiseJSB) * 31;
        C19910612oX c19910612oX = this.LJJIJIL;
        int iHashCode15 = (iHashCode14 + (c19910612oX == null ? 0 : c19910612oX.hashCode())) * 31;
        Map<String, Long> map2 = this.LJJIJL;
        int iHashCode16 = (iHashCode15 + (map2 == null ? 0 : map2.hashCode())) * 31;
        Long l = this.LJJIJLIJ;
        int iHashCode17 = (((iHashCode16 + (l != null ? l.hashCode() : 0)) * 31) + this.LJJIL) * 31;
        boolean z22 = this.enableForceAnimaX;
        int i43 = z22;
        if (z22 != 0) {
            i43 = 1;
        }
        int i44 = (iHashCode17 + i43) * 31;
        boolean z23 = this.LJJIZ;
        int i45 = z23;
        if (z23 != 0) {
            i45 = 1;
        }
        return ((((i44 + i45) * 31) + (this.LJJJ ? 1 : 0)) * 31) + this.LJJJI.hashCode();
    }

    public final String toString() {
        return "BDARSettingsModel(geckoConfig=" + this.LIZ + ", playerConfig=" + this.LIZIZ + ", scenePlayerConfigs=" + this.LIZJ + ", reportOrigin=" + this.LIZLLL + ", reportWebUrl=" + this.LJ + ", dislikeWebUrl=" + this.LJFF + ", reportLynxScheme=" + this.LJI + ", enableClientExtraParams=" + this.LJII + ", enableReportWifiInfo=" + this.LJIIIIZZ + ", enableDefaultStateView=" + this.LJIIIZ + ", enablePackTemplateDataCache=" + this.LJIIJ + ", enableFinishRestoreActivity=" + this.LJIIJJI + ", enableFinishRestoreDrawActivity=" + this.LJIIL + ", enableAdSdkRuntime=" + this.LJIILIIL + ", enableUploadAdResponseToSlardar=" + this.LJIILJJIL + ", nextRewardPTYBusinessName=" + this.LJIILL + ", enableInnerDownloader=" + this.LJIILLIIL + ", enableActivityLifecycleSession=" + this.LJIIZILJ + ", switchToRuntimeVideo=" + this.LJIJ + ", enableAheadVideoPreload=" + this.LJIJI + ", switchToRuntimeGecko=" + this.LJIJJ + ", loadingConfig=" + this.LJIJJLI + ", enableAddDouyinAccountStatus=" + this.LJIL + ", migrateSifCong=" + this.LJJ + ", enableScreenShotMonitor=" + this.LJJI + ", enableAppendAntiCheatParams=" + this.LJJIFFI + ", enableFixPreloadResource=" + this.LJJII + ", fontConfig=" + this.LJJIII + ", interstitialAdConfig=" + this.LJJIIJ + ", enableThreadOpt=" + this.LJJIIJZLJL + ", jsBridgeThreadOptBlackList=" + this.LJJIIZ + ", enableReadableMapOpt=" + this.LJJIIZI + ", enableAheadAdPreload=" + this.LJJIJ + ", enableReleaseOnClose=" + this.LJJIJIIJI + ", keepScreenOnConfig=" + this.LJJIJIIJIL + ", disablePromiseJSB=" + this.disablePromiseJSB + ", rewardAdShakeConfig=" + this.LJJIJIL + ", typeAdCacheDuration=" + this.LJJIJL + ", commonAdCacheDuration=" + this.LJJIJLIJ + ", preloadLivePreviewStreamType=" + this.LJJIL + ", enableForceAnimaX=" + this.enableForceAnimaX + ", useNewAdViewLifecycle=" + this.LJJIZ + ", duplicatePreloadReqError=" + this.LJJJ + ", drawConfig=" + this.LJJJI + ')';
    }

    public final Long LIZ() {
        return this.LJJIJLIJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final C21455518r8 LIZJ() {
        return this.LJJJI;
    }

    public final boolean LIZLLL() {
        return this.LJJJ;
    }

    public final boolean LJ() {
        return this.LJIIZILJ;
    }

    public final boolean LJFF() {
        return this.LJIILIIL;
    }

    public final boolean LJI() {
        return this.LJIL;
    }

    public final boolean LJII() {
        return this.LJJIJ;
    }

    public final boolean LJIIIIZZ() {
        return this.LJIJI;
    }

    public final boolean LJIIIZ() {
        return this.LJJIFFI;
    }

    public final boolean LJIIJ() {
        return this.LJII;
    }

    public final boolean LJIIJJI() {
        return this.LJIIIZ;
    }

    public final boolean LJIIL() {
        return this.LJIIJJI;
    }

    public final boolean LJIILIIL() {
        return this.LJIIL;
    }

    public final boolean LJIILJJIL() {
        return this.LJIILLIIL;
    }

    public final boolean LJIILL() {
        return this.LJIIJ;
    }

    public final boolean LJIILLIIL() {
        return this.LJJIJIIJI;
    }

    public final boolean LJIIZILJ() {
        return this.LJIIIIZZ;
    }

    public final boolean LJIJ() {
        return this.LJJI;
    }

    public final boolean LJIJI() {
        return this.LJJIIJZLJL;
    }

    public final boolean LJIJJ() {
        return this.LJIILJJIL;
    }

    public final C408730Ftc LJIJJLI() {
        return this.LJJIII;
    }

    public final C2060707vW LJIL() {
        return this.LIZ;
    }

    public final C2024407pf LJJ() {
        return this.LJJIIJ;
    }

    public final C779570UbI LJJI() {
        return this.LJJIJIIJIL;
    }

    public final C2005107mY LJJIFFI() {
        return this.LJIJJLI;
    }

    public final String LJJII() {
        return this.LJIILL;
    }

    public final int LJJIII() {
        return this.LJJIL;
    }

    public final String LJJIIJ() {
        return this.LJI;
    }

    public final String LJJIIJZLJL() {
        return this.LIZLLL;
    }

    public final String LJJIIZ() {
        return this.LJ;
    }

    public final C19910612oX LJJIIZI() {
        return this.LJJIJIL;
    }

    public final Map<String, PlayerConfig> LJJIJ() {
        return this.LIZJ;
    }

    public final boolean LJJIJIIJI() {
        return this.LJIJJ;
    }

    public final boolean LJJIJIIJIL() {
        return this.LJIJ;
    }

    public final Map<String, Long> LJJIJIL() {
        return this.LJJIJL;
    }

    public final boolean LJJIJL() {
        return this.LJJIZ;
    }

    public final int getDisablePromiseJSB() {
        return this.disablePromiseJSB;
    }

    public final boolean getEnableForceAnimaX() {
        return this.enableForceAnimaX;
    }

    public final boolean getEnableReadableMapOpt() {
        return this.LJJIIZI;
    }

    public final List<String> getJsBridgeThreadOptBlackList() {
        return this.LJJIIZ;
    }

    public final MigrateSifConfig getMigrateSifCong() {
        return this.LJJ;
    }

    public final PlayerConfig getPlayerConfig() {
        return this.LIZIZ;
    }

    public BDARSettingsModel() {
        this(null, null, null, null, null, null, null, true, false, false, false, true, true, false, true, null, false, true, false, false, false, null, false, null, false, false, false, null, null, false, null, false, false, false, null, 0, null, null, null, 0, false, true, false, new C21455518r8(3, 20, 4, 4, true, 2, LoadingDialogStyle.NO_LOADING.getStyle()));
    }

    public BDARSettingsModel(C2060707vW c2060707vW, PlayerConfig playerConfig, Map<String, PlayerConfig> map, String str, String str2, String str3, String str4, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, String str5, boolean z9, boolean z10, boolean z11, boolean z12, boolean z13, C2005107mY c2005107mY, boolean z14, MigrateSifConfig migrateSifConfig, boolean z15, boolean z16, boolean z17, C408730Ftc c408730Ftc, C2024407pf c2024407pf, boolean z18, List<String> list, boolean z19, boolean z20, boolean z21, C779570UbI c779570UbI, int i, C19910612oX c19910612oX, Map<String, Long> map2, Long l, int i2, boolean z22, boolean z23, boolean z24, C21455518r8 drawConfig) {
        Intrinsics.checkNotNullParameter(drawConfig, "drawConfig");
        this.LIZ = c2060707vW;
        this.LIZIZ = playerConfig;
        this.LIZJ = map;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = z;
        this.LJIIIIZZ = z2;
        this.LJIIIZ = z3;
        this.LJIIJ = z4;
        this.LJIIJJI = z5;
        this.LJIIL = z6;
        this.LJIILIIL = z7;
        this.LJIILJJIL = z8;
        this.LJIILL = str5;
        this.LJIILLIIL = z9;
        this.LJIIZILJ = z10;
        this.LJIJ = z11;
        this.LJIJI = z12;
        this.LJIJJ = z13;
        this.LJIJJLI = c2005107mY;
        this.LJIL = z14;
        this.LJJ = migrateSifConfig;
        this.LJJI = z15;
        this.LJJIFFI = z16;
        this.LJJII = z17;
        this.LJJIII = c408730Ftc;
        this.LJJIIJ = c2024407pf;
        this.LJJIIJZLJL = z18;
        this.LJJIIZ = list;
        this.LJJIIZI = z19;
        this.LJJIJ = z20;
        this.LJJIJIIJI = z21;
        this.LJJIJIIJIL = c779570UbI;
        this.disablePromiseJSB = i;
        this.LJJIJIL = c19910612oX;
        this.LJJIJL = map2;
        this.LJJIJLIJ = l;
        this.LJJIL = i2;
        this.enableForceAnimaX = z22;
        this.LJJIZ = z23;
        this.LJJJ = z24;
        this.LJJJI = drawConfig;
    }
}
