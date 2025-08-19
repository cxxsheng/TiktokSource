package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0y9r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1850960y9r implements InterfaceC1850980y9t {
    public static final C1850960y9r a = new C1850960y9r();
    public static final List<WeakReference<InterfaceC1850980y9t>> b = new ArrayList();

    @Override // X.InterfaceC1850980y9t
    public final void LJJLL(boolean z) {
        Iterator<WeakReference<InterfaceC1850980y9t>> it = b.iterator();
        while (it.hasNext()) {
            InterfaceC1850980y9t interfaceC1850980y9t = it.next().get();
            if (interfaceC1850980y9t != null) {
                interfaceC1850980y9t.LJJLL(z);
            }
        }
    }
}
