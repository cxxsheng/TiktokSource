package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oH5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1471040oH5 {

    @SerializedName("schema")
    public final String LIZ;

    @SerializedName("defaultTitle")
    public final String LIZIZ;

    @SerializedName("defaultCoverURL")
    public final String LIZJ;

    @SerializedName("customizedTitle")
    public final String LIZLLL;

    @SerializedName("customizedCoverURL")
    public final String LJ;

    @SerializedName("lastPassImg")
    public final String LJFF;

    @SerializedName("sourcePage")
    public final String LJI;

    @SerializedName("status")
    public final long LJII;

    @SerializedName("createInfo")
    public final String LJIIIIZZ;

    @SerializedName("productInfo")
    public final C1471060oH7 LJIIIZ;

    @SerializedName("sellingPoint")
    public final String LJIIJ;

    @SerializedName("preSetCardURL")
    public final String LJIIJJI;

    @SerializedName("textPosterURL")
    public final String LJIIL;

    @SerializedName("textPosterTitle")
    public final String LJIILIIL;

    @SerializedName("screenShotURL")
    public final String LJIILJJIL;

    @SerializedName("customizedCoverType")
    public final int LJIILL;

    @SerializedName("selectCoverType")
    public final int LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1471040oH5)) {
            return false;
        }
        C1471040oH5 c1471040oH5 = (C1471040oH5) obj;
        return Intrinsics.areEqual(this.LIZ, c1471040oH5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1471040oH5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1471040oH5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1471040oH5.LIZLLL) && Intrinsics.areEqual(this.LJ, c1471040oH5.LJ) && Intrinsics.areEqual(this.LJFF, c1471040oH5.LJFF) && Intrinsics.areEqual(this.LJI, c1471040oH5.LJI) && this.LJII == c1471040oH5.LJII && Intrinsics.areEqual(this.LJIIIIZZ, c1471040oH5.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1471040oH5.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1471040oH5.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1471040oH5.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1471040oH5.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c1471040oH5.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c1471040oH5.LJIILJJIL) && this.LJIILL == c1471040oH5.LJIILL && this.LJIILLIIL == c1471040oH5.LJIILLIIL;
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
        int iHashCode7 = str7 == null ? 0 : str7.hashCode();
        long j = this.LJII;
        int i = (((iHashCode6 + iHashCode7) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str8 = this.LJIIIIZZ;
        int iHashCode8 = (i + (str8 == null ? 0 : str8.hashCode())) * 31;
        C1471060oH7 c1471060oH7 = this.LJIIIZ;
        int iHashCode9 = (iHashCode8 + (c1471060oH7 == null ? 0 : c1471060oH7.hashCode())) * 31;
        String str9 = this.LJIIJ;
        int iHashCode10 = (iHashCode9 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIIJJI;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIL;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.LJIILIIL;
        int iHashCode13 = (iHashCode12 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILJJIL;
        return ((((iHashCode13 + (str13 != null ? str13.hashCode() : 0)) * 31) + this.LJIILL) * 31) + this.LJIILLIIL;
    }

    public final String toString() {
        return "MemoryShelfCardInfo(schema=" + this.LIZ + ", defaultTitle=" + this.LIZIZ + ", defaultCoverUrl=" + this.LIZJ + ", customizedTitle=" + this.LIZLLL + ", customizedCoverUrl=" + this.LJ + ", lastPassCoverUrl=" + this.LJFF + ", sourcePage=" + this.LJI + ", status=" + this.LJII + ", createInfo=" + this.LJIIIIZZ + ", productInfo=" + this.LJIIIZ + ", sellingPoint=" + this.LJIIJ + ", presetCardUrl=" + this.LJIIJJI + ", textPosterUrl=" + this.LJIIL + ", textPosterTitle=" + this.LJIILIIL + ", screenshotUrl=" + this.LJIILJJIL + ", customizedCoverType=" + this.LJIILL + ", selectedCoverType=" + this.LJIILLIIL + ')';
    }

    public C1471040oH5() {
        this(null, null, null, null, null, null, null, 0L, null, null, null, null, null, null, null, 0, 0);
    }

    public C1471040oH5(String str, String str2, String str3, String str4, String str5, String str6, String str7, long j, String str8, C1471060oH7 c1471060oH7, String str9, String str10, String str11, String str12, String str13, int i, int i2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = j;
        this.LJIIIIZZ = str8;
        this.LJIIIZ = c1471060oH7;
        this.LJIIJ = str9;
        this.LJIIJJI = str10;
        this.LJIIL = str11;
        this.LJIILIIL = str12;
        this.LJIILJJIL = str13;
        this.LJIILL = i;
        this.LJIILLIIL = i2;
    }
}
