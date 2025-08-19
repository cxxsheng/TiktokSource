package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0LFC, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LFC {
    public int LIZ;
    public int LIZIZ;
    public int LIZJ;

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
}
