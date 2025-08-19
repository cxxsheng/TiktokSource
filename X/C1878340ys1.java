package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ys1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878340ys1 {

    @SerializedName("prefix_icon_width")
    public final Integer LIZ;

    @SerializedName("prefix_icon_height")
    public final Integer LIZIZ;

    @SerializedName("suffix_icon_height")
    public final Integer LIZJ;

    @SerializedName("suffix_icon_width")
    public final Integer LIZLLL;

    @SerializedName("tag_length")
    public final Integer LJ;

    @SerializedName("tag_height")
    public final Integer LJFF;

    @SerializedName("text_font_color")
    public final String LJI;

    @SerializedName("text_bg_color")
    public final String LJII;

    @SerializedName("tag_url")
    public final String LJIIIIZZ;

    @SerializedName("text_content")
    public final String LJIIIZ;

    @SerializedName("suffix_icon_url")
    public final String LJIIJ;

    @SerializedName("prefix_icon_padding_right")
    public final Integer LJIIJJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1878340ys1)) {
            return false;
        }
        C1878340ys1 c1878340ys1 = (C1878340ys1) obj;
        return Intrinsics.areEqual(this.LIZ, c1878340ys1.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1878340ys1.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1878340ys1.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1878340ys1.LIZLLL) && Intrinsics.areEqual(this.LJ, c1878340ys1.LJ) && Intrinsics.areEqual(this.LJFF, c1878340ys1.LJFF) && Intrinsics.areEqual(this.LJI, c1878340ys1.LJI) && Intrinsics.areEqual(this.LJII, c1878340ys1.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1878340ys1.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1878340ys1.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1878340ys1.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1878340ys1.LJIIJJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num6 == null ? 0 : num6.hashCode())) * 31;
        String str = this.LJI;
        int iHashCode7 = (iHashCode6 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num7 = this.LJIIJJI;
        return iHashCode11 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        return "PoiRankStyle(prefixIconWidth=" + this.LIZ + ", prefixIconHeight=" + this.LIZIZ + ", suffixIconHeight=" + this.LIZJ + ", suffixIconWidth=" + this.LIZLLL + ", tagLength=" + this.LJ + ", tagHeight=" + this.LJFF + ", textFontColor=" + this.LJI + ", textBgColor=" + this.LJII + ", tagUrl=" + this.LJIIIIZZ + ", textContent=" + this.LJIIIZ + ", suffixIconUrl=" + this.LJIIJ + ", prefixIconPaddingRight=" + this.LJIIJJI + ')';
    }

    public final Integer LIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZIZ() {
        return this.LJIIJJI;
    }

    public final Integer LIZJ() {
        return this.LIZ;
    }

    public final Integer LIZLLL() {
        return this.LIZJ;
    }

    public final String LJ() {
        return this.LJIIJ;
    }

    public final Integer LJFF() {
        return this.LIZLLL;
    }

    public final Integer LJI() {
        return this.LJFF;
    }

    public final Integer LJII() {
        return this.LJ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public final String LJIIIZ() {
        return this.LJII;
    }

    public final String LJIIJ() {
        return this.LJIIIZ;
    }

    public final String LJIIJJI() {
        return this.LJI;
    }

    public C1878340ys1(Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, String str, String str2, String str3, String str4, String str5, Integer num7) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = num3;
        this.LIZLLL = num4;
        this.LJ = num5;
        this.LJFF = num6;
        this.LJI = str;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = str4;
        this.LJIIJ = str5;
        this.LJIIJJI = num7;
    }
}
