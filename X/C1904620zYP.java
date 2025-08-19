package X;

import java.util.Arrays;

/* renamed from: X.0zYP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1904620zYP<V> {
    public final V LIZ;
    public final Throwable LIZIZ;

    public final int hashCode() {
        return Arrays.hashCode(new Object[]{this.LIZ, this.LIZIZ});
    }

    public C1904620zYP(V v) {
        this.LIZ = v;
    }

    public C1904620zYP(Throwable th) {
        this.LIZIZ = th;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1904620zYP)) {
            return false;
        }
        C1904620zYP c1904620zYP = (C1904620zYP) obj;
        V v = this.LIZ;
        if (v != null && v.equals(c1904620zYP.LIZ)) {
            return true;
        }
        Throwable th = this.LIZIZ;
        if (th == null || c1904620zYP.LIZIZ == null) {
            return false;
        }
        return th.toString().equals(this.LIZIZ.toString());
    }
}
