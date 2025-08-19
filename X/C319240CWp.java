package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.android.ec.model.response.anchorv3.PromotionReceiveAddrStruct;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CWp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C319240CWp {
    public final PromotionReceiveAddrStruct LIZ;
    public final ECUrlModel LIZIZ;
    public final Integer LIZJ;
    public final ECUrlModel LIZLLL;
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C319240CWp)) {
            return false;
        }
        C319240CWp c319240CWp = (C319240CWp) obj;
        return Intrinsics.areEqual(this.LIZ, c319240CWp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c319240CWp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c319240CWp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c319240CWp.LIZLLL) && Intrinsics.areEqual(this.LJ, c319240CWp.LJ);
    }

    public final int hashCode() {
        PromotionReceiveAddrStruct promotionReceiveAddrStruct = this.LIZ;
        int iHashCode = (promotionReceiveAddrStruct == null ? 0 : promotionReceiveAddrStruct.hashCode()) * 31;
        ECUrlModel eCUrlModel = this.LIZIZ;
        int iHashCode2 = (iHashCode + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        ECUrlModel eCUrlModel2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (eCUrlModel2 == null ? 0 : eCUrlModel2.hashCode())) * 31;
        String str = this.LJ;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProductAddressInfo(receiveAddressInfo=");
        sb.append(this.LIZ);
        sb.append(", arriveIcon=");
        sb.append(this.LIZIZ);
        sb.append(", arriveTime=");
        sb.append(this.LIZJ);
        sb.append(", presaleIcon=");
        sb.append(this.LIZLLL);
        sb.append(", middleText=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C319240CWp() {
        this(null, null, null, null, null);
    }

    public C319240CWp(PromotionReceiveAddrStruct promotionReceiveAddrStruct, ECUrlModel eCUrlModel, Integer num, ECUrlModel eCUrlModel2, String str) {
        this.LIZ = promotionReceiveAddrStruct;
        this.LIZIZ = eCUrlModel;
        this.LIZJ = num;
        this.LIZLLL = eCUrlModel2;
        this.LJ = str;
    }
}
