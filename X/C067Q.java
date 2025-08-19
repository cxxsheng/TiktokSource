package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.067Q, reason: invalid class name */
/* loaded from: classes34.dex */
public abstract class C067Q<P> {
    public final List<C067R<P>> LIZ = new ArrayList();

    public final boolean LIZ(P p) {
        Iterator it = ((ArrayList) this.LIZ).iterator();
        while (it.hasNext()) {
            if (((C067R) it.next()).LIZ(p)) {
                return true;
            }
        }
        return false;
    }
}
