package X;

import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113190exu {

    @SerializedName("bg_iphone_dark")
    public final String LIZ;

    @SerializedName("bg_iphone_light")
    public final String LIZIZ;

    @SerializedName("on_delivery_num")
    public final Long LIZJ;

    @SerializedName("order_default_desc")
    public final String LIZLLL;

    @SerializedName("order_detail")
    public final String LJ;

    @SerializedName("order_schema")
    public final String LJFF;

    @SerializedName("order_status")
    public final Long LJI;

    @SerializedName("order_status_desc")
    public final String LJII;

    @SerializedName("order_update_timestamp")
    public final Long LJIIIIZZ;

    @SerializedName("product_head_url")
    public final String LJIIIZ;

    @SerializedName("product_name")
    public final String LJIIJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113190exu)) {
            return false;
        }
        C1113190exu c1113190exu = (C1113190exu) obj;
        return Intrinsics.areEqual(this.LIZ, c1113190exu.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113190exu.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113190exu.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113190exu.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113190exu.LJ) && Intrinsics.areEqual(this.LJFF, c1113190exu.LJFF) && Intrinsics.areEqual(this.LJI, c1113190exu.LJI) && Intrinsics.areEqual(this.LJII, c1113190exu.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1113190exu.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1113190exu.LJIIIZ) && Intrinsics.areEqual(this.LJIIJ, c1113190exu.LJIIJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (l == null ? 0 : l.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Long l2 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str6 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l3 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (l3 == null ? 0 : l3.hashCode())) * 31;
        String str7 = this.LJIIIZ;
        int iHashCode10 = (iHashCode9 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJIIJ;
        return iHashCode10 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        return "LogisticsCardSpecific(bgIphoneDark=" + this.LIZ + ", bgIphoneLight=" + this.LIZIZ + ", onDeliveryNum=" + this.LIZJ + ", orderDefaultDesc=" + this.LIZLLL + ", orderDetail=" + this.LJ + ", orderSchema=" + this.LJFF + ", orderStatus=" + this.LJI + ", orderStatusDesc=" + this.LJII + ", orderUpdateTimestamp=" + this.LJIIIIZZ + ", productHeadUrl=" + this.LJIIIZ + ", productName=" + this.LJIIJ + ')';
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final Long LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LJII;
    }

    public final Long LJFF() {
        return this.LJIIIIZZ;
    }

    public final String LJI() {
        return this.LJIIIZ;
    }

    public C1113190exu() {
        this(null, null, null, null, null, null, null, null, null, null, null);
    }

    public C1113190exu(String str, String str2, Long l, String str3, String str4, String str5, Long l2, String str6, Long l3, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
        this.LIZLLL = str3;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = l2;
        this.LJII = str6;
        this.LJIIIIZZ = l3;
        this.LJIIIZ = str7;
        this.LJIIJ = str8;
    }
}
