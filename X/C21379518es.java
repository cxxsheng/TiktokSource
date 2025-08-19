package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18es, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21379518es {

    @SerializedName("bg_img_url")
    public final String LIZ;

    @SerializedName("sender_avatar")
    public final String LIZIZ;

    @SerializedName("sender_name")
    public final String LIZJ;

    @SerializedName("greeting")
    public final String LIZLLL;

    @SerializedName("reward")
    public final C1118040f5j LJ;

    @SerializedName("can_show_profit_entrance")
    public final Boolean LJFF;

    @SerializedName("profit_schema")
    public final String LJI;

    @SerializedName("profit_text")
    public final String LJII;

    @SerializedName("apply_text")
    public final String LJIIIIZZ;

    @SerializedName("apply_records")
    public final List<C1146920fqJ> LJIIIZ;

    @SerializedName("has_rp")
    public final Boolean LJIIJ;

    @SerializedName("bottom_tips")
    public final String LJIIJJI;

    @SerializedName("can_show_send_button")
    public final Boolean LJIIL;

    @SerializedName("button_text")
    public final String LJIILIIL;

    @SerializedName("jump_schema")
    public final String LJIILJJIL;

    @SerializedName("expire_text")
    public final String LJIILL;

    @SerializedName("is_cold")
    public final Boolean LJIILLIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21379518es)) {
            return false;
        }
        C21379518es c21379518es = (C21379518es) obj;
        return Intrinsics.areEqual(this.LIZ, c21379518es.LIZ) && Intrinsics.areEqual(this.LIZIZ, c21379518es.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21379518es.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21379518es.LIZLLL) && Intrinsics.areEqual(this.LJ, c21379518es.LJ) && Intrinsics.areEqual(this.LJFF, c21379518es.LJFF) && Intrinsics.areEqual(this.LJI, c21379518es.LJI) && Intrinsics.areEqual(this.LJII, c21379518es.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c21379518es.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c21379518es.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c21379518es.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c21379518es.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c21379518es.LJIIL) && Intrinsics.areEqual(this.LJIILIIL, c21379518es.LJIILIIL) && Intrinsics.areEqual(this.LJIILJJIL, c21379518es.LJIILJJIL) && Intrinsics.areEqual(this.LJIILL, c21379518es.LJIILL) && Intrinsics.areEqual(this.LJIILLIIL, c21379518es.LJIILLIIL);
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
        C1118040f5j c1118040f5j = this.LJ;
        int iHashCode5 = (iHashCode4 + (c1118040f5j == null ? 0 : c1118040f5j.hashCode())) * 31;
        Boolean bool = this.LJFF;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (str7 == null ? 0 : str7.hashCode())) * 31;
        List<C1146920fqJ> list = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool2 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        Boolean bool3 = this.LJIIL;
        int iHashCode13 = (iHashCode12 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        String str9 = this.LJIILIIL;
        int iHashCode14 = (iHashCode13 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.LJIILJJIL;
        int iHashCode15 = (iHashCode14 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.LJIILL;
        int iHashCode16 = (iHashCode15 + (str11 == null ? 0 : str11.hashCode())) * 31;
        Boolean bool4 = this.LJIILLIIL;
        return iHashCode16 + (bool4 != null ? bool4.hashCode() : 0);
    }

    public final String toString() {
        return "RedPacketDetailData(bgImgUrl=" + this.LIZ + ", senderAvatar=" + this.LIZIZ + ", senderName=" + this.LIZJ + ", greeting=" + this.LIZLLL + ", reward=" + this.LJ + ", canShowProfitEntrance=" + this.LJFF + ", profitSchema=" + this.LJI + ", profitText=" + this.LJII + ", applyText=" + this.LJIIIIZZ + ", applyRecords=" + this.LJIIIZ + ", hasRp=" + this.LJIIJ + ", bottomTips=" + this.LJIIJJI + ", canShowSendButton=" + this.LJIIL + ", buttonText=" + this.LJIILIIL + ", jumpSchema=" + this.LJIILJJIL + ", expireText=" + this.LJIILL + ", isCold=" + this.LJIILLIIL + ')';
    }

    public final List<C1146920fqJ> LIZ() {
        return this.LJIIIZ;
    }

    public final String LIZIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LJIIJJI;
    }

    public final String LJ() {
        return this.LJIILIIL;
    }

    public final Boolean LJFF() {
        return this.LJFF;
    }

    public final String LJI() {
        return this.LJIILL;
    }

    public final String LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public final String LJIIIZ() {
        return this.LJI;
    }

    public final String LJIIJ() {
        return this.LJII;
    }

    public final C1118040f5j LJIIJJI() {
        return this.LJ;
    }

    public final String LJIIL() {
        return this.LIZIZ;
    }

    public final String LJIILIIL() {
        return this.LIZJ;
    }

    public final Boolean LJIILJJIL() {
        return this.LJIILLIIL;
    }

    public C21379518es() {
        this(null, null, null, null, null, Boolean.TRUE, null, null, null, null, Boolean.FALSE, null, Boolean.TRUE, null, null, null, Boolean.FALSE);
    }

    public C21379518es(String str, String str2, String str3, String str4, C1118040f5j c1118040f5j, Boolean bool, String str5, String str6, String str7, List<C1146920fqJ> list, Boolean bool2, String str8, Boolean bool3, String str9, String str10, String str11, Boolean bool4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c1118040f5j;
        this.LJFF = bool;
        this.LJI = str5;
        this.LJII = str6;
        this.LJIIIIZZ = str7;
        this.LJIIIZ = list;
        this.LJIIJ = bool2;
        this.LJIIJJI = str8;
        this.LJIIL = bool3;
        this.LJIILIIL = str9;
        this.LJIILJJIL = str10;
        this.LJIILL = str11;
        this.LJIILLIIL = bool4;
    }
}
