package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Eei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C374010Eei<A, B, C, D, E, F, G> {
    public final A LIZ;
    public final B LIZIZ;
    public final C LIZJ;
    public final D LIZLLL;
    public final E LJ;
    public final F LJFF;
    public final G LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C374010Eei)) {
            return false;
        }
        C374010Eei c374010Eei = (C374010Eei) obj;
        return Intrinsics.areEqual(this.LIZ, c374010Eei.LIZ) && Intrinsics.areEqual(this.LIZIZ, c374010Eei.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c374010Eei.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c374010Eei.LIZLLL) && Intrinsics.areEqual(this.LJ, c374010Eei.LJ) && Intrinsics.areEqual(this.LJFF, c374010Eei.LJFF) && Intrinsics.areEqual(this.LJI, c374010Eei.LJI);
    }

    public final int hashCode() {
        A a = this.LIZ;
        int iHashCode = (a == null ? 0 : a.hashCode()) * 31;
        B b = this.LIZIZ;
        int iHashCode2 = (iHashCode + (b == null ? 0 : b.hashCode())) * 31;
        C c = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c == null ? 0 : c.hashCode())) * 31;
        D d = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (d == null ? 0 : d.hashCode())) * 31;
        E e = this.LJ;
        int iHashCode5 = (iHashCode4 + (e == null ? 0 : e.hashCode())) * 31;
        F f = this.LJFF;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        G g = this.LJI;
        return iHashCode6 + (g != null ? g.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("StateTuple7(a=");
        sb.append(this.LIZ);
        sb.append(", b=");
        sb.append(this.LIZIZ);
        sb.append(", c=");
        sb.append(this.LIZJ);
        sb.append(", d=");
        sb.append(this.LIZLLL);
        sb.append(", e=");
        sb.append(this.LJ);
        sb.append(", f=");
        sb.append(this.LJFF);
        sb.append(", g=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C374010Eei(A a, B b, C c, D d, E e, F f, G g) {
        this.LIZ = a;
        this.LIZIZ = b;
        this.LIZJ = c;
        this.LIZLLL = d;
        this.LJ = e;
        this.LJFF = f;
        this.LJI = g;
    }
}
