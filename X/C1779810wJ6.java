package X;

/* renamed from: X.0wJ6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1779810wJ6 extends AbstractC1779820wJ7 {
    public final short LIZJ;
    public final short LIZLLL;

    public final String toString() {
        short s = this.LIZJ;
        short s2 = this.LIZLLL;
        return "<" + Integer.toBinaryString((s & ((1 << s2) - 1)) | (1 << s2) | (1 << this.LIZLLL)).substring(1) + '>';
    }

    @Override // X.AbstractC1779820wJ7
    public final void LIZ(C1779130wI0 c1779130wI0, byte[] bArr) {
        c1779130wI0.LIZIZ(this.LIZJ, this.LIZLLL);
    }

    public C1779810wJ6(AbstractC1779820wJ7 abstractC1779820wJ7, int i, int i2) {
        super(abstractC1779820wJ7);
        this.LIZJ = (short) i;
        this.LIZLLL = (short) i2;
    }
}
