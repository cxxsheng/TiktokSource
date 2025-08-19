package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.commerce.sdk.feed.videotomall.bubble.BubbleInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ciY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1026790ciY {

    @SerializedName("bubble_info")
    public final BubbleInfo LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1026790ciY) && Intrinsics.areEqual(this.LIZ, ((C1026790ciY) obj).LIZ);
    }

    public final int hashCode() {
        BubbleInfo bubbleInfo = this.LIZ;
        if (bubbleInfo == null) {
            return 0;
        }
        return bubbleInfo.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GuideMallInfo(bubbleInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BubbleInfo LIZ() {
        return this.LIZ;
    }

    public C1026790ciY() {
        this(null);
    }

    public C1026790ciY(BubbleInfo bubbleInfo) {
        this.LIZ = bubbleInfo;
    }
}
