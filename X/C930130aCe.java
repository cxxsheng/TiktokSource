package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0aCe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930130aCe {
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final int LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId ");
        sb.append(this.LIZ);
        sb.append(" isSr ");
        sb.append(this.LIZIZ);
        sb.append(" duration ");
        sb.append(this.LIZJ);
        sb.append(" srFailReason ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C930130aCe(String str, boolean z, long j, int i) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = i;
    }
}
