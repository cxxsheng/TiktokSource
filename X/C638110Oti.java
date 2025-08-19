package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Oti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C638110Oti {
    public final ECUIPromotion LIZ;
    public final ECUIPromotion LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C638110Oti)) {
            return false;
        }
        C638110Oti c638110Oti = (C638110Oti) obj;
        return Intrinsics.areEqual(this.LIZ, c638110Oti.LIZ) && Intrinsics.areEqual(this.LIZIZ, c638110Oti.LIZIZ);
    }

    public final int hashCode() {
        ECUIPromotion eCUIPromotion = this.LIZ;
        int iHashCode = (eCUIPromotion == null ? 0 : eCUIPromotion.hashCode()) * 31;
        ECUIPromotion eCUIPromotion2 = this.LIZIZ;
        return iHashCode + (eCUIPromotion2 != null ? eCUIPromotion2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CombineResponse(explainCardResp=");
        sb.append(this.LIZ);
        sb.append(", relatedCardResp=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C638110Oti(ECUIPromotion eCUIPromotion, ECUIPromotion eCUIPromotion2) {
        this.LIZ = eCUIPromotion;
        this.LIZIZ = eCUIPromotion2;
    }
}
