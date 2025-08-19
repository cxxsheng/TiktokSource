package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0exw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113210exw {

    @SerializedName("upper_left_tag_url")
    public final String LIZ;

    @SerializedName("product_head_url")
    public final String LIZIZ;

    @SerializedName("product_name")
    public final String LIZJ;

    @SerializedName("product_price")
    public final Long LIZLLL;

    @SerializedName("price_text")
    public final String LJ;

    @SerializedName("product_schema")
    public final String LJFF;

    @SerializedName("price_tag")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113210exw)) {
            return false;
        }
        C1113210exw c1113210exw = (C1113210exw) obj;
        return Intrinsics.areEqual(this.LIZ, c1113210exw.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113210exw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113210exw.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113210exw.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113210exw.LJ) && Intrinsics.areEqual(this.LJFF, c1113210exw.LJFF) && Intrinsics.areEqual(this.LJI, c1113210exw.LJI);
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
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonCardInfo(leftTagUrl=");
        sb.append(this.LIZ);
        sb.append(", headUrl=");
        sb.append(this.LIZIZ);
        sb.append(", productName=");
        sb.append(this.LIZJ);
        sb.append(", productPrice=");
        sb.append(this.LIZLLL);
        sb.append(", priceText=");
        sb.append(this.LJ);
        sb.append(", productSchema=");
        sb.append(this.LJFF);
        sb.append(", priceTag=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1113210exw() {
        this(null, null, null, null, null, null, null);
    }

    public C1113210exw(String str, String str2, String str3, Long l, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = l;
        this.LJ = str4;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
