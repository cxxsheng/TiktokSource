package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07GG, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C07GG implements Comparable<C07GG> {
    public abstract C1873007Fd LIZIZ();

    public C07GF LIZJ() {
        C07GF c07gf = C07GF.LIZIZ;
        return C07GF.LIZIZ;
    }

    public final int hashCode() {
        return LIZJ().hashCode();
    }

    @Override // java.lang.Comparable
    public final int compareTo(C07GG c07gg) {
        C07GG other = c07gg;
        Intrinsics.checkNotNullParameter(other, "other");
        return other.LIZJ().LIZ - LIZJ().LIZ;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        if (!(obj instanceof C07GG)) {
            return true;
        }
        return Intrinsics.areEqual(((C07GG) obj).LIZJ(), LIZJ());
    }
}
