package X;

/* renamed from: X.14cF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20344014cF<T> {
    public final long LIZ;
    public final T LIZIZ;

    public final int hashCode() {
        int iHashCode;
        long j = this.LIZ;
        int i = (((int) (j ^ (j >>> 32))) + 31) * 31;
        T t2 = this.LIZIZ;
        if (t2 == null) {
            iHashCode = 0;
        } else {
            iHashCode = t2.hashCode();
        }
        return i + iHashCode;
    }

    public final String toString() {
        return String.format("Timestamped(timestampMillis = %d, value = %s)", Long.valueOf(this.LIZ), this.LIZIZ.toString());
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || !(obj instanceof C20344014cF)) {
            return false;
        }
        C20344014cF c20344014cF = (C20344014cF) obj;
        if (this.LIZ == c20344014cF.LIZ) {
            T t2 = this.LIZIZ;
            T t3 = c20344014cF.LIZIZ;
            if (t2 == t3 || (t2 != null && t2.equals(t3))) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C20344014cF(long j, T t2) {
        this.LIZIZ = t2;
        this.LIZ = j;
    }
}
