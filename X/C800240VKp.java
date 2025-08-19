package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0VKp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800240VKp {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C800240VKp)) {
            return false;
        }
        C800240VKp c800240VKp = (C800240VKp) obj;
        return this.LIZ == c800240VKp.LIZ && this.LIZIZ == c800240VKp.LIZIZ && this.LIZJ == c800240VKp.LIZJ && this.LIZLLL == c800240VKp.LIZLLL && this.LJ == c800240VKp.LJ;
    }

    public final int hashCode() {
        int i = ((((((this.LIZ * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        return i + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("y:");
        sb.append(this.LIZ);
        sb.append(" m:");
        sb.append(this.LIZIZ);
        sb.append(" d:");
        sb.append(this.LIZJ);
        sb.append(" h:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C800240VKp(int i, int i2, int i3, int i4, long j) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = j;
    }
}
