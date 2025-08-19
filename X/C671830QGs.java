package X;

import android.graphics.PointF;
import com.bytedance.android.livesdk.gift.model.GiftTrayInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QGs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C671830QGs {
    public PointF LIZ;
    public final List<String> LIZIZ;
    public final GiftTrayInfo LIZJ;
    public boolean LIZLLL;

    public C671830QGs() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C671830QGs)) {
            return false;
        }
        C671830QGs c671830QGs = (C671830QGs) obj;
        return Intrinsics.areEqual(this.LIZ, c671830QGs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c671830QGs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c671830QGs.LIZJ) && this.LIZLLL == c671830QGs.LIZLLL;
    }

    public final int hashCode() {
        PointF pointF = this.LIZ;
        int iHashCode = (((pointF == null ? 0 : pointF.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31;
        GiftTrayInfo giftTrayInfo = this.LIZJ;
        return ((iHashCode + (giftTrayInfo != null ? giftTrayInfo.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("from:");
        sb.append(this.LIZ);
        sb.append(",toIDs:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C671830QGs(PointF pointF, List toUserIDs, GiftTrayInfo giftTrayInfo) {
        Intrinsics.checkNotNullParameter(toUserIDs, "toUserIDs");
        this.LIZ = pointF;
        this.LIZIZ = toUserIDs;
        this.LIZJ = giftTrayInfo;
        this.LIZLLL = false;
    }
}
