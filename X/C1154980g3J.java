package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0g3J, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1154980g3J {
    public final String LIZ;
    public final long LIZIZ;

    public C1154980g3J() {
        this("", 0L);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZ);
        sb.append('|');
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1154980g3J(String str, long j) {
        this.LIZ = str;
        this.LIZIZ = j;
    }
}
