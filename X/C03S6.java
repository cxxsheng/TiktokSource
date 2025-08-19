package X;

import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.feed.plato.business.experience.v2sequence.core.net.ParamsInside;
import java.net.URLEncoder;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03S6, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03S6 {
    public static final Map<String, String> LIZIZ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            linkedHashMap.put(URLEncoder.encode(entry.getKey(), "UTF-8"), URLEncoder.encode(entry.getValue().toString(), "UTF-8"));
        }
        return linkedHashMap;
    }

    public static final Map<String, Object> LIZJ(Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : map.entrySet()) {
            linkedHashMap.put(entry.getKey(), entry.getValue().toString());
        }
        return linkedHashMap;
    }

    public static final void LIZ(JSONObject jsonObject, List<ParamsInside> list, Map.Entry<String, ? extends Object> entry) {
        JSONObject jSONObject;
        Pair pair;
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        Intrinsics.checkNotNullParameter(entry, "entry");
        LinkedList linkedList = new LinkedList();
        if (list != null) {
            jSONObject = jsonObject;
            for (ParamsInside paramsInside : list) {
                String key = paramsInside.getKey();
                if (key == null) {
                    return;
                }
                Object objOpt = jSONObject.opt(key);
                if (objOpt instanceof String) {
                    jSONObject = new JSONObject((String) objOpt);
                } else if (objOpt instanceof JSONObject) {
                    jSONObject = (JSONObject) objOpt;
                } else if (objOpt == null) {
                    jSONObject = new JSONObject();
                } else {
                    return;
                }
                linkedList.addLast(new Pair(jSONObject, paramsInside));
            }
        } else {
            jSONObject = jsonObject;
        }
        jSONObject.put(entry.getKey(), entry.getValue());
        while ((!linkedList.isEmpty()) && (pair = (Pair) linkedList.pollLast()) != null) {
            JSONObject jSONObject2 = (JSONObject) pair.getFirst();
            String key2 = ((ParamsInside) pair.getSecond()).getKey();
            if (key2 != null) {
                Object obj = jSONObject2;
                if (Intrinsics.areEqual(((ParamsInside) pair.getSecond()).getChangeType(), "String")) {
                    String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
                    Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                    obj = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                }
                Pair pair2 = (Pair) linkedList.peekLast();
                if (pair2 == null) {
                    jsonObject.put(key2, obj);
                } else {
                    ((JSONObject) pair2.getFirst()).put(key2, obj);
                }
            } else {
                return;
            }
        }
    }
}
