package X;

import android.os.BaseBundle;
import android.os.Bundle;
import com.bytedance.lynx.hybrid.utils.LogLevel;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O2o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C617190O2o {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v1, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.util.HashMap, java.util.LinkedHashMap] */
    /* JADX WARN: Type inference failed for: r4v5, types: [java.util.ArrayList] */
    @JvmStatic
    public static Object LIZ(Object obj) throws JSONException {
        Object obj2;
        Object linkedHashMap;
        if (obj == null) {
            return null;
        }
        InterfaceC595830NIk interfaceC595830NIk = C595820NIj.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("dealing with ");
        sb.append(obj);
        sb.append('[');
        sb.append(obj.getClass());
        sb.append(']');
        C595820NIj.LIZ(LogLevel.D, StringBuilderCache.release(sb), "LynxInitData");
        if (obj instanceof List) {
            linkedHashMap = new ArrayList();
            Iterator it = ((Iterable) obj).iterator();
            while (it.hasNext()) {
                linkedHashMap.add(LIZ(it.next()));
            }
        } else if (obj instanceof Map) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : ((Map) obj).entrySet()) {
                if (entry.getKey() instanceof String) {
                    Object key = entry.getKey();
                    if (key != null) {
                        linkedHashMap.put(key, LIZ(entry.getValue()));
                    } else {
                        throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                    }
                } else {
                    InterfaceC595830NIk interfaceC595830NIk2 = C595820NIj.LIZ;
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unsupported value ");
                    sb2.append(entry);
                    C595820NIj.LIZ(LogLevel.E, StringBuilderCache.release(sb2), "LynxInitData");
                }
            }
        } else if (obj instanceof Bundle) {
            linkedHashMap = new LinkedHashMap();
            BaseBundle baseBundle = (BaseBundle) obj;
            Set<String> setKeySet = baseBundle.keySet();
            Intrinsics.checkExpressionValueIsNotNull(setKeySet, "value.keySet()");
            for (String it2 : setKeySet) {
                Intrinsics.checkExpressionValueIsNotNull(it2, "it");
                linkedHashMap.put(it2, LIZ(baseBundle.get(it2)));
            }
        } else if (obj instanceof JSONObject) {
            linkedHashMap = new LinkedHashMap();
            JSONObject jSONObject = (JSONObject) obj;
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkExpressionValueIsNotNull(itKeys, "value.keys()");
            while (itKeys.hasNext()) {
                String it3 = itKeys.next();
                Intrinsics.checkExpressionValueIsNotNull(it3, "it");
                linkedHashMap.put(it3, LIZ(jSONObject.get(it3)));
            }
        } else {
            if (obj instanceof JSONArray) {
                ArrayList arrayList = new ArrayList();
                JSONArray jSONArray = (JSONArray) obj;
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    if (jSONArray.isNull(i)) {
                        obj2 = null;
                    } else {
                        obj2 = jSONArray.get(i);
                    }
                    arrayList.add(LIZ(obj2));
                }
                return arrayList;
            }
            return obj;
        }
        return linkedHashMap;
    }
}
