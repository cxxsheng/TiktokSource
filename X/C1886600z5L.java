package X;

/* renamed from: X.0z5L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1886600z5L extends AbstractC1886620z5N {
    public char[] LIZIZ;
    public int LIZJ;

    @Override // X.AbstractC1886620z5N
    public final void LIZJ() {
        this.LIZJ = 0;
    }

    @Override // X.AbstractC1886620z5N
    public final boolean LIZIZ() {
        if (this.LIZJ > 0) {
            return true;
        }
        return false;
    }

    public final String toString() {
        return new String(this.LIZIZ, 0, this.LIZJ);
    }

    public C1886600z5L(int i) {
        super(i);
        this.LIZIZ = new char[i];
    }

    @Override // X.AbstractC1886620z5N
    public final void LIZ(char c) {
        int i = this.LIZJ;
        char[] cArr = this.LIZIZ;
        if (i >= cArr.length) {
            char[] cArr2 = new char[cArr.length + (this.LIZ * 2)];
            System.arraycopy(cArr, 0, cArr2, 0, cArr.length);
            this.LIZIZ = cArr2;
        }
        char[] cArr3 = this.LIZIZ;
        int i2 = this.LIZJ;
        this.LIZJ = i2 + 1;
        cArr3[i2] = c;
    }
}
