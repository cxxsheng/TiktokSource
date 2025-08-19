package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D2g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2253551D2g {

    @SerializedName("text")
    public final String LIZ;

    @SerializedName("high_fans_text")
    public final String LIZIZ;

    @SerializedName("reappear_text")
    public final String LIZJ;

    @SerializedName("style")
    public final int LIZLLL;

    @SerializedName("can_delay_show")
    public final boolean LJ;

    @SerializedName("delay_show_time")
    public final double LJFF;

    @SerializedName("familiar_recommend_to_friends_entrance_label_resident")
    public final boolean LJI;

    @SerializedName("bottom_expand")
    public final int LJII;

    @SerializedName("right_expand")
    public final int LJIIIIZZ;

    @SerializedName("disable_with_friends")
    public final boolean LJIIIZ;

    @SerializedName("quit_times_N")
    public final int LJIIJ;

    @SerializedName("quit_days_Y")
    public final int LJIIJJI;

    @SerializedName("quit_enable_session")
    public final boolean LJIIL;

    @SerializedName("hide_arrow")
    public final boolean LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2253551D2g)) {
            return false;
        }
        C2253551D2g c2253551D2g = (C2253551D2g) obj;
        return Intrinsics.areEqual(this.LIZ, c2253551D2g.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2253551D2g.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2253551D2g.LIZJ) && this.LIZLLL == c2253551D2g.LIZLLL && this.LJ == c2253551D2g.LJ && Double.compare(this.LJFF, c2253551D2g.LJFF) == 0 && this.LJI == c2253551D2g.LJI && this.LJII == c2253551D2g.LJII && this.LJIIIIZZ == c2253551D2g.LJIIIIZZ && this.LJIIIZ == c2253551D2g.LJIIIZ && this.LJIIJ == c2253551D2g.LJIIJ && this.LJIIJJI == c2253551D2g.LJIIJJI && this.LJIIL == c2253551D2g.LJIIL && this.LJIILIIL == c2253551D2g.LJIILIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (str3 != null ? str3.hashCode() : 0)) * 31) + this.LIZLLL) * 31;
        int i = this.LJ ? 1231 : 1237;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LJFF);
        return ((((((((((((((((((iHashCode3 + i) * 31) + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + (this.LJI ? 1231 : 1237)) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + (this.LJIIL ? 1231 : 1237)) * 31) + (this.LJIILIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "RecommendGuideUIConfig(text=" + this.LIZ + ", highFansText=" + this.LIZIZ + ", reappearText=" + this.LIZJ + ", style=" + this.LIZLLL + ", canDelayShow=" + this.LJ + ", delayShowTime=" + this.LJFF + ", resident=" + this.LJI + ", bottomExpandDP=" + this.LJII + ", rightExpandDP=" + this.LJIIIIZZ + ", disableFriends=" + this.LJIIIZ + ", timesN=" + this.LJIIJ + ", daysY=" + this.LJIIJJI + ", sessionEnable=" + this.LJIIL + ", hideArrow=" + this.LJIILIIL + ')';
    }

    public final int LIZ() {
        return this.LJII;
    }

    public final double LIZIZ() {
        return this.LJFF;
    }

    public final boolean LIZJ() {
        return this.LJIIIZ;
    }

    public final boolean LIZLLL() {
        return this.LJIILIIL;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final boolean LJFF() {
        return this.LJI;
    }

    public final int LJI() {
        return this.LJIIIIZZ;
    }

    public final boolean LJII() {
        return this.LJIIL;
    }

    public final int LJIIIIZZ() {
        return this.LIZLLL;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public C2253551D2g() {
        this("推荐给朋友", "试试推荐给粉丝", "再次推荐", 1, false, 15.0d, true, 0, 0, false, 0, 0, false, false);
    }

    public C2253551D2g(String str, String str2, String str3, int i, boolean z, double d, boolean z2, int i2, int i3, boolean z3, int i4, int i5, boolean z4, boolean z5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = i;
        this.LJ = z;
        this.LJFF = d;
        this.LJI = z2;
        this.LJII = i2;
        this.LJIIIIZZ = i3;
        this.LJIIIZ = z3;
        this.LJIIJ = i4;
        this.LJIIJJI = i5;
        this.LJIIL = z4;
        this.LJIILIIL = z5;
    }
}
