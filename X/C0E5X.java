package X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* renamed from: X.0E5X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0E5X {
    public static C363060E5d LIZ(Map map) {
        Map mapLJFF;
        ArrayList arrayList;
        C363060E5d c363060E5dLIZ;
        C363060E5d c363060E5dLIZ2;
        String str = (String) map.get("type");
        Map map2 = (Map) map.get("fields");
        C359060Dvh c359060Dvh = null;
        ArrayList arrayList2 = null;
        if (map2 != null) {
            mapLJFF = C02GR.LJFF(map2);
        } else {
            mapLJFF = null;
        }
        Map map3 = (Map) map.get("next");
        if (map3 != null) {
            List<Map> list = (List) map3.get("success");
            if (list != null) {
                arrayList = new ArrayList();
                for (Map map4 : list) {
                    if (map4 != null && (c363060E5dLIZ2 = LIZ(map4)) != null) {
                        arrayList.add(c363060E5dLIZ2);
                    }
                }
            } else {
                arrayList = null;
            }
            List<Map> list2 = (List) map3.get("failed");
            if (list2 != null) {
                arrayList2 = new ArrayList();
                for (Map map5 : list2) {
                    if (map5 != null && (c363060E5dLIZ = LIZ(map5)) != null) {
                        arrayList2.add(c363060E5dLIZ);
                    }
                }
            }
            c359060Dvh = new C359060Dvh(arrayList, arrayList2);
        }
        return new C363060E5d(str, mapLJFF, c359060Dvh, (String) map.get("event_control_flow"));
    }
}
