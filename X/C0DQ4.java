package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionProductPriceStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DQ4, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DQ4 {
    public final String LIZ;
    public final ECUrlModel LIZIZ;
    public final String LIZJ;
    public final PromotionProductPriceStruct LIZLLL;
    public final String LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DQ4)) {
            return false;
        }
        C0DQ4 c0dq4 = (C0DQ4) obj;
        return Intrinsics.areEqual(this.LIZ, c0dq4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0dq4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0dq4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0dq4.LIZLLL) && Intrinsics.areEqual(this.LJ, c0dq4.LJ) && Intrinsics.areEqual(this.LJFF, c0dq4.LJFF);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        PromotionProductPriceStruct promotionProductPriceStruct = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (promotionProductPriceStruct == null ? 0 : promotionProductPriceStruct.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        return iHashCode5 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductCardVO(productId=");
        sb.append(this.LIZ);
        sb.append(", icon=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", price=");
        sb.append(this.LIZLLL);
        sb.append(", statusText=");
        sb.append(this.LJ);
        sb.append(", goodRatio=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DQ4(String str, ECUrlModel eCUrlModel, String str2, PromotionProductPriceStruct promotionProductPriceStruct, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = str2;
        this.LIZLLL = promotionProductPriceStruct;
        this.LJ = str3;
        this.LJFF = str4;
    }
}
