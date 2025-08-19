package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1639, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1639 {

    @SerializedName("show_type")
    public Integer LIZ;

    @SerializedName("tag_type")
    public final Integer LIZIZ;

    @SerializedName("text")
    public String LIZJ;

    @SerializedName("icon_url")
    public final String LIZLLL;

    @SerializedName("text_color_dark")
    public String LJ;

    @SerializedName("text_color_light")
    public final String LJFF;

    @SerializedName("bg_color_dark")
    public String LJI;

    @SerializedName("bg_color_light")
    public final String LJII;

    @SerializedName("jump_schema")
    public final String LJIIIIZZ;

    @SerializedName("high_light_text")
    public String LJIIIZ;

    @SerializedName("high_light_text_color_dark")
    public String LJIIJ;

    @SerializedName("high_light_text_color_light")
    public final String LJIIJJI;

    @SerializedName("pop_up_window")
    public final C163A LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AnonymousClass1639)) {
            return false;
        }
        AnonymousClass1639 anonymousClass1639 = (AnonymousClass1639) obj;
        return Intrinsics.areEqual(this.LIZ, anonymousClass1639.LIZ) && Intrinsics.areEqual(this.LIZIZ, anonymousClass1639.LIZIZ) && Intrinsics.areEqual(this.LIZJ, anonymousClass1639.LIZJ) && Intrinsics.areEqual(this.LIZLLL, anonymousClass1639.LIZLLL) && Intrinsics.areEqual(this.LJ, anonymousClass1639.LJ) && Intrinsics.areEqual(this.LJFF, anonymousClass1639.LJFF) && Intrinsics.areEqual(this.LJI, anonymousClass1639.LJI) && Intrinsics.areEqual(this.LJII, anonymousClass1639.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, anonymousClass1639.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, anonymousClass1639.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, anonymousClass1639.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, anonymousClass1639.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, anonymousClass1639.LJIIL);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str10 == null ? 0 : str10.hashCode())) * 31;
        C163A c163a = this.LJIIL;
        return iHashCode12 + (c163a != null ? c163a.hashCode() : 0);
    }

    public final String toString() {
        return "ExpressionIconTag(showType=" + this.LIZ + ", tagType=" + this.LIZIZ + ", text=" + this.LIZJ + ", iconUrl=" + this.LIZLLL + ", textColorDark=" + this.LJ + ", textColorLight=" + this.LJFF + ", bgColorDark=" + this.LJI + ", bgColorLight=" + this.LJII + ", schema=" + this.LJIIIIZZ + ", highText=" + this.LJIIIZ + ", highTextColorDark=" + this.LJIIJ + ", highTextColorLight=" + this.LJIIJJI + ", tagPopUpWindow=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJI;
    }

    public final String LIZIZ() {
        return this.LJII;
    }

    public final String LIZJ() {
        return this.LJIIIZ;
    }

    public final String LIZLLL() {
        return this.LJIIJ;
    }

    public final String LJ() {
        return this.LJIIJJI;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final Integer LJII() {
        return this.LIZ;
    }

    public final C163A LJIIIIZZ() {
        return this.LJIIL;
    }

    public final Integer LJIIIZ() {
        return this.LIZIZ;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final String LJIIJJI() {
        return this.LJ;
    }

    public final String LJIIL() {
        return this.LJFF;
    }

    public AnonymousClass1639() {
        this(null, null, null, "", null, "", null, "", "", null, null, "", null);
    }

    public AnonymousClass1639(Integer num, Integer num2, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, C163A c163a) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
        this.LJIIL = c163a;
    }
}
