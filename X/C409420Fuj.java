package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fuj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409420Fuj {

    @SerializedName("media_type")
    public final Integer LIZ;

    @SerializedName("id")
    public final String LIZIZ;

    @SerializedName("word")
    public final String LIZJ;

    @SerializedName("hot_value")
    public final Long LIZLLL;

    @SerializedName("hot_tag")
    public final Integer LJ;

    @SerializedName("schema")
    public final String LJFF;

    @SerializedName("cover_url")
    public final String LJI;

    @SerializedName("tag_pic")
    public final String LJII;

    @SerializedName("tag_word")
    public final String LJIIIIZZ;

    @SerializedName("word_font_color_light")
    public final String LJIIIZ;

    @SerializedName("word_font_color_dark")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409420Fuj)) {
            return false;
        }
        C409420Fuj c409420Fuj = (C409420Fuj) obj;
        return Intrinsics.areEqual(this.LIZ, c409420Fuj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c409420Fuj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c409420Fuj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c409420Fuj.LIZLLL) && Intrinsics.areEqual(this.LJ, c409420Fuj.LJ) && Intrinsics.areEqual(this.LJFF, c409420Fuj.LJFF) && Intrinsics.areEqual(this.LJI, c409420Fuj.LJI) && Intrinsics.areEqual(this.LJII, c409420Fuj.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c409420Fuj.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c409420Fuj.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c409420Fuj.LJIIJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "HotWordFyp(mediaType=" + this.LIZ + ", id=" + this.LIZIZ + ", word=" + this.LIZJ + ", hotValue=" + this.LIZLLL + ", hotTag=" + this.LJ + ", schema=" + this.LJFF + ", coverUrl=" + this.LJI + ", tagPic=" + this.LJII + ", tagWord=" + this.LJIIIIZZ + ", wordFontColorLight=" + this.LJIIIZ + ", wordFontColorDark=" + this.LJIIJ + ')';
    }

    public final Integer LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C409420Fuj() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C409420Fuj(Integer num, String str, String str2, Long l, Integer num2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l;
        this.LJ = num2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
    }
}
