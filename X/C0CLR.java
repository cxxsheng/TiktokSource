package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0CLR, reason: invalid class name */
/* loaded from: classes52.dex */
public abstract class C0CLR {
    public long LIZ;
    public String LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("errorCode ");
        sb.append(this.LIZ);
        sb.append(", errorMsg ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C0CLR(long j, String str) {
        this.LIZ = j;
        this.LIZIZ = str;
    }
}
