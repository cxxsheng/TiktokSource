package X;

import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@ABKey("search_tab_op_config")
/* renamed from: X.01Va, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C385501Va {
    public static final Map<String, Integer> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [java.util.Map] */
    static {
        HashMap map = new HashMap();
        if (C385601Vb.LIZ) {
            map.put("ai", 1);
        }
        ?? r0 = (Map) ABManager.getInstance().getValueSafely(true, "search_tab_op_config", 31744, Map.class, null);
        if (r0 != 0) {
            map = r0;
        }
        LIZ = map;
    }

    public static List LIZ() {
        Map<String, Integer> map = LIZ;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            if (entry.getValue().intValue() == 1) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        Iterator it = linkedHashMap.entrySet().iterator();
        while (it.hasNext()) {
            arrayList.add(((Map.Entry) it.next()).getKey());
        }
        return arrayList;
    }
}
