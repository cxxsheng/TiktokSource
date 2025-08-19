package X;

/* renamed from: X.1HuN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public final class C2376881HuN {
    public final int LIZ;
    public int LIZIZ;

    public final String toString() {
        C2376821HuH c2376821HuH = new C2376821HuH(16);
        c2376821HuH.LIZ('[');
        c2376821HuH.LIZIZ(Integer.toString(0));
        c2376821HuH.LIZ('>');
        c2376821HuH.LIZIZ(Integer.toString(this.LIZIZ));
        c2376821HuH.LIZ('>');
        c2376821HuH.LIZIZ(Integer.toString(this.LIZ));
        c2376821HuH.LIZ(']');
        return c2376821HuH.toString();
    }

    public C2376881HuN(int i) {
        if (i >= 0) {
            this.LIZ = i;
            this.LIZIZ = 0;
            return;
        }
        throw new IndexOutOfBoundsException("Lower bound cannot be greater then upper bound");
    }

    public final void LIZ(int i) {
        if (i >= 0) {
            if (i <= this.LIZ) {
                this.LIZIZ = i;
                return;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IndexOutOfBoundsException();
    }
}
