package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02Fz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C601202Fz {
    public static final JSONObject LIZJ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        try {
            JSONObject jSONObjectAnyToJSONObject = FastJSONObject.anyToJSONObject(obj);
            Intrinsics.checkNotNull(jSONObjectAnyToJSONObject);
            return jSONObjectAnyToJSONObject;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.app35", "tjsonob", "java/lang/Exception", ProfileManager.VERSION);
            return new JSONObject();
        }
    }

    public static final Map<String, String> LIZIZ(JSONObject jSONObject) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            itKeys.remove();
            linkedHashMap.put(next, strOptString);
        }
        return linkedHashMap;
    }

    public static final <K, V> Map<K, V> LIZLLL(JSONObject jSONObject) {
        Map<K, V> map;
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        try {
            Object objFromJson = new Gson().fromJson(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject), Map.class);
            if (objFromJson instanceof Map) {
                map = (Map) objFromJson;
            } else {
                map = null;
            }
            if (map == null) {
                return MapsKt__MapsKt.emptyMap();
            }
            return map;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.app35", "tma", "java/lang/Exception", ProfileManager.VERSION);
            return MapsKt__MapsKt.emptyMap();
        }
    }

    public static final JSONObject LIZ(Map<Object, ? extends Object> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<Object, ? extends Object> entry : map.entrySet()) {
            String strValueOf = String.valueOf(entry.getKey());
            try {
                Object value = entry.getValue();
                if (value instanceof Long) {
                    jSONObject.put(strValueOf, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    jSONObject.put(strValueOf, ((Number) value).floatValue());
                } else if (value instanceof Integer) {
                    jSONObject.put(strValueOf, ((Number) value).intValue());
                } else if (value instanceof Double) {
                    jSONObject.put(strValueOf, ((Number) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObject.put(strValueOf, value);
                } else if (value instanceof Boolean) {
                    jSONObject.put(strValueOf, ((Boolean) value).booleanValue());
                } else if (value instanceof JSONObject) {
                    jSONObject.put(strValueOf, value);
                } else if (value instanceof JSONArray) {
                    jSONObject.put(strValueOf, value);
                } else if (value instanceof Map) {
                    jSONObject.put(strValueOf, LIZ((Map) value));
                } else if (value instanceof List) {
                    ConvertUtils.INSTANCE.getClass();
                    jSONObject.put(strValueOf, ConvertUtils.LIZIZ(0, (List) value));
                } else if (value == null) {
                    jSONObject.put(strValueOf, JSONObject.NULL);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.tem1.im.app35", "matjson", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.logException(e);
            }
        }
        return jSONObject;
    }
}
