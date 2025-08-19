package X;

/* renamed from: X.0SYZ, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SYZ<F, S, T> {
    public final F LIZ;
    public final S LIZIZ;
    public final T LIZJ;

    public final int hashCode() {
        int iHashCode;
        int iHashCode2;
        F f = this.LIZ;
        int iHashCode3 = 0;
        if (f == null) {
            iHashCode = 0;
        } else {
            iHashCode = f.hashCode();
        }
        S s = this.LIZIZ;
        if (s == null) {
            iHashCode2 = 0;
        } else {
            iHashCode2 = s.hashCode();
        }
        int i = iHashCode ^ iHashCode2;
        T t2 = this.LIZJ;
        if (t2 != null) {
            iHashCode3 = t2.hashCode();
        }
        return i ^ iHashCode3;
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C0SYZ)) {
            return false;
        }
        C0SYZ c0syz = (C0SYZ) obj;
        F f = c0syz.LIZ;
        F f2 = this.LIZ;
        if (f != f2 && (f == null || !f.equals(f2))) {
            return false;
        }
        S s = c0syz.LIZIZ;
        S s2 = this.LIZIZ;
        if (s != s2 && (s == null || !s.equals(s2))) {
            return false;
        }
        T t2 = c0syz.LIZJ;
        T t3 = this.LIZJ;
        if (t2 != t3 && (t2 == null || !t2.equals(t3))) {
            return false;
        }
        return true;
    }

    public C0SYZ(F f, S s, T t2) {
        this.LIZ = f;
        this.LIZIZ = s;
        this.LIZJ = t2;
    }
}
