package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D97, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D97 {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("strategy")
    public int LIZIZ;

    @SerializedName("freq_hours")
    public double LIZJ;

    @SerializedName("show_count")
    public int LIZLLL;

    @SerializedName("show_user_count")
    public int LJ;

    @SerializedName("exit_count")
    public int LJFF;

    @SerializedName("exit_hours")
    public double LJI;

    @SerializedName("change_color")
    public boolean LJII;

    @SerializedName("show_avatar")
    public boolean LJIIIIZZ;

    @SerializedName("show_active")
    public boolean LJIIIZ;

    @SerializedName("test_all_show")
    public boolean LJIIJ;

    @SerializedName("active_level_filter")
    public List<Integer> LJIIJJI;

    @SerializedName("replace_bottom_bar")
    public boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1D97)) {
            return false;
        }
        C1D97 c1d97 = (C1D97) obj;
        return this.LIZ == c1d97.LIZ && this.LIZIZ == c1d97.LIZIZ && Double.compare(this.LIZJ, c1d97.LIZJ) == 0 && this.LIZLLL == c1d97.LIZLLL && this.LJ == c1d97.LJ && this.LJFF == c1d97.LJFF && Double.compare(this.LJI, c1d97.LJI) == 0 && this.LJII == c1d97.LJII && this.LJIIIIZZ == c1d97.LJIIIIZZ && this.LJIIIZ == c1d97.LJIIIZ && this.LJIIJ == c1d97.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1d97.LJIIJJI) && this.LJIIL == c1d97.LJIIL;
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZJ);
        int i2 = (((((((i + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31) + this.LIZLLL) * 31) + this.LJ) * 31) + this.LJFF) * 31;
        long jDoubleToLongBits2 = Double.doubleToLongBits(this.LJI);
        int i3 = (((((((((i2 + ((int) (jDoubleToLongBits2 ^ (jDoubleToLongBits2 >>> 32)))) * 31) + (this.LJII ? 1231 : 1237)) * 31) + (this.LJIIIIZZ ? 1231 : 1237)) * 31) + (this.LJIIIZ ? 1231 : 1237)) * 31) + (this.LJIIJ ? 1231 : 1237)) * 31;
        List<Integer> list = this.LJIIJJI;
        return ((i3 + (list == null ? 0 : list.hashCode())) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return "IMFeedShareGuideBarConfig(enabled=" + this.LIZ + ", strategy=" + this.LIZIZ + ", freqHours=" + this.LIZJ + ", showCount=" + this.LIZLLL + ", showUserCount=" + this.LJ + ", exitCount=" + this.LJFF + ", exitHours=" + this.LJI + ", changeColor=" + this.LJII + ", showAvatar=" + this.LJIIIIZZ + ", showActive=" + this.LJIIIZ + ", testAllShow=" + this.LJIIJ + ", activeLevelFilter=" + this.LJIIJJI + ", replaceBottomBar=" + this.LJIIL + ')';
    }

    public final List<Integer> LIZ() {
        return this.LJIIJJI;
    }

    public final boolean LIZIZ() {
        return this.LJII;
    }

    public final boolean LIZJ() {
        return this.LIZ;
    }

    public final double LIZLLL() {
        return this.LJI;
    }

    public final double LJ() {
        return this.LIZJ;
    }

    public final boolean LJFF() {
        return this.LJIIIZ;
    }

    public final boolean LJI() {
        return this.LJIIIIZZ;
    }

    public final int LJII() {
        return this.LIZLLL;
    }

    public final int LJIIIIZZ() {
        return this.LJ;
    }

    public final int LJIIIZ() {
        return this.LIZIZ;
    }

    public final boolean LJIIJ() {
        return this.LJIIJ;
    }

    public C1D97() {
        this(false, 2, 3.0d, 4, 3, 12, -1.0d, false, true, false, false, CollectionsKt__CollectionsKt.mutableListOf(1, 2, -1), false);
    }

    public C1D97(boolean z, int i, double d, int i2, int i3, int i4, double d2, boolean z2, boolean z3, boolean z4, boolean z5, List<Integer> list, boolean z6) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = d;
        this.LIZLLL = i2;
        this.LJ = i3;
        this.LJFF = i4;
        this.LJI = d2;
        this.LJII = z2;
        this.LJIIIIZZ = z3;
        this.LJIIIZ = z4;
        this.LJIIJ = z5;
        this.LJIIJJI = list;
        this.LJIIL = z6;
    }
}
