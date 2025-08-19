package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public final class C2389161IXv {
    public final C0FI8 LIZ;
    public final C0FI8 LIZIZ;
    public final C0FI8 LIZJ;
    public final C0FI8 LIZLLL;
    public final C0FI8 LJ;
    public final C0FI8 LJFF;
    public final C0FI8 LJI;
    public final C0FI8 LJII;
    public final C0FI8 LJIIIIZZ;
    public final C0FI8 LJIIIZ;

    public C2389161IXv() {
        this(0);
    }

    public final int hashCode() {
        return (((((((((((((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31) + this.LJII.hashCode()) * 31) + this.LJIIIIZZ.hashCode()) * 31) + this.LJIIIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Typography(H0=");
        sb.append(this.LIZ);
        sb.append(", H1=");
        sb.append(this.LIZIZ);
        sb.append(", H2=");
        sb.append(this.LIZJ);
        sb.append(", H3=");
        sb.append(this.LIZLLL);
        sb.append(", H4=");
        sb.append(this.LJ);
        sb.append(", P1=");
        sb.append(this.LJFF);
        sb.append(", P2=");
        sb.append(this.LJI);
        sb.append(", P3=");
        sb.append(this.LJII);
        sb.append(", T1=");
        sb.append(this.LJIIIIZZ);
        sb.append(", T2=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2389161IXv(int i) {
        C0FI8 H0 = C2389171IXw.LIZ;
        C0FI8 H1 = C2389171IXw.LIZIZ;
        C0FI8 H2 = C2389171IXw.LIZJ;
        C0FI8 H3 = C2389171IXw.LIZLLL;
        C0FI8 H4 = C2389171IXw.LJ;
        C0FI8 P1 = C2389171IXw.LJFF;
        C0FI8 P2 = C2389171IXw.LJI;
        C0FI8 P3 = C2389171IXw.LJII;
        C0FI8 T1 = C2389171IXw.LJIIIIZZ;
        C0FI8 T2 = C2389171IXw.LJIIIZ;
        Intrinsics.checkNotNullParameter(H0, "H0");
        Intrinsics.checkNotNullParameter(H1, "H1");
        Intrinsics.checkNotNullParameter(H2, "H2");
        Intrinsics.checkNotNullParameter(H3, "H3");
        Intrinsics.checkNotNullParameter(H4, "H4");
        Intrinsics.checkNotNullParameter(P1, "P1");
        Intrinsics.checkNotNullParameter(P2, "P2");
        Intrinsics.checkNotNullParameter(P3, "P3");
        Intrinsics.checkNotNullParameter(T1, "T1");
        Intrinsics.checkNotNullParameter(T2, "T2");
        this.LIZ = H0;
        this.LIZIZ = H1;
        this.LIZJ = H2;
        this.LIZLLL = H3;
        this.LJ = H4;
        this.LJFF = P1;
        this.LJI = P2;
        this.LJII = P3;
        this.LJIIIIZZ = T1;
        this.LJIIIZ = T2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2389161IXv)) {
            return false;
        }
        C2389161IXv c2389161IXv = (C2389161IXv) obj;
        if (Intrinsics.areEqual(this.LIZ, c2389161IXv.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2389161IXv.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2389161IXv.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2389161IXv.LIZLLL) && Intrinsics.areEqual(this.LJ, c2389161IXv.LJ) && Intrinsics.areEqual(this.LJFF, c2389161IXv.LJFF) && Intrinsics.areEqual(this.LJI, c2389161IXv.LJI) && Intrinsics.areEqual(this.LJII, c2389161IXv.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c2389161IXv.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c2389161IXv.LJIIIZ)) {
            return true;
        }
        return false;
    }
}
