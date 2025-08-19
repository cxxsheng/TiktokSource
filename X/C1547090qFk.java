package X;

import android.view.View;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qFk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547090qFk {
    public static final C1547090qFk LIZLLL = new C1547090qFk();
    public static final Map<String, Map<String, Object>> LIZ = new LinkedHashMap();
    public static final Map<String, Map<String, Object>> LIZIZ = new LinkedHashMap();
    public static final Map<String, C1547150qFq> LIZJ = new LinkedHashMap();

    public static Map LIZ(String str) {
        Map<String, Map<String, Object>> map = LIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(str) == null) {
            map.put(str, new LinkedHashMap());
        }
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return (Map) obj;
    }

    public static Map LIZIZ(String str) {
        Map<String, Map<String, Object>> map = LIZIZ;
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        if (linkedHashMap.get(str) == null) {
            map.put(str, new LinkedHashMap());
        }
        Object obj = linkedHashMap.get(str);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        return (Map) obj;
    }

    public static List LIZJ(View view) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : ((LinkedHashMap) LIZJ).entrySet()) {
            View view2 = ((C1547150qFq) entry.getValue()).LIZ.get();
            if (view2 != null && view2.equals(view)) {
                arrayList.add(entry.getKey());
            }
        }
        return arrayList;
    }

    public static C1549030qIs LIZLLL(View view) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) LIZJ(view)).iterator();
        while (it.hasNext()) {
            arrayList.add(LIZ((String) it.next()));
        }
        return new C1549030qIs(arrayList);
    }

    public static C1549040qIt LJ(View view) {
        ArrayList arrayList = new ArrayList();
        Iterator it = ((ArrayList) LIZJ(view)).iterator();
        while (it.hasNext()) {
            arrayList.add(LIZIZ((String) it.next()));
        }
        return new C1549040qIt(arrayList);
    }
}
