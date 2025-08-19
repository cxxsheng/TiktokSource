package X;

/* renamed from: X.1FzJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2328981FzJ extends AbstractC2329211Fzg {
    @Override // X.InterfaceC2329181Fzd
    public AbstractC2329221Fzh LIZ(InterfaceC2328661Fyn interfaceC2328661Fyn, InterfaceC2329231Fzi interfaceC2329231Fzi) {
        int i;
        C2328811Fz2 c2328811Fz2 = (C2328811Fz2) interfaceC2328661Fyn;
        if (c2328811Fz2.LJI >= 4) {
            return null;
        }
        int i2 = c2328811Fz2.LJ;
        CharSequence charSequence = c2328811Fz2.LIZ;
        int length = charSequence.length();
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
        if (i < 1 || C2328491FyW.LIZIZ(' ', i2 + i, length, charSequence) != length) {
            return null;
        }
        C2329111FzW c2329111FzW = new C2329111FzW(new C2328721Fyt(i));
        c2329111FzW.LIZIZ = length + 1;
        return c2329111FzW;
    }
}
