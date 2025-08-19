package X;

import com.bytedance.android.ec.model.promotion.ECUIPromotion;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OGW, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OGW implements QModel {
    public final ECUIPromotion a;
    public final String b;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OGW)) {
            return false;
        }
        C0OGW c0ogw = (C0OGW) obj;
        return Intrinsics.areEqual(this.a, c0ogw.a) && Intrinsics.areEqual(this.b, c0ogw.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        String str = this.b;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @Override // com.ss.android.ugc.aweme.kiwi.model.QModel
    public final int modelType() {
        return 0;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlaybackPromotionCardModel(uiPromotion=");
        sb.append(this.a);
        sb.append(", replayType=");
        sb.append(this.b);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0OGW(ECUIPromotion uiPromotion) {
        Intrinsics.checkNotNullParameter(uiPromotion, "uiPromotion");
        this.a = uiPromotion;
        this.b = null;
    }
}
