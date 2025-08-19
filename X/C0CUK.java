package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CUK, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0CUK {
    public final int LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveInfo{mixType=");
        sb.append(this.LIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0CUK(int i) {
        this.LIZ = i;
    }
}
