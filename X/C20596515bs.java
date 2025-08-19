package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.15bs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20596515bs implements InterfaceC20599215cJ {
    public final List<List<?>> LIZ = new ArrayList();
    public final List<InterfaceC20598615cD> LIZIZ = new ArrayList();

    public final int LIZIZ() {
        int size = 0;
        for (int i = 0; i < ((ArrayList) this.LIZ).size(); i++) {
            List list = (List) ((ArrayList) this.LIZ).get(i);
            InterfaceC20598615cD interfaceC20598615cD = (InterfaceC20598615cD) ((ArrayList) this.LIZIZ).get(i);
            if (interfaceC20598615cD != null) {
                interfaceC20598615cD.isShow();
                if (list != null) {
                    size += list.size();
                }
            }
        }
        return size;
    }

    public final Object LIZ(int i) {
        for (int i2 = 0; i2 < ((ArrayList) this.LIZ).size(); i2++) {
            List list = (List) ((ArrayList) this.LIZ).get(i2);
            InterfaceC20598615cD interfaceC20598615cD = (InterfaceC20598615cD) ((ArrayList) this.LIZIZ).get(i2);
            if (interfaceC20598615cD != null) {
                interfaceC20598615cD.isShow();
                if (list == null) {
                    continue;
                } else {
                    if (i < list.size()) {
                        return list.get(i);
                    }
                    i -= list.size();
                }
            }
        }
        return null;
    }
}
