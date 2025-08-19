package X;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* renamed from: X.07ip, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C1982007ip {
    public final Map<String, List<InterfaceC2273521Ds3>> LIZ = new HashMap();

    public final List<InterfaceC2273521Ds3> LIZ(String str) {
        List<InterfaceC2273521Ds3> list = (List) ((HashMap) this.LIZ).get(str);
        if (list == null) {
            ArrayList arrayList = new ArrayList();
            ((HashMap) this.LIZ).put(str, arrayList);
            return arrayList;
        }
        return list;
    }
}
