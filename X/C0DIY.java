package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DIY, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DIY {

    @SerializedName("product_id")
    public final String LIZ;

    @SerializedName("product_name")
    public final String LIZIZ;

    @SerializedName("img")
    public final ECUrlModel LIZJ;

    @SerializedName("price_info")
    public final C0DIZ LIZLLL;

    @SerializedName("sales")
    public final String LJ;

    @SerializedName("shop_id")
    public final String LJFF;

    @SerializedName("shop_name")
    public final String LJI;

    @SerializedName("schema")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DIY)) {
            return false;
        }
        C0DIY c0diy = (C0DIY) obj;
        return Intrinsics.areEqual(this.LIZ, c0diy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0diy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0diy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0diy.LIZLLL) && Intrinsics.areEqual(this.LJ, c0diy.LJ) && Intrinsics.areEqual(this.LJFF, c0diy.LJFF) && Intrinsics.areEqual(this.LJI, c0diy.LJI) && Intrinsics.areEqual(this.LJII, c0diy.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        C0DIZ c0diz = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (c0diz == null ? 0 : c0diz.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJII;
        return iHashCode7 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GoodPriceProd(productId=");
        sb.append(this.LIZ);
        sb.append(", productName=");
        sb.append(this.LIZIZ);
        sb.append(", urlStruct=");
        sb.append(this.LIZJ);
        sb.append(", priceInfo=");
        sb.append(this.LIZLLL);
        sb.append(", sales=");
        sb.append(this.LJ);
        sb.append(", shopId=");
        sb.append(this.LJFF);
        sb.append(", shopName=");
        sb.append(this.LJI);
        sb.append(", schema=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C0DIZ LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final ECUrlModel LIZLLL() {
        return this.LIZJ;
    }

    public C0DIY() {
        this(null, null, null, null, null, null, null, null);
    }

    public C0DIY(String str, String str2, ECUrlModel eCUrlModel, C0DIZ c0diz, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = eCUrlModel;
        this.LIZLLL = c0diz;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = str5;
        this.LJII = str6;
    }
}
