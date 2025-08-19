package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.poi.model.feed.PoiUgcFeedItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16FD, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16FD {
    public final int LIZ;
    public final PoiUgcFeedItem LIZIZ;
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C16FD)) {
            return false;
        }
        C16FD c16fd = (C16FD) obj;
        return this.LIZ == c16fd.LIZ && Intrinsics.areEqual(this.LIZIZ, c16fd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c16fd.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UgcFeedItemOperation(operation=");
        sb.append(this.LIZ);
        sb.append(", feedItem=");
        sb.append(this.LIZIZ);
        sb.append(", commentPicStatus=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C16FD(int i, PoiUgcFeedItem poiUgcFeedItem) {
        this(i, poiUgcFeedItem, "");
    }

    public C16FD(int i, PoiUgcFeedItem feedItem, String str) {
        Intrinsics.checkNotNullParameter(feedItem, "feedItem");
        this.LIZ = i;
        this.LIZIZ = feedItem;
        this.LIZJ = str;
    }
}
