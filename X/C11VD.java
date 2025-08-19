package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11VD, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11VD {

    @SerializedName("air_compress_game_id_list")
    public final List<String> LIZ;

    @SerializedName("air_compress_game_white_list_enable")
    public final boolean LIZIZ;

    @SerializedName("air_compress_black_game_id_list")
    public final List<String> LIZJ;

    @SerializedName("is_handle_air_compress_first")
    public final boolean LIZLLL;

    @SerializedName("ac_check_sum_enable")
    public final Boolean LJ;

    @SerializedName("ac_device_score")
    public final Float LJFF;

    @SerializedName("ac_ab_test_switch")
    public final Boolean LJI;

    @SerializedName("ac_plugin_init_retry_cnt")
    public final Integer LJII;

    @SerializedName("ac_plugin_init_switch")
    public final Boolean LJIIIIZZ;

    @SerializedName("install_app_restore_switch")
    public final Boolean LJIIIZ;

    @SerializedName("control_group_url_switch")
    public final Boolean LJIIJ;

    @SerializedName("checksum_tracking_switch")
    public final Boolean LJIIJJI;

    @SerializedName("restore_timeout")
    public final Long LJIIL;

    @SerializedName("restore_fail_retry_cnt")
    public final Integer LJIILIIL;

    @SerializedName("ac_white_list")
    public final List<C19548011Tf> LJIILJJIL;

    @SerializedName("ac_black_list")
    public final List<C19548011Tf> LJIILL;

    @SerializedName("ac_white_black_switch")
    public final Boolean LJIILLIIL;

    @SerializedName("ac_get_package_info_switch")
    public final Boolean LJIIZILJ;

    @SerializedName("ac_fd_check_interval")
    public final Integer LJIJ;

    @SerializedName("ac_max_fd_check_count")
    public final Integer LJIJI;

    @SerializedName("ac_delete_target_apk")
    public final Boolean LJIJJ;

    @SerializedName("ac_temp_suffix")
    public final String LJIJJLI;

    @SerializedName("ac_replace_suffix")
    public final String LJIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C11VD)) {
            return false;
        }
        C11VD c11vd = (C11VD) obj;
        return Intrinsics.areEqual(this.LIZ, c11vd.LIZ) && this.LIZIZ == c11vd.LIZIZ && Intrinsics.areEqual(this.LIZJ, c11vd.LIZJ) && this.LIZLLL == c11vd.LIZLLL && Intrinsics.areEqual(this.LJ, c11vd.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c11vd.LJFF) && Intrinsics.areEqual(this.LJI, c11vd.LJI) && Intrinsics.areEqual(this.LJII, c11vd.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c11vd.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c11vd.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c11vd.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c11vd.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c11vd.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c11vd.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c11vd.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c11vd.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c11vd.LJIILLIIL) && Intrinsics.areEqual(this.LJIIZILJ, c11vd.LJIIZILJ) && Intrinsics.areEqual(this.LJIJ, c11vd.LJIJ) && Intrinsics.areEqual(this.LJIJI, c11vd.LJIJI) && Intrinsics.areEqual(this.LJIJJ, c11vd.LJIJJ) && Intrinsics.areEqual(this.LJIJJLI, c11vd.LJIJJLI) && Intrinsics.areEqual(this.LJIL, c11vd.LJIL);
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode2 = (((iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Boolean bool = this.LJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        Float f = this.LJFF;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Integer num = this.LJII;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Boolean bool3 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIIJJI;
        int iHashCode10 = (iHashCode9 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Long l = this.LJIIL;
        int iHashCode11 = (iHashCode10 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LJIILIIL;
        int iHashCode12 = (iHashCode11 + (num2 == null ? 0 : num2.hashCode())) * 31;
        List<C19548011Tf> list3 = this.LJIILJJIL;
        int iHashCode13 = (iHashCode12 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C19548011Tf> list4 = this.LJIILL;
        int iHashCode14 = (iHashCode13 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Boolean bool7 = this.LJIILLIIL;
        int iHashCode15 = (iHashCode14 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.LJIIZILJ;
        int iHashCode16 = (iHashCode15 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Integer num3 = this.LJIJ;
        int iHashCode17 = (iHashCode16 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJIJI;
        int iHashCode18 = (iHashCode17 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool9 = this.LJIJJ;
        int iHashCode19 = (iHashCode18 + (bool9 == null ? 0 : bool9.hashCode())) * 31;
        String str = this.LJIJJLI;
        int iHashCode20 = (iHashCode19 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJIL;
        return iHashCode20 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        return "AirCompressConfig(airCompressWhiteGameIdList=" + this.LIZ + ", airCompressWhiteGameListEnable=" + this.LIZIZ + ", airCompressBlackGameIdList=" + this.LIZJ + ", isHandleAirCompressFirst=" + this.LIZLLL + ", acCheckSumEnable=" + this.LJ + ", acDeviceScore=" + this.LJFF + ", acAbTestSwitch=" + this.LJI + ", acPluginInitRetryCnt=" + this.LJII + ", acPluginInitSwitch=" + this.LJIIIIZZ + ", installAppRestoreSwitch=" + this.LJIIIZ + ", controlGroupUrlSwitch=" + this.LJIIJ + ", checkSumTrackingSwitch=" + this.LJIIJJI + ", restoreTimeout=" + this.LJIIL + ", restoreFailRetryCnt=" + this.LJIILIIL + ", acWhiteList=" + this.LJIILJJIL + ", acBlackList=" + this.LJIILL + ", acWhiteBlackSwitch=" + this.LJIILLIIL + ", acGetPackageInfoSwitch=" + this.LJIIZILJ + ", acCheckInterval=" + this.LJIJ + ", acMaxCheckCount=" + this.LJIJI + ", acDeleteTargetApk=" + this.LJIJJ + ", acTempSuffix=" + this.LJIJJLI + ", acReplaceSuffix=" + this.LJIL + ')';
    }

    public final Boolean LIZ() {
        return this.LJI;
    }

    public final List<C19548011Tf> LIZIZ() {
        return this.LJIILL;
    }

    public final Integer LIZJ() {
        return this.LJIJ;
    }

    public final Boolean LIZLLL() {
        return this.LJ;
    }

    public final Boolean LJ() {
        return this.LJIJJ;
    }

    public final Float LJFF() {
        return this.LJFF;
    }

    public final Boolean LJI() {
        return this.LJIIZILJ;
    }

    public final Integer LJII() {
        return this.LJIJI;
    }

    public final Integer LJIIIIZZ() {
        return this.LJII;
    }

    public final Boolean LJIIIZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIJ() {
        return this.LJIL;
    }

    public final String LJIIJJI() {
        return this.LJIJJLI;
    }

    public final Boolean LJIIL() {
        return this.LJIILLIIL;
    }

    public final List<C19548011Tf> LJIILIIL() {
        return this.LJIILJJIL;
    }

    public final List<String> LJIILJJIL() {
        return this.LIZJ;
    }

    public final List<String> LJIILL() {
        return this.LIZ;
    }

    public final boolean LJIILLIIL() {
        return this.LIZIZ;
    }

    public final Boolean LJIIZILJ() {
        return this.LJIIJJI;
    }

    public final Boolean LJIJ() {
        return this.LJIIJ;
    }

    public final Boolean LJIJI() {
        return this.LJIIIZ;
    }

    public final Integer LJIJJ() {
        return this.LJIILIIL;
    }

    public final Long LJIJJLI() {
        return this.LJIIL;
    }

    public C11VD() {
        this(CollectionsKt__CollectionsKt.arrayListOf("cg2f99d58a22c3fec8", "cgmocn000000001000046467", "cgb92d480e85694bab", "cgmocn000000000003024347", "cgm-e0fd4828dcc3afbc", "cgxxcn000000000003166139", "cgmocn000000000003050522", "cgmocn000000000007114000", "cgm-72d5b2697550ec10", "cgmocn000000001000010353", "cg4658af1b97456328"), true, new ArrayList(), false, Boolean.FALSE, Float.valueOf(8.0f), Boolean.FALSE, 1, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Boolean.FALSE, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), 0, new ArrayList(), new ArrayList(), Boolean.FALSE, Boolean.FALSE, 0, 0, Boolean.FALSE, ".tp", "");
    }

    public C11VD(List<String> list, boolean z, List<String> list2, boolean z2, Boolean bool, Float f, Boolean bool2, Integer num, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Long l, Integer num2, List<C19548011Tf> list3, List<C19548011Tf> list4, Boolean bool7, Boolean bool8, Integer num3, Integer num4, Boolean bool9, String str, String str2) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = list2;
        this.LIZLLL = z2;
        this.LJ = bool;
        this.LJFF = f;
        this.LJI = bool2;
        this.LJII = num;
        this.LJIIIIZZ = bool3;
        this.LJIIIZ = bool4;
        this.LJIIJ = bool5;
        this.LJIIJJI = bool6;
        this.LJIIL = l;
        this.LJIILIIL = num2;
        this.LJIILJJIL = list3;
        this.LJIILL = list4;
        this.LJIILLIIL = bool7;
        this.LJIIZILJ = bool8;
        this.LJIJ = num3;
        this.LJIJI = num4;
        this.LJIJJ = bool9;
        this.LJIJJLI = str;
        this.LJIL = str2;
    }
}
