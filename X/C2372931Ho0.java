package X;

/* renamed from: X.1Ho0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372931Ho0 extends C2373001Ho7 {
    public final C2372881Hnv[] b;
    public int c;

    static {
        new C2372931Ho0(0);
    }

    public final int LJFF() {
        int i = this.c;
        if (i < 0) {
            int length = this.b.length;
            i = 0;
            for (int i2 = 0; i2 < length; i2++) {
                if (this.b[i2] != null) {
                    i++;
                }
            }
            this.c = i;
        }
        return i;
    }

    public final int hashCode() {
        int iHashCode;
        int length = this.b.length;
        int i = 0;
        for (int i2 = 0; i2 < length; i2++) {
            C2372881Hnv c2372881Hnv = this.b[i2];
            if (c2372881Hnv == null) {
                iHashCode = 0;
            } else {
                iHashCode = c2372881Hnv.hashCode();
            }
            i = (i * 31) + iHashCode;
        }
        return i;
    }

    public final String toString() {
        int length = this.b.length;
        StringBuilder sb = new StringBuilder(length * 25);
        sb.append('{');
        boolean z = false;
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881Hnv = this.b[i];
            if (c2372881Hnv != null) {
                if (z) {
                    sb.append(", ");
                } else {
                    z = true;
                }
                sb.append(c2372881Hnv);
            }
        }
        sb.append('}');
        return sb.toString();
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2372931Ho0(int i) {
        boolean z;
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        super(z);
        this.b = new C2372881Hnv[i];
        this.c = 0;
    }

    public final C2372881Hnv LIZLLL(int i) {
        try {
            return this.b[i];
        } catch (ArrayIndexOutOfBoundsException unused) {
            throw new IllegalArgumentException("bogus reg");
        }
    }

    public final void LJ(C2372881Hnv c2372881Hnv) {
        int i;
        C2372881Hnv c2372881Hnv2;
        LIZJ();
        if (c2372881Hnv != null) {
            this.c = -1;
            try {
                int i2 = c2372881Hnv.a;
                C2372881Hnv[] c2372881HnvArr = this.b;
                c2372881HnvArr[i2] = c2372881Hnv;
                if (i2 > 0 && (c2372881Hnv2 = c2372881HnvArr[i2 - 1]) != null && c2372881Hnv2.LIZJ() == 2) {
                    this.b[i] = null;
                }
                if (c2372881Hnv.LIZJ() == 2) {
                    this.b[i2 + 1] = null;
                    return;
                }
                return;
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IllegalArgumentException("spec.getReg() out of range");
            }
        }
        throw new NullPointerException("spec == null");
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof C2372931Ho0)) {
            return false;
        }
        C2372931Ho0 c2372931Ho0 = (C2372931Ho0) obj;
        C2372881Hnv[] c2372881HnvArr = c2372931Ho0.b;
        int length = this.b.length;
        if (length != c2372881HnvArr.length || LJFF() != c2372931Ho0.LJFF()) {
            return false;
        }
        for (int i = 0; i < length; i++) {
            C2372881Hnv c2372881Hnv = this.b[i];
            Object obj2 = c2372881HnvArr[i];
            if (c2372881Hnv != obj2 && (c2372881Hnv == null || !c2372881Hnv.equals(obj2))) {
                return false;
            }
        }
        return true;
    }
}
