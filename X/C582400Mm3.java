package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0Mm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C582400Mm3 implements InterfaceC582820Mmj {
    public final Set<InterfaceC582820Mmj> a = new LinkedHashSet();

    @Override // X.InterfaceC582820Mmj
    public final void LJJIIJZLJL() {
        Iterator<InterfaceC582820Mmj> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJJIIJZLJL();
        }
    }

    @Override // X.InterfaceC582820Mmj
    public final void LJJLIL() {
        Iterator<InterfaceC582820Mmj> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().LJJLIL();
        }
    }
}
