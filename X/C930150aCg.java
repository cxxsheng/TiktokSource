package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0aCg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930150aCg {
    public final String LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("awemeId ");
        sb.append(this.LIZ);
        sb.append(" isSharpen ");
        sb.append(this.LIZIZ);
        sb.append(" duration ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C930150aCg(String str, boolean z, long j) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = j;
    }
}
