package X;

/* renamed from: X.0IIA, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IIA<A, B> {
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
        if (obj == null || C0IIA.class != obj.getClass()) {
            return false;
        }
        C0IIA c0iia = (C0IIA) obj;
        A a = this.LIZ;
        if (a == null) {
            if (c0iia.LIZ != null) {
                return false;
            }
        } else if (!a.equals(c0iia.LIZ)) {
            return false;
        }
        B b = this.LIZIZ;
        if (b == null) {
            if (c0iia.LIZIZ != null) {
                return false;
            }
        } else if (!b.equals(c0iia.LIZIZ)) {
            return false;
        }
        return true;
    }

    public C0IIA(A a, B b) {
        this.LIZ = a;
        this.LIZIZ = b;
    }
}
