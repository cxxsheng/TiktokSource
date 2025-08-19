package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CD0, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CD0 {
    public final boolean LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{isLynxUpdateLayoutConfig = ");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C0CD0(boolean z) {
        this.LIZ = z;
    }
}
