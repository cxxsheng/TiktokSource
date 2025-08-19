package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zm0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1913050zm0 {

    @SerializedName("x")
    public final String LIZ;

    @SerializedName("y")
    public final String LIZIZ;

    @SerializedName("width")
    public final String LIZJ;

    @SerializedName("height")
    public final String LIZLLL;

    @SerializedName("wh_ratio")
    public final float LJ;

    @SerializedName("gradient_direction")
    public final int LJFF;

    @SerializedName("item_color")
    public final List<String> LJI;

    @SerializedName("item_corner")
    public final int LJII;

    @SerializedName("repeat_margin_x")
    public final String LJIIIIZZ;

    @SerializedName("repeat_margin_y")
    public final String LJIIIZ;

    @SerializedName("repeat_times")
    public final int LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1913050zm0)) {
            return false;
        }
        C1913050zm0 c1913050zm0 = (C1913050zm0) obj;
        return Intrinsics.areEqual(this.LIZ, c1913050zm0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1913050zm0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1913050zm0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1913050zm0.LIZLLL) && Float.compare(this.LJ, c1913050zm0.LJ) == 0 && this.LJFF == c1913050zm0.LJFF && Intrinsics.areEqual(this.LJI, c1913050zm0.LJI) && this.LJII == c1913050zm0.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1913050zm0.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1913050zm0.LJIIIZ) && this.LJIIJ == c1913050zm0.LJIIJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (((((iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31) + Float.floatToIntBits(this.LJ)) * 31) + this.LJFF) * 31;
        List<String> list = this.LJI;
        int iHashCode5 = (((iHashCode4 + (list == null ? 0 : list.hashCode())) * 31) + this.LJII) * 31;
        String str5 = this.LJIIIIZZ;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIZ;
        return ((iHashCode6 + (str6 != null ? str6.hashCode() : 0)) * 31) + this.LJIIJ;
    }

    public final String toString() {
        return "SkeletonItemModel(x=" + this.LIZ + ", y=" + this.LIZIZ + ", width=" + this.LIZJ + ", height=" + this.LIZLLL + ", wh_ratio=" + this.LJ + ", gradientDirection=" + this.LJFF + ", itemBgColor=" + this.LJI + ", itemCorner=" + this.LJII + ", repeatMarginX=" + this.LJIIIIZZ + ", repeatMarginY=" + this.LJIIIZ + ", repeatTimes=" + this.LJIIJ + ')';
    }

    public final int LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final List<String> LIZJ() {
        return this.LJI;
    }

    public final int LIZLLL() {
        return this.LJII;
    }

    public final String LJ() {
        return this.LJIIIIZZ;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final int LJI() {
        return this.LJIIJ;
    }

    public final float LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LIZ;
    }

    public final String LJIIJ() {
        return this.LIZIZ;
    }

    public C1913050zm0() {
        this(null, null, null, null, 0.0f, 1, null, 0, null, null, 0);
    }

    public C1913050zm0(String str, String str2, String str3, String str4, float f, int i, List<String> list, int i2, String str5, String str6, int i3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = f;
        this.LJFF = i;
        this.LJI = list;
        this.LJII = i2;
        this.LJIIIIZZ = str5;
        this.LJIIIZ = str6;
        this.LJIIJ = i3;
    }
}
