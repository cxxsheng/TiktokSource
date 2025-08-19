package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0jNx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1283100jNx {
    public final long LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FdConfig{fdCountThreshold=");
        sb.append(this.LIZ);
        sb.append(", collectIntervalMs=");
        sb.append(this.LIZIZ);
        sb.append(", isSampled=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C1283100jNx(long j, long j2, boolean z) {
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = z;
    }
}
