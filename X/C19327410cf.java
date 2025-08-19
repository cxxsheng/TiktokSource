package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.10cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19327410cf {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isSuccess=");
        sb.append(this.LIZ);
        sb.append(", count=");
        sb.append(this.LIZIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C19327410cf(boolean z, int i, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
    }
}
