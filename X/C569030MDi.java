package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.c2feed.helper.C2PrefetchHelper;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MDi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C569030MDi {
    public final C2PrefetchHelper.Status LIZ;
    public final FeedItemList LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C569030MDi)) {
            return false;
        }
        C569030MDi c569030MDi = (C569030MDi) obj;
        return this.LIZ == c569030MDi.LIZ && Intrinsics.areEqual(this.LIZIZ, c569030MDi.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        FeedItemList feedItemList = this.LIZIZ;
        return iHashCode + (feedItemList == null ? 0 : feedItemList.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2PrefetchResult(status=");
        sb.append(this.LIZ);
        sb.append(", feedItemList=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C569030MDi(C2PrefetchHelper.Status status, FeedItemList feedItemList) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.LIZ = status;
        this.LIZIZ = feedItemList;
    }
}
