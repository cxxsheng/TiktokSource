package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C520301te {
    public static final boolean LIZIZ(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof Boolean) {
            return ((Boolean) obj).booleanValue();
        }
        if ((obj instanceof String) && (((CharSequence) obj).length() == 0 || Intrinsics.areEqual(obj, "false"))) {
            return false;
        }
        if ((obj instanceof Number) && Intrinsics.areEqual(obj, (Object) 0)) {
            return false;
        }
        return true;
    }

    public static final Map<Object, Object> LIZJ(Map<?, ?> toVarData) {
        Intrinsics.checkNotNullParameter(toVarData, "$this$toVarData");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<?, ?> entry : toVarData.entrySet()) {
            linkedHashMap.put(entry.getKey(), LIZ(entry.getValue()));
        }
        return linkedHashMap;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.ArrayList] */
    public static final Object LIZ(Object obj) {
        Object arrayList;
        if (obj instanceof Map) {
            return LIZJ((Map) obj);
        }
        int i = 0;
        if (obj instanceof List) {
            List list = (List) obj;
            if (list instanceof ArrayList) {
                for (Object obj2 : list) {
                    int i2 = i + 1;
                    if (i < 0) {
                        CollectionsKt__CollectionsKt.throwIndexOverflow();
                    }
                    ((ArrayList) list).set(i, LIZ(obj2));
                    i = i2;
                }
                return list;
            }
            arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(LIZ(it.next()));
            }
        } else if (obj instanceof JSONObject) {
            JSONObject jsonObjectToVarData = (JSONObject) obj;
            Intrinsics.checkNotNullParameter(jsonObjectToVarData, "$this$jsonObjectToVarData");
            arrayList = new LinkedHashMap();
            Iterator<String> itKeys = jsonObjectToVarData.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "this.keys()");
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                arrayList.put(next, LIZ(jsonObjectToVarData.opt(next)));
            }
        } else {
            if (!(obj instanceof JSONArray)) {
                return obj;
            }
            JSONArray jSONArray = (JSONArray) obj;
            arrayList = new ArrayList();
            int length = jSONArray.length();
            while (i < length) {
                arrayList.add(LIZ(jSONArray.opt(i)));
                i++;
            }
        }
        return arrayList;
    }
}
