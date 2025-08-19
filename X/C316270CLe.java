package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CLe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C316270CLe {
    public volatile boolean LIZ;
    public volatile boolean LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("initializing:");
        sb.append(this.LIZIZ);
        sb.append(", initialized:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }
}
