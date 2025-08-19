package X;

/* renamed from: X.12IC, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12IC<A, B> {
    public final A LIZ;
    public final B LIZIZ;

    public final int hashCode() {
        int iHashCode;
        A a = this.LIZ;
        int iHashCode2 = 0;
        if (a == null) {
            iHashCode = 0;
        } else {
            iHashCode = a.hashCode();
        }
        int i = (iHashCode + 31) * 31;
        B b = this.LIZIZ;
        if (b != null) {
            iHashCode2 = b.hashCode();
        }
        return i + iHashCode2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C12IC.class != obj.getClass()) {
            return false;
        }
        C12IC c12ic = (C12IC) obj;
        A a = this.LIZ;
        if (a == null) {
            if (c12ic.LIZ != null) {
                return false;
            }
        } else if (!a.equals(c12ic.LIZ)) {
            return false;
        }
        B b = this.LIZIZ;
        if (b == null) {
            if (c12ic.LIZIZ != null) {
                return false;
            }
        } else if (!b.equals(c12ic.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C12IC(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
