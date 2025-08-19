package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ef2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374210Ef2<A, B, C, D> {
    public final A LIZ;
    public final B LIZIZ;
    public final C LIZJ;
    public final D LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C374210Ef2)) {
            return false;
        }
        C374210Ef2 c374210Ef2 = (C374210Ef2) obj;
        return Intrinsics.areEqual(this.LIZ, c374210Ef2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c374210Ef2.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c374210Ef2.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c374210Ef2.LIZLLL);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c == null ? 0 : c.hashCode())) * 31;
        D d = this.LIZLLL;
        return iHashCode3 + (d != null ? d.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Tuple4(a=");
        sb.append(this.LIZ);
        sb.append(", b=");
        sb.append(this.LIZIZ);
        sb.append(", c=");
        sb.append(this.LIZJ);
        sb.append(", d=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C374210Ef2(A a, B b, C c, D d) {
        this.LIZ = a;
        this.LIZIZ = b;
        this.LIZJ = c;
        this.LIZLLL = d;
    }
}
