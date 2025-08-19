package com.bytedance.android.live.core.utils;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes24.dex */
public final class Quadruple<A, B, C, D> {
    public final A LIZ;
    public final B LIZIZ;
    public final C LIZJ;
    public final D LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Quadruple)) {
            return false;
        }
        Quadruple quadruple = (Quadruple) obj;
        return Intrinsics.areEqual(this.LIZ, quadruple.LIZ) && Intrinsics.areEqual(this.LIZIZ, quadruple.LIZIZ) && Intrinsics.areEqual(this.LIZJ, quadruple.LIZJ) && Intrinsics.areEqual(this.LIZLLL, quadruple.LIZLLL);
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

    public final A getFirst() {
        return this.LIZ;
    }

    public final D getForth() {
        return this.LIZLLL;
    }

    public final B getSecond() {
        return this.LIZIZ;
    }

    public final C getThird() {
        return this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('(');
        sb.append(this.LIZ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(", ");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public Quadruple(A a, B b, C c, D d) {
        this.LIZ = a;
        this.LIZIZ = b;
        this.LIZJ = c;
        this.LIZLLL = d;
    }
}
