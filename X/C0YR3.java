package X;

/* renamed from: X.0YR3, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YR3 {
    public final String LIZ;
    public final C0YR1 LIZIZ;
    public final int LIZJ;

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZJ;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C0YR3.class != obj.getClass()) {
            return false;
        }
        C0YR3 c0yr3 = (C0YR3) obj;
        if (this.LIZJ != c0yr3.LIZJ) {
            return false;
        }
        return this.LIZ.equals(c0yr3.LIZ);
    }

    public C0YR3(String str, C0YR1 c0yr1, int i) {
        this.LIZ = str;
        this.LIZIZ = c0yr1;
        this.LIZJ = i;
    }
}
