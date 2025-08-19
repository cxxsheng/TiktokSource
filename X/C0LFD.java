package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LFD, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFD {
    public final int LIZ;
    public final int LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(super.toString());
        sb.append("{width=");
        sb.append(this.LIZ);
        sb.append(", height=");
        sb.append(this.LIZIZ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C0LFD(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
