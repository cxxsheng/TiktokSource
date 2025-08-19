package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eey, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374170Eey<A, B, C> {
    public final A LIZ;
    public final B LIZIZ;
    public final C LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C374170Eey)) {
            return false;
        }
        C374170Eey c374170Eey = (C374170Eey) obj;
        return Intrinsics.areEqual(this.LIZ, c374170Eey.LIZ) && Intrinsics.areEqual(this.LIZIZ, c374170Eey.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c374170Eey.LIZJ);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.LIZJ;
        return iHashCode2 + (c != null ? c.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tuple3(a=");
        sb.append(this.LIZ);
        sb.append(", b=");
        sb.append(this.LIZIZ);
        sb.append(", c=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C374170Eey(A a, B b, C c) {
        this.LIZ = a;
        this.LIZIZ = b;
        this.LIZJ = c;
    }
}
