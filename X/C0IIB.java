package X;

/* renamed from: X.0IIB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIB<A, B> {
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
        if (obj == null || C0IIB.class != obj.getClass()) {
            return false;
        }
        C0IIB c0iib = (C0IIB) obj;
        A a = this.LIZ;
        if (a == null) {
            if (c0iib.LIZ != null) {
                return false;
            }
        } else if (!a.equals(c0iib.LIZ)) {
            return false;
        }
        B b = this.LIZIZ;
        if (b == null) {
            if (c0iib.LIZIZ != null) {
                return false;
            }
        } else if (!b.equals(c0iib.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C0IIB(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
