package X;

import com.bytedance.locallife.aweme.groupon.container.impl.model.FeedTabInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b4m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963690b4m {

    @SerializedName("tab_info")
    public final FeedTabInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C963690b4m) && Intrinsics.areEqual(this.LIZ, ((C963690b4m) obj).LIZ);
    }

    public final int hashCode() {
        FeedTabInfo feedTabInfo = this.LIZ;
        if (feedTabInfo == null) {
            return 0;
        }
        return feedTabInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedTabInfoNodeInfo(tabInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final FeedTabInfo LIZ() {
        return this.LIZ;
    }

    public C963690b4m() {
        this(null);
    }

    public C963690b4m(FeedTabInfo feedTabInfo) {
        this.LIZ = feedTabInfo;
    }
}
