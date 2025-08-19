package X;

/* renamed from: X.0wIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1779720wIx extends AbstractC1779670wIs {
    public AbstractC1779720wIx(C1779130wI0 c1779130wI0) {
        super(c1779130wI0);
    }

    public final void LIZIZ(StringBuilder sb, int i) {
        sb.append("(01)");
        int length = sb.length();
        sb.append('9');
        LIZJ(sb, i, length);
    }

    public final void LIZJ(StringBuilder sb, int i, int i2) {
        int i3 = 0;
        for (int i4 = 0; i4 < 4; i4++) {
            int iLIZJ = this.LIZIZ.LIZJ((i4 * 10) + i, 10);
            if (iLIZJ / 100 == 0) {
                sb.append('0');
            }
            if (iLIZJ / 10 == 0) {
                sb.append('0');
            }
            sb.append(iLIZJ);
        }
        int i5 = 0;
        int i6 = 0;
        do {
            int iCharAt = sb.charAt(i5 + i2) - '0';
            if ((i5 & 1) == 0) {
                iCharAt *= 3;
            }
            i6 += iCharAt;
            i5++;
        } while (i5 < 13);
        int i7 = 10 - (i6 % 10);
        if (i7 != 10) {
            i3 = i7;
        }
        sb.append(i3);
    }
}
