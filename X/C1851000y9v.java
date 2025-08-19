package X;

import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0y9v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1851000y9v implements InterfaceC1850980y9t {
    public static final C1851000y9v a = new C1851000y9v();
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
