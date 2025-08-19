package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fqv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1147300fqv {

    @SerializedName("popup_type")
    public final int LIZ;

    @SerializedName("head_text")
    public final String LIZIZ;

    @SerializedName("middle_text")
    public final String LIZJ;

    @SerializedName("button_text")
    public final String LIZLLL;

    @SerializedName("button_type")
    public final int LJ;

    @SerializedName("button_schema")
    public final String LJFF;

    @SerializedName("left_text")
    public final String LJI;

    @SerializedName("right_text")
    public final String LJII;

    @SerializedName("foot_text")
    public final String LJIIIIZZ;

    @SerializedName("foot_schema")
    public final String LJIIIZ;

    @SerializedName("total_num")
    public final int LJIIJ;

    @SerializedName("task_key")
    public final String LJIIJJI;

    @SerializedName("desc_text")
    public final String LJIIL;

    @SerializedName("v2_head_text")
    public final String LJIILIIL;

    @SerializedName("emoji_list")
    public final List<C0CYI> LJIILJJIL;

    @SerializedName("user_status")
    public final int LJIILL;

    @SerializedName("model_type")
    public final int LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1147300fqv)) {
            return false;
        }
        C1147300fqv c1147300fqv = (C1147300fqv) obj;
        return this.LIZ == c1147300fqv.LIZ && Intrinsics.areEqual(this.LIZIZ, c1147300fqv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1147300fqv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1147300fqv.LIZLLL) && this.LJ == c1147300fqv.LJ && Intrinsics.areEqual(this.LJFF, c1147300fqv.LJFF) && Intrinsics.areEqual(this.LJI, c1147300fqv.LJI) && Intrinsics.areEqual(this.LJII, c1147300fqv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1147300fqv.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1147300fqv.LJIIIZ) && this.LJIIJ == c1147300fqv.LJIIJ && Intrinsics.areEqual(this.LJIIJJI, c1147300fqv.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1147300fqv.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1147300fqv.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1147300fqv.LJIILJJIL) && this.LJIILL == c1147300fqv.LJIILL && this.LJIILLIIL == c1147300fqv.LJIILLIIL;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (((iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.LJ) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIIZ;
        int iHashCode8 = (((iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31) + this.LJIIJ) * 31;
        String str9 = this.LJIIJJI;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIL;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILIIL;
        return ((((((iHashCode10 + (str11 != null ? str11.hashCode() : 0)) * 31) + this.LJIILJJIL.hashCode()) * 31) + this.LJIILL) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "PublishRedPacketStatusData(popupType=" + this.LIZ + ", headText=" + this.LIZIZ + ", middleText=" + this.LIZJ + ", buttonText=" + this.LIZLLL + ", buttonType=" + this.LJ + ", buttonSchema=" + this.LJFF + ", leftText=" + this.LJI + ", rightText=" + this.LJII + ", footText=" + this.LJIIIIZZ + ", footSchema=" + this.LJIIIZ + ", totalNum=" + this.LJIIJ + ", taskKey=" + this.LJIIJJI + ", descText=" + this.LJIIL + ", headTextV2=" + this.LJIILIIL + ", emojiList=" + this.LJIILJJIL + ", userStatus=" + this.LJIILL + ", modelType=" + this.LJIILLIIL + ')';
    }

    public final String LIZ() {
        return this.LJFF;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final int LIZJ() {
        return this.LJ;
    }

    public final String LIZLLL() {
        return this.LJIIL;
    }

    public final List<C0CYI> LJ() {
        return this.LJIILJJIL;
    }

    public final String LJFF() {
        return this.LJIIIZ;
    }

    public final String LJI() {
        return this.LJIIIIZZ;
    }

    public final String LJII() {
        return this.LIZIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIILIIL;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public final String LJIIJ() {
        return this.LIZJ;
    }

    public final int LJIIJJI() {
        return this.LJIILLIIL;
    }

    public final int LJIIL() {
        return this.LIZ;
    }

    public final String LJIILIIL() {
        return this.LJII;
    }

    public final int LJIILJJIL() {
        return this.LJIIJ;
    }

    public final int LJIILL() {
        return this.LJIILL;
    }

    public C1147300fqv(int i, String str, String str2, String str3, int i2, String str4, String str5, String str6, String str7, String str8, int i3, String str9, String str10, String str11, List<C0CYI> emojiList, int i4, int i5) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = i2;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = str8;
        this.LJIIJ = i3;
        this.LJIIJJI = str9;
        this.LJIIL = str10;
        this.LJIILIIL = str11;
        this.LJIILJJIL = emojiList;
        this.LJIILL = i4;
        this.LJIILLIIL = i5;
    }
}
