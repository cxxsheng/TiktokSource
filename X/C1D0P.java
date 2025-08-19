package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1D0P, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1D0P extends C1D0Q {
    public final boolean LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NotLoading:noMore=");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C1D0P(boolean z) {
        this.LIZ = z;
    }
}
