package X;

import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabConfig;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973420bKT {

    @SerializedName("node_info")
    public final FeedTabConfig LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C973420bKT) && Intrinsics.areEqual(this.LIZ, ((C973420bKT) obj).LIZ);
    }

    public final int hashCode() {
        FeedTabConfig feedTabConfig = this.LIZ;
        if (feedTabConfig == null) {
            return 0;
        }
        return feedTabConfig.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabConfigNodeData(nodeInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeedTabConfig LIZ() {
        return this.LIZ;
    }

    public C973420bKT() {
        this(null);
    }

    public C973420bKT(FeedTabConfig feedTabConfig) {
        this.LIZ = feedTabConfig;
    }
}
