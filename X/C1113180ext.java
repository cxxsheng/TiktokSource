package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ext, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113180ext {

    @SerializedName("price_tag")
    public final String LIZ;

    @SerializedName("price_text")
    public final String LIZIZ;

    @SerializedName("product_head_url")
    public final String LIZJ;

    @SerializedName("product_name")
    public final String LIZLLL;

    @SerializedName("product_price")
    public final Long LJ;

    @SerializedName("product_schema")
    public final String LJFF;

    @SerializedName("upper_left_tag_url")
    public final String LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1113180ext)) {
            return false;
        }
        C1113180ext c1113180ext = (C1113180ext) obj;
        return Intrinsics.areEqual(this.LIZ, c1113180ext.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1113180ext.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1113180ext.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1113180ext.LIZLLL) && Intrinsics.areEqual(this.LJ, c1113180ext.LJ) && Intrinsics.areEqual(this.LJFF, c1113180ext.LJFF) && Intrinsics.areEqual(this.LJI, c1113180ext.LJI);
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
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJI;
        return iHashCode6 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonShoppingCardSpecific(priceTag=");
        sb.append(this.LIZ);
        sb.append(", priceText=");
        sb.append(this.LIZIZ);
        sb.append(", productHeadUrl=");
        sb.append(this.LIZJ);
        sb.append(", productName=");
        sb.append(this.LIZLLL);
        sb.append(", productPrice=");
        sb.append(this.LJ);
        sb.append(", productSchema=");
        sb.append(this.LJFF);
        sb.append(", upperLeftTagUrl=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LJI;
    }

    public C1113180ext() {
        this(null, null, null, null, null, null, null);
    }

    public C1113180ext(String str, String str2, String str3, String str4, Long l, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = str5;
        this.LJI = str6;
    }
}
