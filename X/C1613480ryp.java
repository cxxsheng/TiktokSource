package X;

import java.util.ArrayList;

/* renamed from: X.0ryp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1613480ryp<T> extends AbstractC502560JgZ<InterfaceC1613490ryq<T>> {
    public final <D> void LIZ(D d) {
        InterfaceC1613490ryq interfaceC1613490ryq;
        synchronized (this.LIZ) {
            int size = ((ArrayList) this.LIZ).size() - 1;
            if (size >= 0) {
                while (true) {
                    int i = size - 1;
                    Object obj = ((ArrayList) this.LIZ).get(size);
                    if ((obj instanceof InterfaceC1613490ryq) && (interfaceC1613490ryq = (InterfaceC1613490ryq) obj) != null) {
                        interfaceC1613490ryq.onChange();
                    }
                    if (i < 0) {
                        break;
                    } else {
                        size = i;
                    }
                }
            }
        }
    }
}
