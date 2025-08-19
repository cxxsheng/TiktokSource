package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1FC4, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1FC4 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final List<C1FC7> LIZ = new ArrayList();

    public C1FC4(String str) {
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final C1FC7 LIZ(C1FC3<C1FC7> c1fc3) {
        Object next;
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (true) {
            if (it.hasNext()) {
                next = it.next();
                if (c1fc3.apply(next)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        return (C1FC7) next;
    }
}
