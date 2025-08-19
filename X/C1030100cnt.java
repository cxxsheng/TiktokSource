package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cnt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030100cnt {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("effective_min_price")
    public final C01X8 LIZIZ;

    @SerializedName("discount_min_price_text")
    public final C01X8 LIZJ;

    @SerializedName("in_hand_price")
    public final C01X8 LIZLLL;

    @SerializedName("button_text")
    public final String LJ;

    @SerializedName("coupon_info")
    public final String LJFF;

    @SerializedName("top_title")
    public final String LJI;

    @SerializedName("goods_title")
    public final String LJII;

    @SerializedName("price_label")
    public final String LJIIIIZZ;

    @SerializedName("discount_text")
    public final String LJIIIZ;

    @SerializedName("cross_line_price")
    public final C01X8 LJIIJ;

    @SerializedName("sale_desc")
    public final String LJIIJJI;

    @SerializedName("coupon_label_tag")
    public final String LJIIL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030100cnt)) {
            return false;
        }
        C1030100cnt c1030100cnt = (C1030100cnt) obj;
        return Intrinsics.areEqual(this.LIZ, c1030100cnt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1030100cnt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030100cnt.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030100cnt.LIZLLL) && Intrinsics.areEqual(this.LJ, c1030100cnt.LJ) && Intrinsics.areEqual(this.LJFF, c1030100cnt.LJFF) && Intrinsics.areEqual(this.LJI, c1030100cnt.LJI) && Intrinsics.areEqual(this.LJII, c1030100cnt.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1030100cnt.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1030100cnt.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1030100cnt.LJIIJ) && Intrinsics.areEqual(this.LJIIJJI, c1030100cnt.LJIIJJI) && Intrinsics.areEqual(this.LJIIL, c1030100cnt.LJIIL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C01X8 c01x8 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c01x8 == null ? 0 : c01x8.hashCode())) * 31;
        C01X8 c01x82 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c01x82 == null ? 0 : c01x82.hashCode())) * 31;
        C01X8 c01x83 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c01x83 == null ? 0 : c01x83.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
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
        C01X8 c01x84 = this.LJIIJ;
        int iHashCode11 = (iHashCode10 + (c01x84 == null ? 0 : c01x84.hashCode())) * 31;
        String str8 = this.LJIIJJI;
        int iHashCode12 = (iHashCode11 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.LJIIL;
        return iHashCode12 + (str9 != null ? str9.hashCode() : 0);
    }

    public final String toString() {
        return "CardTextDetail(title=" + this.LIZ + ", effectiveMinPrice=" + this.LIZIZ + ", discountMinPrice=" + this.LIZJ + ", inHandPrice=" + this.LIZLLL + ", buttonText=" + this.LJ + ", couponInfo=" + this.LJFF + ", topTitle=" + this.LJI + ", goodsTitle=" + this.LJII + ", priceLabel=" + this.LJIIIIZZ + ", discountText=" + this.LJIIIZ + ", crossLinePrice=" + this.LJIIJ + ", saleDesc=" + this.LJIIJJI + ", couponLabelTag=" + this.LJIIL + ')';
    }

    public final String LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public C1030100cnt() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1030100cnt(String str, C01X8 c01x8, C01X8 c01x82, C01X8 c01x83, String str2, String str3, String str4, String str5, String str6, String str7, C01X8 c01x84, String str8, String str9) {
        this.LIZ = str;
        this.LIZIZ = c01x8;
        this.LIZJ = c01x82;
        this.LIZLLL = c01x83;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = str5;
        this.LJIIIIZZ = str6;
        this.LJIIIZ = str7;
        this.LJIIJ = c01x84;
        this.LJIIJJI = str8;
        this.LJIIL = str9;
    }
}
