package X;

import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0en0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1106430en0 implements InterfaceC1131960fSB {
    public static final C1106430en0 a = new C1106430en0();
    public static final Set<InterfaceC1106450en2> b = new LinkedHashSet();
    public static boolean c;

    @Override // X.InterfaceC1131960fSB
    public final void LJJIL() {
        c = false;
        Iterator<InterfaceC1106450en2> it = b.iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // X.InterfaceC1131960fSB
    public final void LJJJ() {
        c = true;
        Iterator<InterfaceC1106450en2> it = b.iterator();
        while (it.hasNext()) {
            it.next().onStart();
        }
    }

    public final void LIZLLL(InterfaceC1106450en2 interfaceC1106450en2, boolean z) {
        if (interfaceC1106450en2 != null) {
            Set<InterfaceC1106450en2> set = b;
            if (!set.contains(interfaceC1106450en2)) {
                set.add(interfaceC1106450en2);
                if (z) {
                    if (c) {
                        interfaceC1106450en2.onStart();
                    } else {
                        interfaceC1106450en2.onPause();
                    }
                }
            }
        }
    }
}
