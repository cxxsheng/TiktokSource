package X;

import com.bytedance.android.shopping.inflow.product.model.FeedCard;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DNU, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DNU {
    public final boolean LIZ;
    public final List<FeedCard> LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0DNU)) {
            return false;
        }
        C0DNU c0dnu = (C0DNU) obj;
        return this.LIZ == c0dnu.LIZ && Intrinsics.areEqual(this.LIZIZ, c0dnu.LIZIZ) && this.LIZJ == c0dnu.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        List<FeedCard> list = this.LIZIZ;
        return ((i + (list == null ? 0 : list.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InFeedCardRequestState(success=");
        sb.append(this.LIZ);
        sb.append(", feedCardList=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0DNU(boolean z, List<FeedCard> list, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
    }
}
