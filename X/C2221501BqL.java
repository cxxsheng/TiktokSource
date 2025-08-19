package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1BqL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221501BqL {
    public static final C2221501BqL LIZLLL = new C2221501BqL(0, 0L, 6);
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public C2221501BqL() {
        this(0, 0L, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2221501BqL)) {
            return false;
        }
        C2221501BqL c2221501BqL = (C2221501BqL) obj;
        return this.LIZ == c2221501BqL.LIZ && this.LIZIZ == c2221501BqL.LIZIZ && this.LIZJ == c2221501BqL.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int i2 = (i + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GkFSFileHeaderMeta(version=");
        sb.append(this.LIZ);
        sb.append(", fileOriginSize=");
        sb.append(this.LIZIZ);
        sb.append(", size=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2221501BqL(int i, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }

    public /* synthetic */ C2221501BqL(int i, long j, int i2) {
        this((i2 & 1) != 0 ? 1 : i, 0L, (i2 & 4) != 0 ? 0L : j);
    }
}
