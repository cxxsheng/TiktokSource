package X;

/* renamed from: X.0II9, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0II9<A, B> {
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
        if (obj == null || C0II9.class != obj.getClass()) {
            return false;
        }
        C0II9 c0ii9 = (C0II9) obj;
        A a = this.LIZ;
        if (a == null) {
            if (c0ii9.LIZ != null) {
                return false;
            }
        } else if (!a.equals(c0ii9.LIZ)) {
            return false;
        }
        B b = this.LIZIZ;
        if (b == null) {
            if (c0ii9.LIZIZ != null) {
                return false;
            }
        } else if (!b.equals(c0ii9.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C0II9(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
