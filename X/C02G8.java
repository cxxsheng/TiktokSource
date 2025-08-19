package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02G8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02G8 {
    public static JSONObject LIZ(Bundle bundle, Bundle compareTarget) throws JSONException {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        Intrinsics.checkNotNullParameter(compareTarget, "compareTarget");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        Set<String> setKeySet = compareTarget.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        Iterator<T> it = setKeySet.iterator();
        while (it.hasNext()) {
            linkedHashMap5.put(it.next(), Boolean.FALSE);
        }
        for (String str : bundle.keySet()) {
            if (compareTarget.keySet().contains(str)) {
                linkedHashMap5.put(str, Boolean.TRUE);
                if ((bundle.get(str) instanceof Bundle) && (compareTarget.get(str) instanceof Bundle)) {
                    Object obj = bundle.get(str);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type android.os.Bundle");
                    Object obj2 = compareTarget.get(str);
                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type android.os.Bundle");
                    linkedHashMap4.put(str, LIZ((Bundle) obj, (Bundle) obj2));
                } else if (!Intrinsics.areEqual(bundle.get(str), compareTarget.get(str))) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(compareTarget.get(str));
                    sb.append(" -> ");
                    sb.append(bundle.get(str));
                    linkedHashMap.put(str, StringBuilderCache.release(sb));
                }
            } else {
                linkedHashMap2.put(str, String.valueOf(bundle.get(str)));
            }
        }
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (Map.Entry entry : linkedHashMap5.entrySet()) {
            if (!((Boolean) entry.getValue()).booleanValue()) {
                linkedHashMap6.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap6.entrySet()) {
            linkedHashMap3.put(entry2.getKey(), String.valueOf(compareTarget.get((String) entry2.getKey())));
        }
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((String) entry3.getKey());
            sb2.append(" (change)");
            jSONObject.put(StringBuilderCache.release(sb2), entry3.getValue());
        }
        for (Map.Entry entry4 : linkedHashMap2.entrySet()) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append((String) entry4.getKey());
            sb3.append(" (new)");
            jSONObject.put(StringBuilderCache.release(sb3), entry4.getValue());
        }
        for (Map.Entry entry5 : linkedHashMap3.entrySet()) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append((String) entry5.getKey());
            sb4.append(" (delete)");
            jSONObject.put(StringBuilderCache.release(sb4), entry5.getValue());
        }
        for (Map.Entry entry6 : linkedHashMap4.entrySet()) {
            jSONObject.put((String) entry6.getKey(), entry6.getValue());
        }
        return jSONObject;
    }
}
