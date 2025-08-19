package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DFC, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DFC {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("shop_id")
    public final String LIZIZ;

    @SerializedName("sku_id")
    public final String LIZJ;

    @SerializedName("img_url")
    public final String LIZLLL;

    @SerializedName("price")
    public final Long LJ;

    @SerializedName("author_id")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DFC)) {
            return false;
        }
        C0DFC c0dfc = (C0DFC) obj;
        return Intrinsics.areEqual(this.LIZ, c0dfc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dfc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dfc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dfc.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dfc.LJ) && Intrinsics.areEqual(this.LJFF, c0dfc.LJFF);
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
        return iHashCode5 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BaseProduct(productId=");
        sb.append(this.LIZ);
        sb.append(", shopId=");
        sb.append(this.LIZIZ);
        sb.append(", skuId=");
        sb.append(this.LIZJ);
        sb.append(", imgUrl=");
        sb.append(this.LIZLLL);
        sb.append(", price=");
        sb.append(this.LJ);
        sb.append(", authorId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DFC() {
        this(null, null, null, null, null, null);
    }

    public C0DFC(String str, String str2, String str3, String str4, Long l, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = l;
        this.LJFF = str5;
    }
}
