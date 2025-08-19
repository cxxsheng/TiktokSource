package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C276950AmY {

    @SerializedName("data")
    public List<? extends FeedItem> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C276950AmY) && Intrinsics.areEqual(this.LIZ, ((C276950AmY) obj).LIZ);
    }

    public final int hashCode() {
        List<? extends FeedItem> list = this.LIZ;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedResponse(items=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<FeedItem> LIZ() {
        return this.LIZ;
    }

    public C276950AmY() {
        this(null);
    }

    public C276950AmY(List<? extends FeedItem> list) {
        this.LIZ = list;
    }
}
