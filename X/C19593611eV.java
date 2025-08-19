package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11eV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19593611eV {

    @SerializedName("sup_custom_install_black_list")
    public final List<C19548011Tf> LIZ;

    @SerializedName("sup_callback_black_list")
    public final List<C19548011Tf> LIZIZ;

    @SerializedName("sup_all_device_black_list")
    public final List<C19548011Tf> LIZJ;

    @SerializedName("sup_install_prepare_in_bg_black_list")
    public final List<C19548011Tf> LIZLLL;

    @SerializedName("sup_callback_white_list")
    public final List<C19548011Tf> LJ;

    @SerializedName("delay_check_install_mills")
    public final long LJFF;

    @SerializedName("delay_check_install_internal_mills")
    public final long LJI;

    @SerializedName("user_confirm_delay_mills")
    public final long LJII;

    @SerializedName("user_confirm_check_fast_cancel_delay_mills")
    public final long LJIIIIZZ;

    @SerializedName("forbid_install_in_same_time")
    public final boolean LJIIIZ;

    @SerializedName("default_installing_state_delay_mills")
    public final long LJIIJ;

    @SerializedName("oppo_installing_state_delay_mills")
    public final long LJIIJJI;

    @SerializedName("custom_install_guide_is_looper")
    public final boolean LJIIL;

    @SerializedName("custom_install_guide_looper_interval")
    public final long LJIILIIL;

    @SerializedName("custom_install_text_guide_looper_interval")
    public final long LJIILJJIL;

    @SerializedName("max_session_num")
    public final int LJIILL;

    @SerializedName("clear_session_in_sub_thread")
    public final boolean LJIILLIIL;

    @SerializedName("is_resume_install_with_permission")
    public final boolean LJIIZILJ;

    @SerializedName("is_bg_session_commit_enable")
    public final boolean LJIJ;

    @SerializedName("is_user_cancel_check_opt")
    public final boolean LJIJI;

    @SerializedName("is_clear_cur_session")
    public final boolean LJIJJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19593611eV)) {
            return false;
        }
        C19593611eV c19593611eV = (C19593611eV) obj;
        return Intrinsics.areEqual(this.LIZ, c19593611eV.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19593611eV.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19593611eV.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19593611eV.LIZLLL) && Intrinsics.areEqual(this.LJ, c19593611eV.LJ) && this.LJFF == c19593611eV.LJFF && this.LJI == c19593611eV.LJI && this.LJII == c19593611eV.LJII && this.LJIIIIZZ == c19593611eV.LJIIIIZZ && this.LJIIIZ == c19593611eV.LJIIIZ && this.LJIIJ == c19593611eV.LJIIJ && this.LJIIJJI == c19593611eV.LJIIJJI && this.LJIIL == c19593611eV.LJIIL && this.LJIILIIL == c19593611eV.LJIILIIL && this.LJIILJJIL == c19593611eV.LJIILJJIL && this.LJIILL == c19593611eV.LJIILL && this.LJIILLIIL == c19593611eV.LJIILLIIL && this.LJIIZILJ == c19593611eV.LJIIZILJ && this.LJIJ == c19593611eV.LJIJ && this.LJIJI == c19593611eV.LJIJI && this.LJIJJ == c19593611eV.LJIJJ;
    }

    public final int hashCode() {
        List<C19548011Tf> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C19548011Tf> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<C19548011Tf> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<C19548011Tf> list4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<C19548011Tf> list5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (list5 != null ? list5.hashCode() : 0)) * 31;
        long j = this.LJFF;
        int i = (iHashCode5 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        long j3 = this.LJII;
        int i3 = (i2 + ((int) (j3 ^ (j3 >>> 32)))) * 31;
        long j4 = this.LJIIIIZZ;
        int i4 = (i3 + ((int) (j4 ^ (j4 >>> 32)))) * 31;
        int i5 = this.LJIIIZ ? 1231 : 1237;
        long j5 = this.LJIIJ;
        int i6 = (((i4 + i5) * 31) + ((int) (j5 ^ (j5 >>> 32)))) * 31;
        long j6 = this.LJIIJJI;
        int i7 = (i6 + ((int) (j6 ^ (j6 >>> 32)))) * 31;
        int i8 = this.LJIIL ? 1231 : 1237;
        long j7 = this.LJIILIIL;
        int i9 = (((i7 + i8) * 31) + ((int) (j7 ^ (j7 >>> 32)))) * 31;
        long j8 = this.LJIILJJIL;
        return ((((((((((((i9 + ((int) (j8 ^ (j8 >>> 32)))) * 31) + this.LJIILL) * 31) + (this.LJIILLIIL ? 1231 : 1237)) * 31) + (this.LJIIZILJ ? 1231 : 1237)) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237);
    }

    public final String toString() {
        return "CustomInstallConfig(supCustomInstallBlackList=" + this.LIZ + ", supCallbackBlackList=" + this.LIZIZ + ", supAllDeviceBlackList=" + this.LIZJ + ", supInstallPrepareInBgBlackList=" + this.LIZLLL + ", supCallbackWhiteList=" + this.LJ + ", delayCheckInstallMills=" + this.LJFF + ", delayCheckInstallInternalMills=" + this.LJI + ", userConfirmDelayMills=" + this.LJII + ", userConfirmCheckFastCancelDelayMills=" + this.LJIIIIZZ + ", forbidInstallInSameTime=" + this.LJIIIZ + ", defaultInstallingStateDelayMills=" + this.LJIIJ + ", oppoInstallingStateDelayMills=" + this.LJIIJJI + ", customInstallGuideIsLooper=" + this.LJIIL + ", customInstallGuideLooperInterval=" + this.LJIILIIL + ", customInstallTextGuideLooperInterval=" + this.LJIILJJIL + ", maxSessionNum=" + this.LJIILL + ", clearSessionInSubThread=" + this.LJIILLIIL + ", isResumeInstallWithPermission=" + this.LJIIZILJ + ", isBgSessionCommitEnable=" + this.LJIJ + ", isUserCancelCheckOpt=" + this.LJIJI + ", isClearCurSession=" + this.LJIJJ + ')';
    }

    public final boolean LIZ() {
        return this.LJIILLIIL;
    }

    public final long LIZIZ() {
        return this.LJIILIIL;
    }

    public final long LIZJ() {
        return this.LJIIJ;
    }

    public final long LIZLLL() {
        return this.LJI;
    }

    public final long LJ() {
        return this.LJFF;
    }

    public final boolean LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LJIILL;
    }

    public final long LJII() {
        return this.LJIIJJI;
    }

    public final List<C19548011Tf> LJIIIIZZ() {
        return this.LIZJ;
    }

    public final List<C19548011Tf> LJIIIZ() {
        return this.LIZIZ;
    }

    public final List<C19548011Tf> LJIIJ() {
        return this.LJ;
    }

    public final List<C19548011Tf> LJIIJJI() {
        return this.LIZ;
    }

    public final List<C19548011Tf> LJIIL() {
        return this.LIZLLL;
    }

    public final long LJIILIIL() {
        return this.LJIIIIZZ;
    }

    public final long LJIILJJIL() {
        return this.LJII;
    }

    public final boolean LJIILL() {
        return this.LJIJ;
    }

    public final boolean LJIILLIIL() {
        return this.LJIJJ;
    }

    public final boolean LJIIZILJ() {
        return this.LJIIZILJ;
    }

    public final boolean LJIJ() {
        return this.LJIJI;
    }

    public C19593611eV() {
        this(new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), new ArrayList(), ImSdkSlowDbOpCostLimitSettings.DEFAULT, 1000L, 1000L, 500L, true, 1000L, PageSessionHandleDelay.DEFAULT, true, 5000L, PageSessionHandleDelay.DEFAULT, 30, true, true, true, true, true);
    }

    public C19593611eV(List<C19548011Tf> list, List<C19548011Tf> list2, List<C19548011Tf> list3, List<C19548011Tf> list4, List<C19548011Tf> list5, long j, long j2, long j3, long j4, boolean z, long j5, long j6, boolean z2, long j7, long j8, int i, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = list4;
        this.LJ = list5;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = j3;
        this.LJIIIIZZ = j4;
        this.LJIIIZ = z;
        this.LJIIJ = j5;
        this.LJIIJJI = j6;
        this.LJIIL = z2;
        this.LJIILIIL = j7;
        this.LJIILJJIL = j8;
        this.LJIILL = i;
        this.LJIILLIIL = z3;
        this.LJIIZILJ = z4;
        this.LJIJ = z5;
        this.LJIJI = z6;
        this.LJIJJ = z7;
    }
}
