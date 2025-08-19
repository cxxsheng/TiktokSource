package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fUw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1133670fUw {

    @SerializedName("status")
    public final Integer LIZ;

    @SerializedName("pendant")
    public C1133690fUy LIZIZ;

    @SerializedName("read_task_duration")
    public final int LIZJ;

    @SerializedName("next_loop_duration")
    public final int LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final String LJ;

    @SerializedName("swipe_task")
    public final C1134110fVe LJFF;

    @SerializedName("callback")
    public final C1133840fVD LJI;

    @SerializedName("score_amount")
    public Integer LJII;

    @SerializedName("coin_entrance")
    public final C1133800fV9 LJIIIIZZ;

    @SerializedName("coin_task_exit_data")
    public final C2001007lt LJIIIZ;

    @SerializedName("gold_widget_conf")
    public final C1133630fUs LJIIJ;

    @SerializedName("is_set_gray")
    public final Boolean LJIIJJI;

    @SerializedName("can_hide")
    public final boolean LJIIL;

    @SerializedName("red_packet_for_login")
    public final C1137910fbm LJIILIIL;

    @SerializedName("reward_toast")
    public final C1134750fWg LJIILJJIL;

    @SerializedName("toast")
    public final String LJIILL;

    @SerializedName("ad_coins_task")
    public C1132190fSY LJIILLIIL;

    @SerializedName("playlet_token")
    public final String LJIIZILJ;

    @SerializedName("is_open_mini_series")
    public boolean LJIJ;

    @SerializedName("is_playlet_black_box_node")
    public final boolean LJIJI;

    @SerializedName("need_play_guide_lottie")
    public final boolean LJIJJ;

    @SerializedName("pendant_speed_info")
    public final C959880ayd LJIJJLI;

    @SerializedName("long_video_limit_time")
    public final Integer LJIL;

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        C1133690fUy c1133690fUy = this.LIZIZ;
        int iHashCode2 = (((((iHashCode + (c1133690fUy == null ? 0 : c1133690fUy.hashCode())) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        String str = this.LJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        C1134110fVe c1134110fVe = this.LJFF;
        int iHashCode4 = (iHashCode3 + (c1134110fVe == null ? 0 : c1134110fVe.hashCode())) * 31;
        C1133840fVD c1133840fVD = this.LJI;
        int iHashCode5 = (iHashCode4 + (c1133840fVD == null ? 0 : c1133840fVD.hashCode())) * 31;
        Integer num2 = this.LJII;
        int iHashCode6 = (iHashCode5 + (num2 == null ? 0 : num2.hashCode())) * 31;
        C1133800fV9 c1133800fV9 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (c1133800fV9 == null ? 0 : c1133800fV9.hashCode())) * 31;
        C2001007lt c2001007lt = this.LJIIIZ;
        int iHashCode8 = (iHashCode7 + (c2001007lt == null ? 0 : c2001007lt.hashCode())) * 31;
        C1133630fUs c1133630fUs = this.LJIIJ;
        int iHashCode9 = (iHashCode8 + (c1133630fUs == null ? 0 : c1133630fUs.hashCode())) * 31;
        Boolean bool = this.LJIIJJI;
        int iHashCode10 = (((iHashCode9 + (bool == null ? 0 : bool.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237)) * 31;
        C1137910fbm c1137910fbm = this.LJIILIIL;
        int iHashCode11 = (iHashCode10 + (c1137910fbm == null ? 0 : c1137910fbm.hashCode())) * 31;
        C1134750fWg c1134750fWg = this.LJIILJJIL;
        int iHashCode12 = (iHashCode11 + (c1134750fWg == null ? 0 : c1134750fWg.hashCode())) * 31;
        String str2 = this.LJIILL;
        int iHashCode13 = (iHashCode12 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C1132190fSY c1132190fSY = this.LJIILLIIL;
        int iHashCode14 = (iHashCode13 + (c1132190fSY == null ? 0 : c1132190fSY.hashCode())) * 31;
        String str3 = this.LJIIZILJ;
        int iHashCode15 = (((((((iHashCode14 + (str3 == null ? 0 : str3.hashCode())) * 31) + (this.LJIJ ? 1231 : 1237)) * 31) + (this.LJIJI ? 1231 : 1237)) * 31) + (this.LJIJJ ? 1231 : 1237)) * 31;
        C959880ayd c959880ayd = this.LJIJJLI;
        int iHashCode16 = (iHashCode15 + (c959880ayd == null ? 0 : c959880ayd.hashCode())) * 31;
        Integer num3 = this.LJIL;
        return iHashCode16 + (num3 != null ? num3.hashCode() : 0);
    }

    public final String toString() {
        return "OriginPendantData(status=" + this.LIZ + ", pendant=" + this.LIZIZ + ", readTaskDuration=" + this.LIZJ + ", nextTaskDuration=" + this.LIZLLL + ", extra=" + this.LJ + ", swipeTask=" + this.LJFF + ", callbackInfo=" + this.LJI + ", scoreAmount=" + this.LJII + ", coinEntrance=" + this.LJIIIIZZ + ", coinTaskExitDataData=" + this.LJIIIZ + ", goldWidgetConf=" + this.LJIIJ + ", isSetGray=" + this.LJIIJJI + ", canHide=" + this.LJIIL + ", redPacketForLogin=" + this.LJIILIIL + ", rewardInfo=" + this.LJIILJJIL + ", toast=" + this.LJIILL + ", adCoinsTaskModel=" + this.LJIILLIIL + ", playletToken=" + this.LJIIZILJ + ", isOpen=" + this.LJIJ + ", isBlackBoxNode=" + this.LJIJI + ", needShowGuideLottie=" + this.LJIJJ + ", pendantSpeedInfo=" + this.LJIJJLI + ", longVideoLimitTime=" + this.LJIL + ')';
    }

    public final C1133690fUy LIZIZ() {
        return this.LIZIZ;
    }

    public C1133670fUw() {
        this(null, null, 0, 0, null, null, null, null, null, null, null, Boolean.FALSE, true, null, null, null, null, null, false, false, false, null, null);
    }

    public final void LIZJ(C1132190fSY c1132190fSY) {
        this.LJIILLIIL = c1132190fSY;
    }

    public final void LIZLLL(C1133690fUy c1133690fUy) {
        this.LIZIZ = c1133690fUy;
    }

    public final void LJ(Integer num) {
        this.LJII = num;
    }

    public final boolean equals(Object obj) {
        C1133670fUw c1133670fUw;
        C1133690fUy c1133690fUy = this.LIZIZ;
        C1133690fUy c1133690fUy2 = null;
        if ((obj instanceof C1133670fUw) && (c1133670fUw = (C1133670fUw) obj) != null) {
            c1133690fUy2 = c1133670fUw.LIZIZ;
        }
        if (!Intrinsics.areEqual(c1133690fUy, c1133690fUy2)) {
            return false;
        }
        return super.equals(obj);
    }

    public static C1133670fUw LIZ(C1133670fUw c1133670fUw) {
        Integer num = c1133670fUw.LIZ;
        C1133690fUy c1133690fUy = c1133670fUw.LIZIZ;
        int i = c1133670fUw.LIZJ;
        int i2 = c1133670fUw.LIZLLL;
        String str = c1133670fUw.LJ;
        C1134110fVe c1134110fVe = c1133670fUw.LJFF;
        C1133840fVD c1133840fVD = c1133670fUw.LJI;
        Integer num2 = c1133670fUw.LJII;
        C1133800fV9 c1133800fV9 = c1133670fUw.LJIIIIZZ;
        C2001007lt c2001007lt = c1133670fUw.LJIIIZ;
        C1133630fUs c1133630fUs = c1133670fUw.LJIIJ;
        Boolean bool = c1133670fUw.LJIIJJI;
        boolean z = c1133670fUw.LJIIL;
        C1137910fbm c1137910fbm = c1133670fUw.LJIILIIL;
        C1134750fWg c1134750fWg = c1133670fUw.LJIILJJIL;
        String str2 = c1133670fUw.LJIILL;
        C1132190fSY c1132190fSY = c1133670fUw.LJIILLIIL;
        String str3 = c1133670fUw.LJIIZILJ;
        boolean z2 = c1133670fUw.LJIJ;
        boolean z3 = c1133670fUw.LJIJI;
        boolean z4 = c1133670fUw.LJIJJ;
        C959880ayd c959880ayd = c1133670fUw.LJIJJLI;
        Integer num3 = c1133670fUw.LJIL;
        c1133670fUw.getClass();
        return new C1133670fUw(num, c1133690fUy, i, i2, str, c1134110fVe, c1133840fVD, num2, c1133800fV9, c2001007lt, c1133630fUs, bool, z, c1137910fbm, c1134750fWg, str2, c1132190fSY, str3, z2, z3, z4, c959880ayd, num3);
    }

    public C1133670fUw(Integer num, C1133690fUy c1133690fUy, int i, int i2, String str, C1134110fVe c1134110fVe, C1133840fVD c1133840fVD, Integer num2, C1133800fV9 c1133800fV9, C2001007lt c2001007lt, C1133630fUs c1133630fUs, Boolean bool, boolean z, C1137910fbm c1137910fbm, C1134750fWg c1134750fWg, String str2, C1132190fSY c1132190fSY, String str3, boolean z2, boolean z3, boolean z4, C959880ayd c959880ayd, Integer num3) {
        this.LIZ = num;
        this.LIZIZ = c1133690fUy;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = str;
        this.LJFF = c1134110fVe;
        this.LJI = c1133840fVD;
        this.LJII = num2;
        this.LJIIIIZZ = c1133800fV9;
        this.LJIIIZ = c2001007lt;
        this.LJIIJ = c1133630fUs;
        this.LJIIJJI = bool;
        this.LJIIL = z;
        this.LJIILIIL = c1137910fbm;
        this.LJIILJJIL = c1134750fWg;
        this.LJIILL = str2;
        this.LJIILLIIL = c1132190fSY;
        this.LJIIZILJ = str3;
        this.LJIJ = z2;
        this.LJIJI = z3;
        this.LJIJJ = z4;
        this.LJIJJLI = c959880ayd;
        this.LJIL = num3;
    }
}
