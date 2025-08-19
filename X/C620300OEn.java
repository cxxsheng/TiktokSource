package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C620300OEn {
    public final int LIZ;
    public final ECUIPromotion LIZIZ;
    public final C1902520zV1 LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C620300OEn)) {
            return false;
        }
        C620300OEn c620300OEn = (C620300OEn) obj;
        return this.LIZ == c620300OEn.LIZ && Intrinsics.areEqual(this.LIZIZ, c620300OEn.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c620300OEn.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        ECUIPromotion eCUIPromotion = this.LIZIZ;
        int iHashCode = (i + (eCUIPromotion == null ? 0 : eCUIPromotion.hashCode())) * 31;
        C1902520zV1 c1902520zV1 = this.LIZJ;
        return iHashCode + (c1902520zV1 != null ? c1902520zV1.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InteractionEntity(position=");
        sb.append(this.LIZ);
        sb.append(", uiPromotion=");
        sb.append(this.LIZIZ);
        sb.append(", response=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C620300OEn(int i, ECUIPromotion eCUIPromotion, C1902520zV1 c1902520zV1) {
        this.LIZ = i;
        this.LIZIZ = eCUIPromotion;
        this.LIZJ = c1902520zV1;
    }
}
