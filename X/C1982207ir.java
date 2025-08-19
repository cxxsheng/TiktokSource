package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.07ir, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1982207ir {
    public final Map<String, List<InterfaceC2273431Dru>> LIZ = new HashMap();

    public final List<InterfaceC2273431Dru> LIZ(String str) {
        List<InterfaceC2273431Dru> list = (List) ((HashMap) this.LIZ).get(str);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            ((HashMap) this.LIZ).put(str, arrayList);
            return arrayList;
        }
        return list;
    }
}
