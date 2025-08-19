package X;

/* renamed from: X.1Ekp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2294521Ekp {
    public final int LIZ;
    public final int LIZIZ;

    public final int hashCode() {
        return this.LIZ << (this.LIZIZ + 16);
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2294521Ekp)) {
            return false;
        }
        C2294521Ekp c2294521Ekp = (C2294521Ekp) obj;
        if (c2294521Ekp.LIZ != this.LIZ || c2294521Ekp.LIZIZ != this.LIZIZ) {
            return false;
        }
        return true;
    }

    public C2294521Ekp(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
