package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YR2, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YR2 {
    public static final Map<String, Set<C0YR3>> LIZ = new HashMap();
    public static final LinkedList<Integer> LIZIZ = new LinkedList<>();
    public static InterfaceC621280OIh LIZJ;

    public static final int LIZJ() {
        Integer numPeek = LIZIZ.peek();
        if (numPeek != null) {
            return numPeek.intValue();
        }
        return 0;
    }

    public static final void LJFF(int i) {
        LinkedList<Integer> linkedList = LIZIZ;
        ArrayList arrayList = new ArrayList();
        Iterator<Integer> it = linkedList.iterator();
        while (it.hasNext()) {
            Integer next = it.next();
            if (i == next.intValue()) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            LIZIZ.remove(Integer.valueOf(((Number) it2.next()).intValue()));
        }
    }

    public static final void LJII(int i) {
        Map<String, Set<C0YR3>> map = LIZ;
        Intrinsics.checkNotNull(map);
        for (Set set : ((HashMap) map).values()) {
            Intrinsics.checkNotNull(set);
            Iterator it = set.iterator();
            while (it.hasNext()) {
                C0YR3 c0yr3 = (C0YR3) it.next();
                if (Intrinsics.areEqual(c0yr3.LIZ, "rank") && c0yr3.LIZJ == i) {
                    it.remove();
                }
            }
        }
    }

    public static final void LIZ(Map params, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry entry : params.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
    }

    public static final void LIZIZ(Map params, JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        for (Map.Entry entry : params.entrySet()) {
            jSONObject.put((String) entry.getKey(), entry.getValue());
        }
    }

    public static final Map<String, String> LIZLLL(Aweme aweme, String eventKey, String str) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Map<String, String> mapLJ = LJ(aweme, eventKey, str, LIZJ);
        LIZJ = null;
        return mapLJ;
    }

    public static final void LJI(String eventKey, String paramKey, C0YR1 method, int i) {
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(method, "method");
        Map<String, Set<C0YR3>> map = LIZ;
        Intrinsics.checkNotNull(map);
        Set linkedHashSet = (Set) ((HashMap) map).get(eventKey);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
            ((HashMap) map).put(eventKey, linkedHashSet);
        }
        linkedHashSet.add(new C0YR3(paramKey, method, i));
    }

    public static final Map<String, String> LJ(Aweme aweme, String eventKey, String str, InterfaceC621280OIh interfaceC621280OIh) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(eventKey, "eventKey");
        HashMap map = new HashMap();
        Map<String, Set<C0YR3>> map2 = LIZ;
        Intrinsics.checkNotNull(map2);
        Set set = (Set) ((HashMap) map2).get(eventKey);
        if (set != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : set) {
                if (((C0YR3) obj).LIZJ == LIZJ()) {
                    arrayList.add(obj);
                }
            }
            if (arrayList.size() > 0) {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    C0YR3 c0yr3 = (C0YR3) it.next();
                    C0YR1 c0yr1 = c0yr3.LIZIZ;
                    String str4 = "";
                    if (str == null) {
                        str2 = "";
                    } else {
                        str2 = str;
                    }
                    if (c0yr1.LIZJ(str2, aweme, LIZJ())) {
                        C0YR1 c0yr12 = c0yr3.LIZIZ;
                        if (str == null) {
                            str3 = "";
                        } else {
                            str3 = str;
                        }
                        String strLIZ = c0yr12.LIZ(aweme, str3, LIZJ(), interfaceC621280OIh);
                        if (!TextUtils.isEmpty(c0yr3.LIZ) && !TextUtils.isEmpty(strLIZ)) {
                            map.put(c0yr3.LIZ, strLIZ);
                        }
                        C0YR1 c0yr13 = c0yr3.LIZIZ;
                        if (str != null) {
                            str4 = str;
                        }
                        Map<String, String> mapLIZIZ = c0yr13.LIZIZ(aweme, str4, LIZJ(), interfaceC621280OIh);
                        if (mapLIZIZ != null) {
                            for (Map.Entry<String, String> entry : mapLIZIZ.entrySet()) {
                                if (!TextUtils.isEmpty(entry.getKey()) && !TextUtils.isEmpty(entry.getValue())) {
                                    String key = entry.getKey();
                                    Intrinsics.checkNotNull(key);
                                    String value = entry.getValue();
                                    Intrinsics.checkNotNull(value);
                                    map.put(key, value);
                                }
                            }
                        }
                    }
                }
            }
        }
        return map;
    }
}
