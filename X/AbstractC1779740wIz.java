package X;

/* renamed from: X.0wIz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1779740wIz extends AbstractC1779720wIx {
    public abstract void LIZLLL(StringBuilder sb, int i);

    public abstract int LJ(int i);

    public AbstractC1779740wIz(C1779130wI0 c1779130wI0) {
        super(c1779130wI0);
    }

    public final void LJFF(StringBuilder sb, int i, int i2) {
        int iLIZJ = this.LIZIZ.LIZJ(i, i2);
        LIZLLL(sb, iLIZJ);
        int iLJ = LJ(iLIZJ);
        int i3 = 100000;
        int i4 = 0;
        do {
            if (iLJ / i3 == 0) {
                sb.append('0');
            }
            i3 /= 10;
            i4++;
        } while (i4 < 5);
        sb.append(iLJ);
    }
}
