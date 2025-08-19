package X;

import org.commonmark.node.FencedCodeBlock;

/* renamed from: X.1Fyp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2328681Fyp extends AbstractC2328741Fyv {
    public final FencedCodeBlock LIZ;
    public String LIZIZ;
    public final StringBuilder LIZJ;

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJI() {
        this.LIZ.setInfo(C2328461FyT.LIZ(this.LIZIZ.trim()));
        this.LIZ.setLiteral(this.LIZJ.toString());
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public void LJFF(CharSequence charSequence) {
        if (this.LIZIZ == null) {
            this.LIZIZ = charSequence.toString();
        } else {
            this.LIZJ.append(charSequence);
            this.LIZJ.append('\n');
        }
    }

    @Override // X.InterfaceC2329071FzS
    public C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        int i = c2328811Fz2.LJ;
        int i2 = c2328811Fz2.LIZIZ;
        CharSequence charSequence = c2328811Fz2.LIZ;
        if (c2328811Fz2.LJI < 4) {
            FencedCodeBlock fencedCodeBlock = this.LIZ;
            char c = fencedCodeBlock.LIZLLL;
            int i3 = fencedCodeBlock.LJ;
            int iLIZIZ = C2328491FyW.LIZIZ(c, i, charSequence.length(), charSequence) - i;
            if (iLIZIZ >= i3 && C2328491FyW.LIZJ(i + iLIZIZ, charSequence.length(), charSequence) == charSequence.length()) {
                return C2329171Fzc.LIZIZ();
            }
        }
        int length = charSequence.length();
        for (int i4 = this.LIZ.LJFF; i4 > 0 && i2 < length && charSequence.charAt(i2) == ' '; i4--) {
            i2++;
        }
        return C2329171Fzc.LIZ(i2);
    }

    public C2328681Fyp(char c, int i, int i2) {
        FencedCodeBlock fencedCodeBlock = new FencedCodeBlock();
        this.LIZ = fencedCodeBlock;
        this.LIZJ = new StringBuilder();
        fencedCodeBlock.LIZLLL = c;
        fencedCodeBlock.LJ = i;
        fencedCodeBlock.LJFF = i2;
    }
}
