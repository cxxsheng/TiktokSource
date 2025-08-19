package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cMo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1013310cMo {

    @SerializedName("icon")
    public final String LIZ;

    @SerializedName("title_color")
    public final String LIZIZ;

    @SerializedName("tag_color")
    public final String LIZJ;

    @SerializedName("bg_color")
    public final String LIZLLL;

    @SerializedName("height")
    public final int LJ;

    @SerializedName("circular_angle")
    public final int LJFF;

    @SerializedName("title_size")
    public final int LJI;

    @SerializedName("tag_size")
    public final int LJII;

    @SerializedName("delimiter")
    public final int LJIIIIZZ;

    @SerializedName("bold")
    public final int LJIIIZ;

    @SerializedName("icon_size")
    public final int LJIIJ;

    @SerializedName("space_left")
    public final int LJIIJJI;

    @SerializedName("space_middle")
    public final int LJIIL;

    @SerializedName("space_right")
    public final int LJIILIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1013310cMo)) {
            return false;
        }
        C1013310cMo c1013310cMo = (C1013310cMo) obj;
        return Intrinsics.areEqual(this.LIZ, c1013310cMo.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1013310cMo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1013310cMo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1013310cMo.LIZLLL) && this.LJ == c1013310cMo.LJ && this.LJFF == c1013310cMo.LJFF && this.LJI == c1013310cMo.LJI && this.LJII == c1013310cMo.LJII && this.LJIIIIZZ == c1013310cMo.LJIIIIZZ && this.LJIIIZ == c1013310cMo.LJIIIZ && this.LJIIJ == c1013310cMo.LJIIJ && this.LJIIJJI == c1013310cMo.LJIIJJI && this.LJIIL == c1013310cMo.LJIIL && this.LJIILIIL == c1013310cMo.LJIILIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return ((((((((((((((((((((iHashCode3 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJ) * 31) + this.LJFF) * 31) + this.LJI) * 31) + this.LJII) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31) + this.LJIIJJI) * 31) + this.LJIIL) * 31) + this.LJIILIIL;
    }

    public final String toString() {
        return "AnchorNewStyleConfig(icon=" + this.LIZ + ", titleColor=" + this.LIZIZ + ", tagColor=" + this.LIZJ + ", bgColor=" + this.LIZLLL + ", height=" + this.LJ + ", circularAngle=" + this.LJFF + ", titleSize=" + this.LJI + ", tagSize=" + this.LJII + ", delimiter=" + this.LJIIIIZZ + ", bold=" + this.LJIIIZ + ", iconSize=" + this.LJIIJ + ", spaceLeft=" + this.LJIIJJI + ", spaceMiddle=" + this.LJIIL + ", spaceRight=" + this.LJIILIIL + ')';
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJIIIZ;
    }

    public final int LIZLLL() {
        return this.LJFF;
    }

    public final int LJ() {
        return this.LJIIIIZZ;
    }

    public final int LJFF() {
        return this.LJ;
    }

    public final String LJI() {
        return this.LIZ;
    }

    public final int LJII() {
        return this.LJIIJ;
    }

    public final int LJIIIIZZ() {
        return this.LJIIJJI;
    }

    public final int LJIIIZ() {
        return this.LJIIL;
    }

    public final int LJIIJ() {
        return this.LJIILIIL;
    }

    public final String LJIIJJI() {
        return this.LIZJ;
    }

    public final int LJIIL() {
        return this.LJII;
    }

    public final String LJIILIIL() {
        return this.LIZIZ;
    }

    public final int LJIILJJIL() {
        return this.LJI;
    }

    public C1013310cMo() {
        this(null, null, null, null, 28, 4, 13, 13, 2, 1, 20, 4, 6, 6);
    }

    public static C1013310cMo LIZ(C1013310cMo c1013310cMo, int i, int i2) {
        return new C1013310cMo(c1013310cMo.LIZ, c1013310cMo.LIZIZ, c1013310cMo.LIZJ, c1013310cMo.LIZLLL, c1013310cMo.LJ, c1013310cMo.LJFF, c1013310cMo.LJI, c1013310cMo.LJII, c1013310cMo.LJIIIIZZ, i, c1013310cMo.LJIIJ, c1013310cMo.LJIIJJI, i2, c1013310cMo.LJIILIIL);
    }

    public C1013310cMo(String str, String str2, String str3, String str4, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = i;
        this.LJFF = i2;
        this.LJI = i3;
        this.LJII = i4;
        this.LJIIIIZZ = i5;
        this.LJIIIZ = i6;
        this.LJIIJ = i7;
        this.LJIIJJI = i8;
        this.LJIIL = i9;
        this.LJIILIIL = i10;
    }
}
