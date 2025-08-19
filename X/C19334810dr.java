package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.10dr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19334810dr {
    public final boolean LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final int LIZLLL;

    public final boolean LIZ() {
        if (this.LIZIZ <= 0 && !this.LIZJ) {
            return false;
        }
        return true;
    }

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

    public C19334810dr(boolean z, int i, boolean z2, int i2) {
        this.LIZ = z;
        this.LIZIZ = i;
        this.LIZJ = z2;
        this.LIZLLL = i2;
    }
}
