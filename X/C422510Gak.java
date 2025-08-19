package X;

import com.bytedance.android.live.base.model.feed.FeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gak, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422510Gak {

    @SerializedName("data")
    public List<? extends FeedItem> LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C422510Gak) && Intrinsics.areEqual(this.LIZ, ((C422510Gak) obj).LIZ);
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
        sb.append("FeedResponse(data=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<FeedItem> LIZ() {
        return this.LIZ;
    }

    public C422510Gak() {
        this(null);
    }

    public final void LIZIZ(List<? extends FeedItem> list) {
        this.LIZ = list;
    }

    public C422510Gak(List<? extends FeedItem> list) {
        this.LIZ = list;
    }
}
