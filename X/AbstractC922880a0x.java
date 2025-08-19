package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0a0x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public abstract class AbstractC922880a0x {
    public final int LIZ;
    public final String LIZIZ;
    public final Throwable LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tab:");
        sb.append(this.LIZ);
        sb.append(" errorReason:");
        sb.append(this.LIZIZ);
        sb.append(" throwable:");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public AbstractC922880a0x(String str, Throwable th, int i) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = th;
    }
}
