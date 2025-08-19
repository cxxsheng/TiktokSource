package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113200exv {

    @SerializedName("product_head_url")
    public final String LIZ;

    @SerializedName("product_name")
    public final String LIZIZ;

    @SerializedName("order_status_desc")
    public final String LIZJ;

    @SerializedName("order_detail")
    public final String LIZLLL;

    @SerializedName("order_schema")
    public final String LJ;

    @SerializedName("order_update_timestamp")
    public final long LJFF;

    @SerializedName("order_status")
    public final long LJI;

    @SerializedName("order_default_desc")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113200exv)) {
            return false;
        }
        C1113200exv c1113200exv = (C1113200exv) obj;
        return Intrinsics.areEqual(this.LIZ, c1113200exv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113200exv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113200exv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113200exv.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113200exv.LJ) && this.LJFF == c1113200exv.LJFF && this.LJI == c1113200exv.LJI && Intrinsics.areEqual(this.LJII, c1113200exv.LJII);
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
        int iHashCode5 = str5 == null ? 0 : str5.hashCode();
        long j = this.LJFF;
        int i = (((iHashCode4 + iHashCode5) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str6 = this.LJII;
        return i2 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogisticsModule(productHeadUrl=");
        sb.append(this.LIZ);
        sb.append(", productName=");
        sb.append(this.LIZIZ);
        sb.append(", orderStatusDesc=");
        sb.append(this.LIZJ);
        sb.append(", orderDetail=");
        sb.append(this.LIZLLL);
        sb.append(", orderSchema=");
        sb.append(this.LJ);
        sb.append(", orderUpdateTimestamp=");
        sb.append(this.LJFF);
        sb.append(", orderStatus=");
        sb.append(this.LJI);
        sb.append(", orderDefaultDesc=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1113200exv() {
        this(null, null, null, null, null, 0L, 0L, null);
    }

    public C1113200exv(String str, String str2, String str3, String str4, String str5, long j, long j2, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = str6;
    }
}
