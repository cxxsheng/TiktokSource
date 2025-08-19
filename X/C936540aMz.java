package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aMz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C936540aMz<A, B> {
    public final A LIZ;
    public B LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C936540aMz)) {
            return false;
        }
        C936540aMz c936540aMz = (C936540aMz) obj;
        return Intrinsics.areEqual(this.LIZ, c936540aMz.LIZ) && Intrinsics.areEqual(this.LIZIZ, c936540aMz.LIZIZ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        return iHashCode + (b != null ? b.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C936540aMz(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
