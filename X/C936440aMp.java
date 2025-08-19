package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936440aMp<A, B> {
    public final A LIZ;
    public B LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C936440aMp)) {
            return false;
        }
        C936440aMp c936440aMp = (C936440aMp) obj;
        return Intrinsics.areEqual(this.LIZ, c936440aMp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c936440aMp.LIZIZ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MutablePair(first=");
        sb.append(this.LIZ);
        sb.append(", second=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C936440aMp(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
