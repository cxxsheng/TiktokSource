package X;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* renamed from: X.0N1x, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591540N1x {
    public final Map<String, LinkedList<C0N20>> LIZ = new LinkedHashMap();

    public final void LIZ() {
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            Iterator it2 = ((Iterable) ((Map.Entry) it.next()).getValue()).iterator();
            while (it2.hasNext()) {
                ((C0N20) it2.next()).LIZIZ.release();
            }
        }
        ((LinkedHashMap) this.LIZ).clear();
    }
}
