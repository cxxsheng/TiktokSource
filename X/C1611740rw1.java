package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0rw1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1611740rw1 {
    public final int LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Range{from=");
        sb.append(this.LIZ);
        sb.append(", to=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1611740rw1(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
