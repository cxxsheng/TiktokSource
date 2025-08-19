package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.BubbleCarryInfo;
import com.ss.android.ugc.aweme.commerce.mall.homepage.bubble.MallBubbleMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O3V, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O3V {
    public final BubbleCarryInfo LIZ;
    public final MallBubbleMessage LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0O3V)) {
            return false;
        }
        C0O3V c0o3v = (C0O3V) obj;
        return Intrinsics.areEqual(this.LIZ, c0o3v.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0o3v.LIZIZ);
    }

    public final int hashCode() {
        BubbleCarryInfo bubbleCarryInfo = this.LIZ;
        return ((bubbleCarryInfo == null ? 0 : bubbleCarryInfo.hashCode()) * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextBadgeModel(carryInfo=");
        sb.append(this.LIZ);
        sb.append(", message=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0O3V(BubbleCarryInfo bubbleCarryInfo, MallBubbleMessage message) {
        Intrinsics.checkNotNullParameter(message, "message");
        this.LIZ = bubbleCarryInfo;
        this.LIZIZ = message;
    }
}
