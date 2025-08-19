package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.profile.videocover.RecommendItemList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10KC, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10KC {
    public final RecommendItemList LIZ;
    public final FeedItemList LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10KC)) {
            return false;
        }
        C10KC c10kc = (C10KC) obj;
        return Intrinsics.areEqual(this.LIZ, c10kc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10kc.LIZIZ);
    }

    public final int hashCode() {
        RecommendItemList recommendItemList = this.LIZ;
        int iHashCode = (recommendItemList == null ? 0 : recommendItemList.hashCode()) * 31;
        FeedItemList feedItemList = this.LIZIZ;
        return iHashCode + (feedItemList != null ? feedItemList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoCoverData(recommendData=");
        sb.append(this.LIZ);
        sb.append(", postData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10KC(RecommendItemList recommendItemList, FeedItemList feedItemList) {
        this.LIZ = recommendItemList;
        this.LIZIZ = feedItemList;
    }
}
