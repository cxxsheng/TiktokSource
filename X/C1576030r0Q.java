package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0r0Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1576030r0Q {
    public boolean LIZ;
    public boolean LIZIZ;

    public C1576030r0Q() {
        this(0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ToolbarAndCommentReadyEvent(isToolbarReady=");
        sb.append(this.LIZ);
        sb.append(",isCommentReady=");
        sb.append(this.LIZIZ);
        sb.append(",)");
        return StringBuilderCache.release(sb);
    }

    public C1576030r0Q(int i) {
        this.LIZ = false;
        this.LIZIZ = false;
    }
}
