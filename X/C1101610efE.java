package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0efE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101610efE<T> {
    public final T LIZ;
    public final T LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1101610efE)) {
            return false;
        }
        C1101610efE c1101610efE = (C1101610efE) obj;
        return Intrinsics.areEqual(this.LIZ, c1101610efE.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1101610efE.LIZIZ);
    }

    public final int hashCode() {
        T t2 = this.LIZ;
        int iHashCode = (t2 == null ? 0 : t2.hashCode()) * 31;
        T t3 = this.LIZIZ;
        return iHashCode + (t3 != null ? t3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WithLastInfo(last=");
        sb.append(this.LIZ);
        sb.append(", new=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1101610efE(T t2, T t3) {
        this.LIZ = t2;
        this.LIZIZ = t3;
    }
}
