package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.0BGK, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BGK {
    public final Map<Integer, C0BGL> LIZ = new LinkedHashMap();
    public int LIZIZ;

    public final List<String> LIZ() {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((LinkedHashMap) this.LIZ).entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((C0BGL) ((Map.Entry) it.next()).getValue()).LIZIZ);
        }
        return arrayList;
    }
}
