package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EY, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EY {

    @SerializedName("book_id")
    public String LIZ;

    @SerializedName("book_cover")
    public String LIZIZ;

    @SerializedName("book_title")
    public String LIZJ;

    @SerializedName("comment_desc")
    public String LIZLLL;

    @SerializedName("comment_score")
    public String LJ;

    @SerializedName("score")
    public String LJFF;

    @SerializedName("author_name")
    public String LJI;

    @SerializedName("publisher")
    public String LJII;

    @SerializedName("book_desc")
    public String LJIIIIZZ;

    @SerializedName("share_type")
    public Integer LJIIIZ;

    @SerializedName("share_user")
    public String LJIIJ;

    @SerializedName("qrcode_url")
    public String LJIIJJI;

    @SerializedName("scroll_height")
    public Integer LJIIL;

    @SerializedName("book_share_template_style")
    public int LJIILIIL;

    @SerializedName("cid")
    public String LJIILJJIL;

    @SerializedName("defaultTab")
    public String LJIILL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10EY)) {
            return false;
        }
        C10EY c10ey = (C10EY) obj;
        return Intrinsics.areEqual(this.LIZ, c10ey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10ey.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10ey.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10ey.LIZLLL) && Intrinsics.areEqual(this.LJ, c10ey.LJ) && Intrinsics.areEqual(this.LJFF, c10ey.LJFF) && Intrinsics.areEqual(this.LJI, c10ey.LJI) && Intrinsics.areEqual(this.LJII, c10ey.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c10ey.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c10ey.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c10ey.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c10ey.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c10ey.LJIIL) && this.LJIILIIL == c10ey.LJIILIIL && Intrinsics.areEqual(this.LJIILJJIL, c10ey.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c10ey.LJIILL);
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
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        Integer num = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (num == null ? 0 : num.hashCode())) * 31;
        String str10 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Integer num2 = this.LJIIL;
        int iHashCode13 = (((iHashCode12 + (num2 == null ? 0 : num2.hashCode())) * 31) + this.LJIILIIL) * 31;
        String str12 = this.LJIILJJIL;
        int iHashCode14 = (iHashCode13 + (str12 == null ? 0 : str12.hashCode())) * 31;
        String str13 = this.LJIILL;
        return iHashCode14 + (str13 != null ? str13.hashCode() : 0);
    }

    public final String toString() {
        return "BookDetail(bookId=" + this.LIZ + ", bookCover=" + this.LIZIZ + ", bookTitle=" + this.LIZJ + ", commentDesc=" + this.LIZLLL + ", commentScore=" + this.LJ + ", score=" + this.LJFF + ", authorName=" + this.LJI + ", publisher=" + this.LJII + ", bookDesc=" + this.LJIIIIZZ + ", shareType=" + this.LJIIIZ + ", shareUser=" + this.LJIIJ + ", qrcodeUrl=" + this.LJIIJJI + ", scrollHeight=" + this.LJIIL + ", templateStyle=" + this.LJIILIIL + ", cid=" + this.LJIILJJIL + ", defaultTab=" + this.LJIILL + ')';
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJIIIIZZ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJIILJJIL;
    }

    public final String LJI() {
        return this.LJIILL;
    }

    public final Integer LJII() {
        return this.LJIIL;
    }

    public final void LJIIJJI() {
        this.LJIILL = UGCMonitor.EVENT_COMMENT;
    }

    public C10EY() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, 476, 0, null, UGCMonitor.TYPE_VIDEO);
    }

    public final void LJIIIIZZ(String str) {
        this.LJIILJJIL = str;
    }

    public final void LJIIIZ(String str) {
        this.LIZLLL = str;
    }

    public final void LJIIJ(String str) {
        this.LJ = str;
    }

    public final void LJIIL(Integer num) {
        this.LJIIL = num;
    }

    public final void LJIILIIL(Integer num) {
        this.LJIIIZ = num;
    }

    public final void LJIILJJIL(String str) {
        this.LJIIJ = str;
    }

    public static C10EY LIZ(C10EY c10ey) {
        return new C10EY(c10ey.LIZ, c10ey.LIZIZ, c10ey.LIZJ, c10ey.LIZLLL, c10ey.LJ, c10ey.LJFF, c10ey.LJI, c10ey.LJII, c10ey.LJIIIIZZ, c10ey.LJIIIZ, c10ey.LJIIJ, c10ey.LJIIJJI, c10ey.LJIIL, c10ey.LJIILIIL, c10ey.LJIILJJIL, c10ey.LJIILL);
    }

    public C10EY(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, Integer num, String str10, String str11, Integer num2, int i, String str12, String str13) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
        this.LJIIIIZZ = str9;
        this.LJIIIZ = num;
        this.LJIIJ = str10;
        this.LJIIJJI = str11;
        this.LJIIL = num2;
        this.LJIILIIL = i;
        this.LJIILJJIL = str12;
        this.LJIILL = str13;
    }
}
