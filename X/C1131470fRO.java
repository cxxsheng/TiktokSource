package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fRO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1131470fRO {

    @SerializedName("skin_name")
    public final String LIZ;

    @SerializedName("default_icon")
    public final String LIZIZ;

    @SerializedName("unregister_icon")
    public final String LIZJ;

    @SerializedName("open_lottie_config")
    public final C1131760fRr LIZLLL;

    @SerializedName("count_down_circle_color")
    public final String LJ;

    @SerializedName("count_down_text_color")
    public final String LJFF;

    @SerializedName("count_down_text")
    public final C1132930fTk LJI;

    @SerializedName("open_lottie_hide_allowance")
    public final boolean LJII;

    @SerializedName("count_down_text_show_start_time")
    public final long LJIIIIZZ;

    @SerializedName("count_down_text_show_show_time")
    public final long LJIIIZ;

    @SerializedName("count_down_text_top_margin")
    public final float LJIIJ;

    @SerializedName("count_down_allowance_show_time")
    public final long LJIIJJI;

    @SerializedName("use_new_text_animator")
    public final boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1131470fRO)) {
            return false;
        }
        C1131470fRO c1131470fRO = (C1131470fRO) obj;
        return Intrinsics.areEqual(this.LIZ, c1131470fRO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1131470fRO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1131470fRO.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1131470fRO.LIZLLL) && Intrinsics.areEqual(this.LJ, c1131470fRO.LJ) && Intrinsics.areEqual(this.LJFF, c1131470fRO.LJFF) && Intrinsics.areEqual(this.LJI, c1131470fRO.LJI) && this.LJII == c1131470fRO.LJII && this.LJIIIIZZ == c1131470fRO.LJIIIIZZ && this.LJIIIZ == c1131470fRO.LJIIIZ && Float.compare(this.LJIIJ, c1131470fRO.LJIIJ) == 0 && this.LJIIJJI == c1131470fRO.LJIIJJI && this.LJIIL == c1131470fRO.LJIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C1131760fRr c1131760fRr = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c1131760fRr == null ? 0 : c1131760fRr.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        C1132930fTk c1132930fTk = this.LJI;
        int iHashCode7 = (iHashCode6 + (c1132930fTk != null ? c1132930fTk.hashCode() : 0)) * 31;
        int i = this.LJII ? 1231 : 1237;
        long j = this.LJIIIIZZ;
        int i2 = (((iHashCode7 + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJIIIZ;
        int iFloatToIntBits = (((i2 + ((int) (j2 ^ (j2 >>> 32)))) * 31) + Float.floatToIntBits(this.LJIIJ)) * 31;
        long j3 = this.LJIIJJI;
        return ((iFloatToIntBits + ((int) (j3 ^ (j3 >>> 32)))) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "PendantSkinConfig(skinName=" + this.LIZ + ", defaultIcon=" + this.LIZIZ + ", unRegisterIcon=" + this.LIZJ + ", openLottieConfig=" + this.LIZLLL + ", countDownCircleColor=" + this.LJ + ", countDownTextColor=" + this.LJFF + ", countDownText=" + this.LJI + ", openLottieHideAllowance=" + this.LJII + ", countDownTextStartTime=" + this.LJIIIIZZ + ", countDownTextShowTime=" + this.LJIIIZ + ", countDownTextTopMargin=" + this.LJIIJ + ", countDownAllowanceShowTime=" + this.LJIIJJI + ", useNewTextAnimator=" + this.LJIIL + ')';
    }

    public final long LIZ() {
        return this.LJIIJJI;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final long LIZLLL() {
        return this.LJIIIZ;
    }

    public final long LJ() {
        return this.LJIIIIZZ;
    }

    public final float LJFF() {
        return this.LJIIJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public final C1131760fRr LJII() {
        return this.LIZLLL;
    }

    public final boolean LJIIIIZZ() {
        return this.LJII;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final boolean LJIIJJI() {
        return this.LJIIL;
    }

    public C1131470fRO() {
        this("", "", "", null, "", "", null, false, 1200L, 1200L, 14.0f, -1L, false);
    }

    public C1131470fRO(String str, String str2, String str3, C1131760fRr c1131760fRr, String str4, String str5, C1132930fTk c1132930fTk, boolean z, long j, long j2, float f, long j3, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = c1131760fRr;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = c1132930fTk;
        this.LJII = z;
        this.LJIIIIZZ = j;
        this.LJIIIZ = j2;
        this.LJIIJ = f;
        this.LJIIJJI = j3;
        this.LJIIL = z2;
    }
}
