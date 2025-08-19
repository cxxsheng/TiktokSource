package X;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UZV, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0UZV {
    public static final /* synthetic */ int LIZ = 0;

    public static C0UZW LIZIZ(Map map) {
        String str;
        List list;
        ArrayList arrayList = null;
        if (map == null) {
            return null;
        }
        Object obj = map.get("trigger_type");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = map.get("trigger_source");
        if ((obj2 instanceof List) && (list = (List) obj2) != null) {
            arrayList = new ArrayList();
            for (Object obj3 : list) {
                if (obj3 instanceof String) {
                    arrayList.add(obj3);
                }
            }
        }
        return new C0UZW(str, arrayList);
    }

    public static boolean LIZJ(C0UY5 element, String str) {
        C0UZW c0uzwLIZIZ;
        String strLIZIZ;
        String strLIZIZ2;
        C0UZW c0uzwLIZIZ2;
        List<String> listLIZ;
        Intrinsics.checkNotNullParameter(element, "element");
        if (Intrinsics.areEqual(element.LIZJ(), "data")) {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(null)) {
                C0UZW c0uzwLIZIZ3 = LIZIZ(element.LIZ());
                if (c0uzwLIZIZ3 != null && (strLIZIZ2 = c0uzwLIZIZ3.LIZIZ()) != null && strLIZIZ2.equals(str) && (c0uzwLIZIZ2 = LIZIZ(element.LIZ())) != null && (listLIZ = c0uzwLIZIZ2.LIZ()) != null && CollectionsKt___CollectionsKt.contains(listLIZ, null)) {
                    return true;
                }
                return false;
            }
            if (!TextUtils.isEmpty(str) && (c0uzwLIZIZ = LIZIZ(element.LIZ())) != null && (strLIZIZ = c0uzwLIZIZ.LIZIZ()) != null && strLIZIZ.equals(str)) {
                return true;
            }
            return false;
        }
        List<C0UY5> listLIZIZ = element.LIZIZ();
        if (listLIZIZ != null) {
            if ((listLIZIZ instanceof Collection) && listLIZIZ.isEmpty()) {
                return false;
            }
            Iterator<T> it = listLIZIZ.iterator();
            while (it.hasNext()) {
                if (LIZJ((C0UY5) it.next(), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public static void LIZ(String trigger, String str, Map map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        Set linkedHashSet = (Set) linkedHashMap.get(trigger);
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet();
        }
        if (str != null && !TextUtils.isEmpty(str)) {
            linkedHashSet.add(str);
        }
        linkedHashMap.put(trigger, linkedHashSet);
    }
}
