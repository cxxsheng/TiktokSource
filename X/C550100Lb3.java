package X;

import O.O;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lb3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C550100Lb3 {

    @SerializedName("diamond_icon")
    public final String LIZ;

    @SerializedName("diamond_icon_dark")
    public final String LIZIZ;

    @SerializedName("diamond_text")
    public final String LIZJ;

    @SerializedName("diamond_schema")
    public final String LIZLLL;

    @SerializedName("background_color_light")
    public final String LJ;

    @SerializedName("background_color_dark")
    public final String LJFF;

    @SerializedName("text_color_light")
    public final String LJI;

    @SerializedName("text_color_dark")
    public final String LJII;

    @SerializedName("board_type")
    public final int LJIIIIZZ;

    @SerializedName("term")
    public final int LJIIIZ;

    @SerializedName("month")
    public final int LJIIJ;

    @SerializedName("first_publish_time")
    public final long LJIIJJI;
    public transient boolean LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C550100Lb3)) {
            return false;
        }
        C550100Lb3 c550100Lb3 = (C550100Lb3) obj;
        return Intrinsics.areEqual(this.LIZ, c550100Lb3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c550100Lb3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c550100Lb3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c550100Lb3.LIZLLL) && Intrinsics.areEqual(this.LJ, c550100Lb3.LJ) && Intrinsics.areEqual(this.LJFF, c550100Lb3.LJFF) && Intrinsics.areEqual(this.LJI, c550100Lb3.LJI) && Intrinsics.areEqual(this.LJII, c550100Lb3.LJII) && this.LJIIIIZZ == c550100Lb3.LJIIIIZZ && this.LJIIIZ == c550100Lb3.LJIIIZ && this.LJIIJ == c550100Lb3.LJIIJ && this.LJIIJJI == c550100Lb3.LJIIJJI && this.LJIIL == c550100Lb3.LJIIL;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        int iHashCode8 = (((((((iHashCode7 + (str8 != null ? str8.hashCode() : 0)) * 31) + this.LJIIIIZZ) * 31) + this.LJIIIZ) * 31) + this.LJIIJ) * 31;
        long j = this.LJIIJJI;
        return ((iHashCode8 + ((int) (j ^ (j >>> 32)))) * 31) + (this.LJIIL ? 1231 : 1237);
    }

    public final String toString() {
        return O.C("TopEntrance(iconUrlLight=", this.LIZ, ", iconUrlDark=", this.LIZIZ, ", text=", this.LIZJ, ", jumpSchema=", this.LIZLLL, ", bgColorLight=", this.LJ, ", bgColorDark=", this.LJFF, ", textColorLight=", this.LJI, ", textColorDark=", this.LJII, ", type=", Integer.valueOf(this.LJIIIIZZ), ", term=", Integer.valueOf(this.LJIIIZ), ", month=", Integer.valueOf(this.LJIIJ), ", publishTime=", Long.valueOf(this.LJIIJJI), ", hasDot=", Boolean.valueOf(this.LJIIL), ')');
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final int LJFF() {
        return this.LJIIJ;
    }

    public final long LJI() {
        return this.LJIIJJI;
    }

    public final int LJII() {
        return this.LJIIIZ;
    }

    public final String LJIIIIZZ() {
        return this.LIZJ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LJI;
    }

    public final int LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public C550100Lb3() {
        this(null, null, null, null, null, null, null, null, 0, 0, 0, 0L, false);
    }

    public C550100Lb3(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, int i, int i2, int i3, long j, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = i;
        this.LJIIIZ = i2;
        this.LJIIJ = i3;
        this.LJIIJJI = j;
        this.LJIIL = z;
    }
}
