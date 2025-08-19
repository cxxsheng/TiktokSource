package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GMm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335251GMm<V> {
    public static final C2335251GMm LIZLLL;
    public final C2335181GMf LIZ;
    public final V LIZIZ;
    public final int LIZJ;

    public /* synthetic */ C2335251GMm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this != obj) {
            if (obj instanceof C2335251GMm) {
                C2335251GMm c2335251GMm = (C2335251GMm) obj;
                if (!Intrinsics.areEqual(this.LIZ, c2335251GMm.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c2335251GMm.LIZIZ) || this.LIZJ != c2335251GMm.LIZJ) {
                }
            }
            return false;
        }
        return true;
    }

    public final int hashCode() {
        C2335181GMf c2335181GMf = this.LIZ;
        int iHashCode = (c2335181GMf != null ? c2335181GMf.hashCode() : 0) * 31;
        V v = this.LIZIZ;
        return ((iHashCode + (v != null ? v.hashCode() : 0)) * 31) + this.LIZJ;
    }

    static {
        C2335181GMf.LJ.getClass();
        LIZLLL = new C2335251GMm(C2335181GMf.LIZLLL, null, -1);
    }

    public final String toString() {
        int iHashCode;
        StringBuilder sb = new StringBuilder("cache: ");
        V v = this.LIZIZ;
        if (v != null) {
            iHashCode = v.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        sb.append(", state: ");
        sb.append(this.LIZJ);
        return sb.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2335251GMm(C2335181GMf c2335181GMf, InterfaceC2335271GMo interfaceC2335271GMo, int i) {
        this.LIZ = c2335181GMf;
        this.LIZIZ = interfaceC2335271GMo;
        this.LIZJ = i;
    }
}
