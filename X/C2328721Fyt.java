package X;

/* renamed from: X.1Fyt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2328721Fyt extends AbstractC2328741Fyv {
    public final C2328591Fyg LIZ = new C2328591Fyg();
    public final StringBuilder LIZIZ = new StringBuilder();
    public final int LIZJ;

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJI() {
        this.LIZ.LIZLLL = this.LIZIZ.toString();
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJFF(CharSequence charSequence) {
        this.LIZIZ.append(charSequence);
        this.LIZIZ.append('\n');
    }

    public C2328721Fyt(int i) {
        this.LIZJ = i;
    }

    @Override // X.InterfaceC2329071FzS
    public C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        int i;
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        int i2 = c2328811Fz2.LJ;
        CharSequence charSequence = c2328811Fz2.LIZ;
        int length = charSequence.length();
        if (c2328811Fz2.LJI < 4) {
            int i3 = i2;
            while (true) {
                if (i3 < length) {
                    if ('$' != charSequence.charAt(i3)) {
                        i = i3 - i2;
                        break;
                    }
                    i3++;
                } else {
                    i = length - i2;
                    break;
                }
            }
            int i4 = this.LIZJ;
            if (i == i4 && C2328491FyW.LIZIZ(' ', i2 + i4, length, charSequence) == length) {
                return C2329171Fzc.LIZIZ();
            }
        }
        return C2329171Fzc.LIZ(c2328811Fz2.LIZIZ);
    }
}
