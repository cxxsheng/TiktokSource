package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kJc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1318850kJc {

    @SerializedName("enable_timing_close")
    public final boolean LIZ;

    @SerializedName("enable_avoid")
    public final boolean LIZIZ;

    @SerializedName("popup_countdown")
    public final boolean LIZJ;

    @SerializedName("fake_off_screen_countdown_time")
    public final int LIZLLL;

    @SerializedName("timing_close_count_down_time")
    public final int LJ;

    @SerializedName("timing_close_background_limit")
    public final int LJFF;

    @SerializedName("timing_close_dialog_primary_title")
    public final String LJI;

    @SerializedName("timing_close_dialog_secondary_title")
    public final String LJII;

    @SerializedName("timing_close_dialog_left_btn_desc")
    public final String LJIIIIZZ;

    @SerializedName("timing_close_dialog_right_btn_desc")
    public final String LJIIIZ;

    @SerializedName("timing_close_dialog_link_desc")
    public final String LJIIJ;

    @SerializedName("timing_close_dialog_link_schema")
    public final String LJIIJJI;

    @SerializedName("timing_close_polling_number")
    public final int LJIIL;

    @SerializedName("timing_close_polling_interval")
    public final int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1318850kJc)) {
            return false;
        }
        C1318850kJc c1318850kJc = (C1318850kJc) obj;
        return this.LIZ == c1318850kJc.LIZ && this.LIZIZ == c1318850kJc.LIZIZ && this.LIZJ == c1318850kJc.LIZJ && this.LIZLLL == c1318850kJc.LIZLLL && this.LJ == c1318850kJc.LJ && this.LJFF == c1318850kJc.LJFF && Intrinsics.areEqual(this.LJI, c1318850kJc.LJI) && Intrinsics.areEqual(this.LJII, c1318850kJc.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1318850kJc.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1318850kJc.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1318850kJc.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1318850kJc.LJIIJJI) && this.LJIIL == c1318850kJc.LJIIL && this.LJIILIIL == c1318850kJc.LJIILIIL;
    }

    public final int hashCode() {
        int i = (((((((((((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237)) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        String str = this.LJI;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIJJI;
        return ((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.LJIIL) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "TimingCloseConfig(enableTimingClose=" + this.LIZ + ", enableAvoid=" + this.LIZIZ + ", hasCountDownClose=" + this.LIZJ + ", fakeOffScreenCountdownTime=" + this.LIZLLL + ", dialogCountDownCloseTime=" + this.LJ + ", backgroundLimit=" + this.LJFF + ", primaryTitle=" + this.LJI + ", secondaryTitle=" + this.LJII + ", leftBtnDesc=" + this.LJIIIIZZ + ", rightBtnDesc=" + this.LJIIIZ + ", linkDesc=" + this.LJIIJ + ", linkSchema=" + this.LJIIJJI + ", pollingNumber=" + this.LJIIL + ", pollingInterval=" + this.LJIILIIL + ')';
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final int LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZ;
    }

    public final int LJ() {
        return this.LIZLLL;
    }

    public final boolean LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LJIIJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJIILIIL;
    }

    public final int LJIIJ() {
        return this.LJIIL;
    }

    public final String LJIIJJI() {
        return this.LJI;
    }

    public final String LJIIL() {
        return this.LJIIIZ;
    }

    public final String LJIILIIL() {
        return this.LJII;
    }

    public C1318850kJc() {
        this(false, false, false, 30, 0, 0, "", "", "", "", "", "", 0, 0);
    }

    public C1318850kJc(boolean z, boolean z2, boolean z3, int i, int i2, int i3, String str, String str2, String str3, String str4, String str5, String str6, int i4, int i5) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = i;
        this.LJ = i2;
        this.LJFF = i3;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = str6;
        this.LJIIL = i4;
        this.LJIILIIL = i5;
    }
}
