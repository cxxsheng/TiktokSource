package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.param.FeedParam;
import com.ss.android.ugc.aweme.feedliveshare.model.FeedLiveShareParams;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1233120i5L {
    public final FeedLiveShareParams LIZ;
    public final FeedParam LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1233120i5L)) {
            return false;
        }
        C1233120i5L c1233120i5L = (C1233120i5L) obj;
        return Intrinsics.areEqual(this.LIZ, c1233120i5L.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1233120i5L.LIZIZ);
    }

    public final int hashCode() {
        FeedLiveShareParams feedLiveShareParams = this.LIZ;
        int iHashCode = (feedLiveShareParams == null ? 0 : feedLiveShareParams.hashCode()) * 31;
        FeedParam feedParam = this.LIZIZ;
        return iHashCode + (feedParam != null ? feedParam.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FollowCardParams(feedLiveShareParams=");
        sb.append(this.LIZ);
        sb.append(", feedParam=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1233120i5L(FeedLiveShareParams feedLiveShareParams, FeedParam feedParam) {
        this.LIZ = feedLiveShareParams;
        this.LIZIZ = feedParam;
    }
}
