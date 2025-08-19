package X;

import android.graphics.PointF;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671880QGx {
    public final PointF LIZ;
    public final List<String> LIZIZ;
    public final GiftTrayInfo LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C671880QGx)) {
            return false;
        }
        C671880QGx c671880QGx = (C671880QGx) obj;
        return Intrinsics.areEqual(this.LIZ, c671880QGx.LIZ) && Intrinsics.areEqual(this.LIZIZ, c671880QGx.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c671880QGx.LIZJ);
    }

    public final int hashCode() {
        PointF pointF = this.LIZ;
        int iHashCode = (((pointF == null ? 0 : pointF.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        GiftTrayInfo giftTrayInfo = this.LIZJ;
        return iHashCode + (giftTrayInfo != null ? giftTrayInfo.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from:");
        sb.append(this.LIZ);
        sb.append(",toIDs:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C671880QGx(PointF pointF, List<String> toUserIDs, GiftTrayInfo giftTrayInfo) {
        Intrinsics.checkNotNullParameter(toUserIDs, "toUserIDs");
        this.LIZ = pointF;
        this.LIZIZ = toUserIDs;
        this.LIZJ = giftTrayInfo;
    }
}
