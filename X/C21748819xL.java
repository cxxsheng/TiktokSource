package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.19xL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21748819xL extends AbstractC21749319xQ {
    public final long LIZ;
    public final long LIZIZ;

    @Override // X.AbstractC21749319xQ
    public final long LIZ() {
        return this.LIZIZ;
    }

    @Override // X.AbstractC21749319xQ
    public final long LIZIZ() {
        return this.LIZ;
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = (((int) (j ^ (j >>> 32))) ^ 1000003) * 1000003;
        long j2 = this.LIZIZ;
        return i ^ ((int) ((j2 >>> 32) ^ j2));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Range{offset=");
        sb.append(this.LIZ);
        sb.append(", length=");
        sb.append(this.LIZIZ);
        sb.append("}");
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof AbstractC21749319xQ)) {
            return false;
        }
        AbstractC21749319xQ abstractC21749319xQ = (AbstractC21749319xQ) obj;
        if (this.LIZ == abstractC21749319xQ.LIZIZ() && this.LIZIZ == abstractC21749319xQ.LIZ()) {
            return true;
        }
        return false;
    }

    public C21748819xL(long j, long j2) {
        this.LIZ = j;
        this.LIZIZ = j2;
    }
}
