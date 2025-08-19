package X;

import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E2x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2279201E2x {
    public final List<FeedItem> LIZ;
    public final FeedExtra LIZIZ;

    public C2279201E2x() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2279201E2x)) {
            return false;
        }
        C2279201E2x c2279201E2x = (C2279201E2x) obj;
        return Intrinsics.areEqual(this.LIZ, c2279201E2x.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2279201E2x.LIZIZ);
    }

    public final int hashCode() {
        List<FeedItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        FeedExtra feedExtra = this.LIZIZ;
        return iHashCode + (feedExtra != null ? feedExtra.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveGameRoomList(feedList=");
        sb.append(this.LIZ);
        sb.append(", feedExtra=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C2279201E2x(int i) {
        this(new ArrayList(), new FeedExtra());
    }

    public C2279201E2x(List<FeedItem> list, FeedExtra feedExtra) {
        this.LIZ = list;
        this.LIZIZ = feedExtra;
    }
}
