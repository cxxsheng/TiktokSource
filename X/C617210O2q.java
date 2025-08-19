package X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.lynx.tasm.TemplateData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0O2q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617210O2q {
    @JvmStatic
    public static C617220O2r LIZ(Map map) {
        Map map2;
        C617220O2r c617220O2r = new C617220O2r();
        Object objLIZIZ = LIZIZ(map);
        if (objLIZIZ instanceof Map) {
            map2 = (Map) objLIZIZ;
        } else {
            map2 = null;
        }
        TemplateData templateDataFromMap = TemplateData.fromMap(map2);
        Intrinsics.checkNotNullExpressionValue(templateDataFromMap, "fromMap(optValue)");
        c617220O2r.LIZ = templateDataFromMap;
        return c617220O2r;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.ArrayList] */
    @JvmStatic
    public static Object LIZIZ(Object obj) {
        Object arrayList;
        if (obj == null) {
            return null;
        }
        if (obj instanceof List) {
            arrayList = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                arrayList.add(LIZIZ(it.next()));
            }
        } else if (obj instanceof Map) {
            arrayList = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (entry.getKey() instanceof String) {
                    Object key = entry.getKey();
                    Intrinsics.checkNotNull(key, "null cannot be cast to non-null type kotlin.String");
                    arrayList.put(key, LIZIZ(entry.getValue()));
                }
            }
        } else if (obj instanceof Bundle) {
            arrayList = new LinkedHashMap();
            BaseBundle baseBundle = (BaseBundle) obj;
            Set<String> setKeySet = baseBundle.keySet();
            Intrinsics.checkNotNullExpressionValue(setKeySet, "value.keySet()");
            for (String it2 : setKeySet) {
                Intrinsics.checkNotNullExpressionValue(it2, "it");
                arrayList.put(it2, LIZIZ(baseBundle.get(it2)));
            }
        } else if (obj instanceof JSONObject) {
            arrayList = new LinkedHashMap();
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "value.keys()");
            while (itKeys.hasNext()) {
                String it3 = itKeys.next();
                Intrinsics.checkNotNullExpressionValue(it3, "it");
                arrayList.put(it3, LIZIZ(jSONObject.get(it3)));
            }
        } else if (obj instanceof JSONArray) {
            arrayList = new ArrayList();
            JSONArray jSONArray = (JSONArray) obj;
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                arrayList.add(LIZIZ(jSONArray.get(i)));
            }
        } else {
            return obj;
        }
        return arrayList;
    }
}
