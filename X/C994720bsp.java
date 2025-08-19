package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bsp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C994720bsp {

    @SerializedName("coupon_id")
    public String LIZ;

    @SerializedName("coupon_type")
    public String LIZIZ;

    @SerializedName("coupon_desc")
    public String LIZJ;

    @SerializedName("ticket_id")
    public Long LIZLLL;

    @SerializedName("trans_coupon_data")
    public String LJ;

    @SerializedName("amount")
    public Integer LJFF;

    @SerializedName("bar_amount")
    public Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C994720bsp)) {
            return false;
        }
        C994720bsp c994720bsp = (C994720bsp) obj;
        return Intrinsics.areEqual(this.LIZ, c994720bsp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c994720bsp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c994720bsp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c994720bsp.LIZLLL) && Intrinsics.areEqual(this.LJ, c994720bsp.LJ) && Intrinsics.areEqual(this.LJFF, c994720bsp.LJFF) && Intrinsics.areEqual(this.LJI, c994720bsp.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        String str4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJI;
        return iHashCode6 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CouponInfo(couponId=");
        sb.append(this.LIZ);
        sb.append(", couponType=");
        sb.append(this.LIZIZ);
        sb.append(", couponDesc=");
        sb.append(this.LIZJ);
        sb.append(", ticketId=");
        sb.append(this.LIZLLL);
        sb.append(", transCouponData=");
        sb.append(this.LJ);
        sb.append(", amount=");
        sb.append(this.LJFF);
        sb.append(", barAmount=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LJFF;
    }

    public final Integer LIZIZ() {
        return this.LJI;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Long LJFF() {
        return this.LIZLLL;
    }

    public final String LJI() {
        return this.LJ;
    }

    public C994720bsp() {
        this(null, null, null, null, null, null, null);
    }

    public final void LJII(Long l) {
        this.LIZLLL = l;
    }

    public C994720bsp(String str, String str2, String str3, Long l, String str4, Integer num, Integer num2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = str4;
        this.LJFF = num;
        this.LJI = num2;
    }
}
