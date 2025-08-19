package X;

import com.bytedance.android.shopping.inflow.common.model.MixedFeedCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNO, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DNO {
    public final List<MixedFeedCard> LIZIZ;
    public final Boolean LIZLLL;
    public final boolean LIZ = true;
    public final boolean LIZJ = true;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DNO)) {
            return false;
        }
        C0DNO c0dno = (C0DNO) obj;
        return this.LIZ == c0dno.LIZ && Intrinsics.areEqual(this.LIZIZ, c0dno.LIZIZ) && this.LIZJ == c0dno.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0dno.LIZLLL);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<MixedFeedCard> list = this.LIZIZ;
        int iHashCode = (((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        Boolean bool = this.LIZLLL;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MixedProductFeedRequestState(success=");
        sb.append(this.LIZ);
        sb.append(", cardList=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(", hasFirstCardData=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DNO(List list, Boolean bool) {
        this.LIZIZ = list;
        this.LIZLLL = bool;
    }
}
