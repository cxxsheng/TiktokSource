package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.0viH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1756980viH {
    public final Map<String, ArrayList<InterfaceC1756990viI>> LIZ = new HashMap();

    public final void LIZ(String str) {
        ArrayList arrayList = (ArrayList) ((HashMap) this.LIZ).get("delete_old_pkg_signature");
        if (arrayList != null && arrayList.size() != 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                InterfaceC1756990viI interfaceC1756990viI = (InterfaceC1756990viI) it.next();
                if ("step_before".equals(str)) {
                    interfaceC1756990viI.LIZIZ();
                } else if ("step_after".equals(str)) {
                    interfaceC1756990viI.LIZ();
                }
            }
        }
    }
}
