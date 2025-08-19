package X;

import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0bBz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968160bBz implements InterfaceC968180bC1 {
    public static final List<WeakReference<InterfaceC968180bC1>> LIZ = new ArrayList();

    @Override // X.InterfaceC968180bC1
    public final List getSettings() {
        return new ArrayList();
    }

    @Override // X.InterfaceC968180bC1
    public final void LIZ(String str) {
        InterfaceC968180bC1 interfaceC968180bC1;
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(LIZ);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Reference reference = (Reference) it.next();
            if (reference != null && (interfaceC968180bC1 = (InterfaceC968180bC1) reference.get()) != null) {
                interfaceC968180bC1.LIZ(str);
            }
        }
    }
}
