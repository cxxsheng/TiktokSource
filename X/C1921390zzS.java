package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zzS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1921390zzS {

    @SerializedName("patch_update_enable")
    public final Boolean LIZ;

    @SerializedName("patch_black_game_pkg_list")
    public final List<String> LIZIZ;

    @SerializedName("patch_check_sum_enable")
    public final Boolean LIZJ;

    @SerializedName("patch_detail_show_patch_size")
    public final boolean LIZLLL;

    @SerializedName("patch_progress_when_download_finish")
    public final Float LJ;

    @SerializedName("calculate_game_apk_md5_enable")
    public final Boolean LJFF;

    @SerializedName("calculate_game_apk_md5_interval")
    public final Long LJI;

    @SerializedName("calculate_md5_from_app_launch_enable")
    public final Boolean LJII;

    @SerializedName("calculate_md5_from_subscribe")
    public final Boolean LJIIIIZZ;

    @SerializedName("calculate_md5_from_game_toolbar")
    public final Boolean LJIIIZ;

    @SerializedName("calculate_md5_from_game_anchor")
    public final Boolean LJIIJ;

    @SerializedName("calculate_md5_from_installed_callback")
    public final Boolean LJIIJJI;

    @SerializedName("game_apk_md5_max_store_size")
    public final Integer LJIIL;

    @SerializedName("patch_update_decompress_thread_count")
    public final Integer LJIILIIL;

    @SerializedName("restore_timeout")
    public final Long LJIILJJIL;

    @SerializedName("get_package_info_enable")
    public final Boolean LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1921390zzS)) {
            return false;
        }
        C1921390zzS c1921390zzS = (C1921390zzS) obj;
        return Intrinsics.areEqual(this.LIZ, c1921390zzS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1921390zzS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1921390zzS.LIZJ) && this.LIZLLL == c1921390zzS.LIZLLL && Intrinsics.areEqual((Object) this.LJ, (Object) c1921390zzS.LJ) && Intrinsics.areEqual(this.LJFF, c1921390zzS.LJFF) && Intrinsics.areEqual(this.LJI, c1921390zzS.LJI) && Intrinsics.areEqual(this.LJII, c1921390zzS.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1921390zzS.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1921390zzS.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1921390zzS.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1921390zzS.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1921390zzS.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1921390zzS.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1921390zzS.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1921390zzS.LJIILL);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Float f = this.LJ;
        int iHashCode4 = (iHashCode3 + (f == null ? 0 : f.hashCode())) * 31;
        Boolean bool3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Long l = this.LJI;
        int iHashCode6 = (iHashCode5 + (l == null ? 0 : l.hashCode())) * 31;
        Boolean bool4 = this.LJII;
        int iHashCode7 = (iHashCode6 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Boolean bool5 = this.LJIIIIZZ;
        int iHashCode8 = (iHashCode7 + (bool5 == null ? 0 : bool5.hashCode())) * 31;
        Boolean bool6 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (bool6 == null ? 0 : bool6.hashCode())) * 31;
        Boolean bool7 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (bool7 == null ? 0 : bool7.hashCode())) * 31;
        Boolean bool8 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (bool8 == null ? 0 : bool8.hashCode())) * 31;
        Integer num = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Long l2 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Boolean bool9 = this.LJIILL;
        return iHashCode14 + (bool9 != null ? bool9.hashCode() : 0);
    }

    public final String toString() {
        return "PatchUpdateConfig(patchUpdateEnable=" + this.LIZ + ", patchBlackGamePkgList=" + this.LIZIZ + ", patchCheckSumEnable=" + this.LIZJ + ", detailPageShowPatchSize=" + this.LIZLLL + ", patchProgressWhenDownloadFinsh=" + this.LJ + ", calculateGameApkMd5Enable=" + this.LJFF + ", calculateGameApkMd5Interval=" + this.LJI + ", calculateMd5FromAppLaunchEnable=" + this.LJII + ", calculateMd5FromSubscribeEnable=" + this.LJIIIIZZ + ", calculateMd5FromToolbarEnable=" + this.LJIIIZ + ", calculateMd5FromAnchorEnable=" + this.LJIIJ + ", calculateMd5FromInstalledEnable=" + this.LJIIJJI + ", gameApkMd5MaxStoreSize=" + this.LJIIL + ", patchUpdateDecompressThreadCount=" + this.LJIILIIL + ", restoreTimeOut=" + this.LJIILJJIL + ", getPackageInfoEnable=" + this.LJIILL + ')';
    }

    public final Boolean LIZ() {
        return this.LJFF;
    }

    public final Long LIZIZ() {
        return this.LJI;
    }

    public final Boolean LIZJ() {
        return this.LJIIJ;
    }

    public final Boolean LIZLLL() {
        return this.LJII;
    }

    public final Boolean LJ() {
        return this.LJIIJJI;
    }

    public final Boolean LJFF() {
        return this.LJIIIIZZ;
    }

    public final Boolean LJI() {
        return this.LJIIIZ;
    }

    public final boolean LJII() {
        return this.LIZLLL;
    }

    public final Integer LJIIIIZZ() {
        return this.LJIIL;
    }

    public final Boolean LJIIIZ() {
        return this.LJIILL;
    }

    public final List<String> LJIIJ() {
        return this.LIZIZ;
    }

    public final Boolean LJIIJJI() {
        return this.LIZJ;
    }

    public final Float LJIIL() {
        return this.LJ;
    }

    public final Integer LJIILIIL() {
        return this.LJIILIIL;
    }

    public final Boolean LJIILJJIL() {
        return this.LIZ;
    }

    public final Long LJIILL() {
        return this.LJIILJJIL;
    }

    public C1921390zzS() {
        this(Boolean.TRUE, new ArrayList(), Boolean.TRUE, true, Float.valueOf(0.9f), Boolean.TRUE, 60000L, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, Boolean.TRUE, 30, 3, Long.valueOf(Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL), Boolean.TRUE);
    }

    public C1921390zzS(Boolean bool, List<String> list, Boolean bool2, boolean z, Float f, Boolean bool3, Long l, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, Boolean bool8, Integer num, Integer num2, Long l2, Boolean bool9) {
        this.LIZ = bool;
        this.LIZIZ = list;
        this.LIZJ = bool2;
        this.LIZLLL = z;
        this.LJ = f;
        this.LJFF = bool3;
        this.LJI = l;
        this.LJII = bool4;
        this.LJIIIIZZ = bool5;
        this.LJIIIZ = bool6;
        this.LJIIJ = bool7;
        this.LJIIJJI = bool8;
        this.LJIIL = num;
        this.LJIILIIL = num2;
        this.LJIILJJIL = l2;
        this.LJIILL = bool9;
    }
}
