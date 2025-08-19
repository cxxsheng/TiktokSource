package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DAp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C339000DAp {

    @SerializedName("sku_id")
    public final String LIZ;

    @SerializedName("price")
    public final Long LIZIZ;

    @SerializedName("price_header")
    public final String LIZJ;

    @SerializedName("discount_price")
    public final Long LIZLLL;

    @SerializedName("discount_price_header")
    public final String LJ;

    @SerializedName("regular_price")
    public final Long LJFF;

    @SerializedName("addition_modules_data")
    public final C2039007s1 LJI;

    @SerializedName("product_activity_type")
    public final String LJII;

    @SerializedName("upfront_presell")
    public final String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C339000DAp)) {
            return false;
        }
        C339000DAp c339000DAp = (C339000DAp) obj;
        return Intrinsics.areEqual(this.LIZ, c339000DAp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c339000DAp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c339000DAp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c339000DAp.LIZLLL) && Intrinsics.areEqual(this.LJ, c339000DAp.LJ) && Intrinsics.areEqual(this.LJFF, c339000DAp.LJFF) && Intrinsics.areEqual(this.LJI, c339000DAp.LJI) && Intrinsics.areEqual(this.LJII, c339000DAp.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c339000DAp.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l3 == null ? 0 : l3.hashCode())) * 31;
        C2039007s1 c2039007s1 = this.LJI;
        int iHashCode7 = (iHashCode6 + (c2039007s1 == null ? 0 : c2039007s1.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJIIIIZZ;
        return iHashCode8 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkuItem(skuId=");
        sb.append(this.LIZ);
        sb.append(", price=");
        sb.append(this.LIZIZ);
        sb.append(", priceHeader=");
        sb.append(this.LIZJ);
        sb.append(", discountPrice=");
        sb.append(this.LIZLLL);
        sb.append(", discountPriceHeader=");
        sb.append(this.LJ);
        sb.append(", regularPrice=");
        sb.append(this.LJFF);
        sb.append(", additionModulesData=");
        sb.append(this.LJI);
        sb.append(", productActivityType=");
        sb.append(this.LJII);
        sb.append(", upfrontPresell=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2039007s1 LIZ() {
        return this.LJI;
    }

    public final Long LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LJ;
    }

    public final Long LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LJII;
    }

    public final Long LJI() {
        return this.LJFF;
    }

    public final String LJII() {
        return this.LIZ;
    }

    public final String LJIIIIZZ() {
        return this.LJIIIIZZ;
    }

    public C339000DAp() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public C339000DAp(String str, Long l, String str2, Long l2, String str3, Long l3, C2039007s1 c2039007s1, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = str2;
        this.LIZLLL = l2;
        this.LJ = str3;
        this.LJFF = l3;
        this.LJI = c2039007s1;
        this.LJII = str4;
        this.LJIIIIZZ = str5;
    }
}
