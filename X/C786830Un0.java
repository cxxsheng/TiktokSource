package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0Un0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C786830Un0 {
    public static final /* synthetic */ int LIZLLL = 0;
    public final int LIZ;
    public final long LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C786830Un0)) {
            return false;
        }
        C786830Un0 c786830Un0 = (C786830Un0) obj;
        return this.LIZ == c786830Un0.LIZ && this.LIZIZ == c786830Un0.LIZIZ && this.LIZJ == c786830Un0.LIZJ;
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
        sb.append(this.LIZ);
        sb.append(',');
        sb.append(this.LIZIZ);
        sb.append(',');
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C786830Un0(int i, long j, long j2) {
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = j2;
    }
}
