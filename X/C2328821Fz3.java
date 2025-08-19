package X;

import org.commonmark.internal.LinkReferenceDefinitionParser;
import org.commonmark.node.Paragraph;

/* renamed from: X.1Fz3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2328821Fz3 extends AbstractC2328741Fyv {
    public final Paragraph LIZ;
    public final LinkReferenceDefinitionParser LIZIZ;

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.InterfaceC2329071FzS
    public final AbstractC2328551Fyc LJ() {
        return this.LIZ;
    }

    public C2328821Fz3() {
        this(null);
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LJI() {
        if (this.LIZIZ.LIZIZ.length() == 0) {
            this.LIZ.LJFF();
        }
    }

    @Override // X.InterfaceC2329071FzS
    public final C2329171Fzc LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn) {
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        if (!c2328811Fz2.LJII) {
            return C2329171Fzc.LIZ(c2328811Fz2.LIZIZ);
        }
        return null;
    }

    public C2328821Fz3(InterfaceC2328781Fyz interfaceC2328781Fyz) {
        this.LIZ = new Paragraph();
        this.LIZIZ = new LinkReferenceDefinitionParser(interfaceC2328781Fyz);
    }

    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    public final void LIZIZ(InterfaceC2328651Fym interfaceC2328651Fym) {
        StringBuilder sb = this.LIZIZ.LIZIZ;
        if (sb.length() > 0) {
            interfaceC2328651Fym.LIZ(this.LIZ, sb.toString());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:? A[LOOP:0: B:6:0x0018->B:104:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x002f A[SYNTHETIC] */
    @Override // X.AbstractC2328741Fyv, X.InterfaceC2329071FzS
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJFF(java.lang.CharSequence r10) {
        /*
            Method dump skipped, instructions count: 458
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2328821Fz3.LJFF(java.lang.CharSequence):void");
    }
}
