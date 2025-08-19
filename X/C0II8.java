package X;

/* renamed from: X.0II8, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0II8<A, B> {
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
        if (obj == null || C0II8.class != obj.getClass()) {
            return false;
        }
        C0II8 c0ii8 = (C0II8) obj;
        A a = this.LIZ;
        if (a == null) {
            if (c0ii8.LIZ != null) {
                return false;
            }
        } else if (!a.equals(c0ii8.LIZ)) {
            return false;
        }
        B b = this.LIZIZ;
        if (b == null) {
            if (c0ii8.LIZIZ != null) {
                return false;
            }
        } else if (!b.equals(c0ii8.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C0II8(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
