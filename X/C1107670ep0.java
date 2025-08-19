package X;

import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ep0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1107670ep0 {

    @SerializedName("next_cycle_time")
    public final int LIZ;

    @SerializedName("pendent_bubble_freq")
    public final String LIZIZ;

    @SerializedName("login_panel_atmo_enable")
    public final boolean LIZJ;

    @SerializedName("pendent_enable")
    public final boolean LIZLLL;

    @SerializedName("pendent_bubble_text")
    public final String LJ;

    @SerializedName("bubble_title")
    public final String LJFF;

    @SerializedName("bubble_subtitle")
    public final String LJI;

    @SerializedName("white_fail_toast")
    public final String LJII;

    @SerializedName("f_not_login_panel_freq")
    public final int LJIIIIZZ;

    @SerializedName("pendent_bubble_duration")
    public final int LJIIIZ;

    @SerializedName("login_bubble_title")
    public final String LJIIJ;

    @SerializedName("login_bubble_subtitle")
    public final String LJIIJJI;

    @SerializedName("pendant_wait_text")
    public final String LJIIL;

    @SerializedName("theme_id")
    public final String LJIILIIL;

    @SerializedName("theme_id_map")
    public final Map<String, Boolean> LJIILJJIL;

    @SerializedName("task_id")
    public final String LJIILL;

    @SerializedName("task_type")
    public final String LJIILLIIL;
    public boolean LJIIZILJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1107670ep0)) {
            return false;
        }
        C1107670ep0 c1107670ep0 = (C1107670ep0) obj;
        return this.LIZ == c1107670ep0.LIZ && Intrinsics.areEqual(this.LIZIZ, c1107670ep0.LIZIZ) && this.LIZJ == c1107670ep0.LIZJ && this.LIZLLL == c1107670ep0.LIZLLL && Intrinsics.areEqual(this.LJ, c1107670ep0.LJ) && Intrinsics.areEqual(this.LJFF, c1107670ep0.LJFF) && Intrinsics.areEqual(this.LJI, c1107670ep0.LJI) && Intrinsics.areEqual(this.LJII, c1107670ep0.LJII) && this.LJIIIIZZ == c1107670ep0.LJIIIIZZ && this.LJIIIZ == c1107670ep0.LJIIIZ && Intrinsics.areEqual(this.LJIIJ, c1107670ep0.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1107670ep0.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1107670ep0.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1107670ep0.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1107670ep0.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c1107670ep0.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c1107670ep0.LJIILLIIL) && this.LJIIZILJ == c1107670ep0.LJIIZILJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((((i + (str == null ? 0 : str.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode5 = (((((iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31;
        String str6 = this.LJIIJ;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIJJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIL;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Map<String, Boolean> map = this.LJIILJJIL;
        int iHashCode10 = (iHashCode9 + (map == null ? 0 : map.hashCode())) * 31;
        String str10 = this.LJIILL;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILLIIL;
        return ((iHashCode11 + (str11 != null ? str11.hashCode() : 0)) * 31) + (this.LJIIZILJ ? 1231 : 1237);
    }

    public final String toString() {
        return "UnloginCoinPendentConf(nextCycleTime=" + this.LIZ + ", pendentBubbleFreq=" + this.LIZIZ + ", loginPanelAtmoEnable=" + this.LIZJ + ", pendentEnable=" + this.LIZLLL + ", pendentBubbleText=" + this.LJ + ", pendentBubbleTitle=" + this.LJFF + ", pendentBubbleSubTitle=" + this.LJI + ", whiteFailToast=" + this.LJII + ", fNotLoginPanelFreq=" + this.LJIIIIZZ + ", bubbleShowSeconds=" + this.LJIIIZ + ", loginBubbleTitle=" + this.LJIIJ + ", loginBubbleSubTitle=" + this.LJIIJJI + ", pendantWaitText=" + this.LJIIL + ", themeId=" + this.LJIILIIL + ", themeIdMap=" + this.LJIILJJIL + ", taskId=" + this.LJIILL + ", taskType=" + this.LJIILLIIL + ", fromLogin=" + this.LJIIZILJ + ')';
    }

    public final int LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIJJI;
    }

    public final String LIZJ() {
        return this.LJIIJ;
    }

    public final boolean LIZLLL() {
        return this.LIZJ;
    }

    public final int LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LJIIL;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final String LJII() {
        return this.LJI;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public final String LJIIIZ() {
        return this.LJFF;
    }

    public final boolean LJIIJ() {
        return this.LIZLLL;
    }

    public final String LJIIJJI() {
        return this.LJIILL;
    }

    public final String LJIIL() {
        return this.LJIILLIIL;
    }

    public final String LJIILIIL() {
        return this.LJIILIIL;
    }

    public final String LJIILJJIL() {
        return this.LJII;
    }

    public C1107670ep0() {
        this(30, "3", false, false, "登录有机会领取", "登录有机会领取", "登录有机会领取", "很抱歉，当前活动已结束，期待下一次活动", 0, 3, null, null, "待开启", null, MapsKt__MapsKt.emptyMap(), "", "", false);
    }

    public C1107670ep0(int i, String str, boolean z, boolean z2, String str2, String str3, String str4, String str5, int i2, int i3, String str6, String str7, String str8, String str9, Map<String, Boolean> map, String str10, String str11, boolean z3) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = z;
        this.LIZLLL = z2;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = i2;
        this.LJIIIZ = i3;
        this.LJIIJ = str6;
        this.LJIIJJI = str7;
        this.LJIIL = str8;
        this.LJIILIIL = str9;
        this.LJIILJJIL = map;
        this.LJIILL = str10;
        this.LJIILLIIL = str11;
        this.LJIIZILJ = z3;
    }
}
