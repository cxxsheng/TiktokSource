package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C411350Fxq implements C039G {
    public final FeedItemList LIZ;
    public final int LIZIZ;
    public final List<Aweme> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C411350Fxq)) {
            return false;
        }
        C411350Fxq c411350Fxq = (C411350Fxq) obj;
        return Intrinsics.areEqual(this.LIZ, c411350Fxq.LIZ) && this.LIZIZ == c411350Fxq.LIZIZ && Intrinsics.areEqual(this.LIZJ, c411350Fxq.LIZJ);
    }

    public final int hashCode() {
        FeedItemList feedItemList = this.LIZ;
        int iHashCode = (((feedItemList == null ? 0 : feedItemList.hashCode()) * 31) + this.LIZIZ) * 31;
        List<Aweme> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PostTabLoadMoreResultPayload(feedItemList=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", list=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C411350Fxq(FeedItemList feedItemList, int i, List<Aweme> list) {
        this.LIZ = feedItemList;
        this.LIZIZ = i;
        this.LIZJ = list;
    }
}
