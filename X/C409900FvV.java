package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0FvV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409900FvV {
    public final int LIZ;
    public final long LIZIZ;
    public final float LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("{\"Seq\":");
        sb.append(this.LIZ);
        sb.append(",\"TTL\":");
        sb.append(this.LIZIZ);
        sb.append(",\"Time\":");
        sb.append(this.LIZJ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public C409900FvV(float f, int i, long j) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = f;
    }
}
