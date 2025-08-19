package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Objects;

/* renamed from: X.19xE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21748119xE<T> extends AbstractC21749319xQ {
    public final AbstractC21749319xQ LIZ;
    public final T LIZIZ;

    @Override // X.AbstractC21749319xQ
    public final long LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // X.AbstractC21749319xQ
    public final long LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ, this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("range: ");
        sb.append(this.LIZ);
        sb.append(", metadata: ");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21748119xE)) {
            return false;
        }
        C21748119xE c21748119xE = (C21748119xE) obj;
        if (!this.LIZ.equals(c21748119xE.LIZ)) {
            return false;
        }
        T t2 = this.LIZIZ;
        if (t2 == null) {
            if (c21748119xE.LIZIZ != null) {
                return false;
            }
        } else if (!t2.equals(c21748119xE.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C21748119xE(AbstractC21749319xQ abstractC21749319xQ, T t2) {
        this.LIZ = abstractC21749319xQ;
        this.LIZIZ = t2;
    }
}
