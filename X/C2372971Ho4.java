package X;

/* renamed from: X.1Ho4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2372971Ho4 extends C2373001Ho7 {
    public static final C2372971Ho4 e;
    public int[] b;
    public int c;
    public boolean d;

    public C2372971Ho4() {
        this(4);
    }

    static {
        C2372971Ho4 c2372971Ho4 = new C2372971Ho4(0);
        e = c2372971Ho4;
        c2372971Ho4.a = false;
    }

    public final int hashCode() {
        int i = 0;
        for (int i2 = 0; i2 < this.c; i2++) {
            i = (i * 31) + this.b[i2];
        }
        return i;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder((this.c * 5) + 10);
        sb.append('{');
        for (int i = 0; i < this.c; i++) {
            if (i != 0) {
                sb.append(", ");
            }
            sb.append(this.b[i]);
        }
        sb.append('}');
        return sb.toString();
    }

    public C2372971Ho4(int i) {
        super(true);
        try {
            this.b = new int[i];
            this.c = 0;
            this.d = true;
        } catch (NegativeArraySizeException unused) {
            throw new IllegalArgumentException("size < 0");
        }
    }

    public final int LJ(int i) {
        if (i < this.c) {
            try {
                return this.b[i];
            } catch (ArrayIndexOutOfBoundsException unused) {
                throw new IndexOutOfBoundsException("n < 0");
            }
        }
        throw new IndexOutOfBoundsException("n >= size()");
    }

    public final void LIZLLL(int i) {
        LIZJ();
        int i2 = this.c;
        int[] iArr = this.b;
        boolean z = false;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[((i2 * 3) / 2) + 10];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.b = iArr2;
        }
        int[] iArr3 = this.b;
        int i3 = this.c;
        int i4 = i3 + 1;
        this.c = i4;
        iArr3[i3] = i;
        if (this.d && i4 > 1) {
            if (i >= iArr3[i4 - 2]) {
                z = true;
            }
            this.d = z;
        }
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof C2372971Ho4)) {
            return false;
        }
        C2372971Ho4 c2372971Ho4 = (C2372971Ho4) obj;
        if (this.d != c2372971Ho4.d || this.c != c2372971Ho4.c) {
            return false;
        }
        for (int i = 0; i < this.c; i++) {
            if (this.b[i] != c2372971Ho4.b[i]) {
                return false;
            }
        }
        return true;
    }

    public final void LJFF(int i, int i2) {
        LIZJ();
        if (i < this.c) {
            try {
                this.b[i] = i2;
                this.d = false;
                return;
            } catch (ArrayIndexOutOfBoundsException unused) {
                if (i < 0) {
                    throw new IllegalArgumentException("n < 0");
                }
                return;
            }
        }
        throw new IndexOutOfBoundsException("n >= size()");
    }
}
