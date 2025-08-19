package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FEu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2307771FEu {

    @SerializedName("lottie_id")
    public String LIZ;

    @SerializedName("start_time")
    public long LIZIZ;

    @SerializedName("end_time")
    public long LIZJ;

    @SerializedName("hide_time")
    public int LIZLLL;

    @SerializedName("indicator_color")
    public String LJ;

    @SerializedName("unselected_dark_lottie")
    public String LJFF;

    @SerializedName("selected_dark_lottie")
    public String LJI;

    @SerializedName("unselected_light_lottie")
    public String LJII;

    @SerializedName("selected_light_lottie")
    public String LJIIIIZZ;

    @SerializedName("width")
    public int LJIIIZ;

    @SerializedName("height")
    public int LJIIJ;

    @SerializedName("margin_left")
    public int LJIIJJI;

    @SerializedName("margin_right")
    public int LJIIL;

    @SerializedName("margin_top")
    public int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2307771FEu)) {
            return false;
        }
        C2307771FEu c2307771FEu = (C2307771FEu) obj;
        return Intrinsics.areEqual(this.LIZ, c2307771FEu.LIZ) && this.LIZIZ == c2307771FEu.LIZIZ && this.LIZJ == c2307771FEu.LIZJ && this.LIZLLL == c2307771FEu.LIZLLL && Intrinsics.areEqual(this.LJ, c2307771FEu.LJ) && Intrinsics.areEqual(this.LJFF, c2307771FEu.LJFF) && Intrinsics.areEqual(this.LJI, c2307771FEu.LJI) && Intrinsics.areEqual(this.LJII, c2307771FEu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2307771FEu.LJIIIIZZ) && this.LJIIIZ == c2307771FEu.LJIIIZ && this.LJIIJ == c2307771FEu.LJIIJ && this.LJIIJJI == c2307771FEu.LJIIJJI && this.LJIIL == c2307771FEu.LJIIL && this.LJIILIIL == c2307771FEu.LJIILIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (((i + ((int) (j2 ^ (j2 >>> 32)))) * 31) + this.LIZLLL) * 31;
        String str2 = this.LJ;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        return ((((((((((iHashCode5 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "PadTabLottieConfig(id=" + this.LIZ + ", startTime=" + this.LIZIZ + ", endTime=" + this.LIZJ + ", hideTimes=" + this.LIZLLL + ", indicatorColor=" + this.LJ + ", unSelectedLottie=" + this.LJFF + ", selectedLottie=" + this.LJI + ", unSelectedLightLottie=" + this.LJII + ", selectedLightLottie=" + this.LJIIIIZZ + ", width=" + this.LJIIIZ + ", height=" + this.LJIIJ + ", marginLeft=" + this.LJIIJJI + ", marginRight=" + this.LJIIL + ", marginTop=" + this.LJIILIIL + ')';
    }

    public final long LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LJIIJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final int LJFF() {
        return this.LJIIJJI;
    }

    public final int LJI() {
        return this.LJIIL;
    }

    public final int LJII() {
        return this.LJIILIIL;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public final long LJIIJ() {
        return this.LIZIZ;
    }

    public final String LJIIJJI() {
        return this.LJII;
    }

    public final String LJIIL() {
        return this.LJFF;
    }

    public final int LJIILIIL() {
        return this.LJIIIZ;
    }

    public C2307771FEu() {
        this(null, 0L, 0L, 0, "", "", "", null, null, 52, 44, 9, 9, 10);
    }

    public C2307771FEu(String str, long j, long j2, int i, String str2, String str3, String str4, String str5, String str6, int i2, int i3, int i4, int i5, int i6) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = i;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = i2;
        this.LJIIJ = i3;
        this.LJIIJJI = i4;
        this.LJIIL = i5;
        this.LJIILIIL = i6;
    }
}
