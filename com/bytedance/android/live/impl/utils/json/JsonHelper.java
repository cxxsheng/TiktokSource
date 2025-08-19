package com.bytedance.android.live.impl.utils.json;

import X.C08EE;
import X.C0E5W;
import X.C918460Ztp;
import com.bytedance.android.live.impl.utils.json.JsonItemHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParser;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS320S0000000_22;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes16.dex */
public final class JsonHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static String LJFF(JsonItemHelper.IJsonItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        String json = GsonProtectorUtils.toJson(C0E5W.LIZJ, item);
        json.toString();
        return json;
    }

    public static List LIZ(JSONArray json) {
        Intrinsics.checkNotNullParameter(json, "json");
        ArrayList arrayList = new ArrayList();
        int length = json.length();
        for (int i = 0; i < length; i++) {
            Object objOpt = json.opt(i);
            if (objOpt instanceof Long) {
                arrayList.add(Long.valueOf(json.optLong(i)));
            } else if (objOpt instanceof Double) {
                arrayList.add(Double.valueOf(json.optDouble(i)));
            } else if (objOpt instanceof Integer) {
                arrayList.add(Integer.valueOf(JSONArrayProtectorUtils.getInt(json, i)));
            } else if (objOpt instanceof String) {
                arrayList.add(json.optString(i));
            } else if (objOpt instanceof JSONObject) {
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(i);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "optJSONObject(...)");
                arrayList.add(LIZIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(i);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "optJSONArray(...)");
                arrayList.add(LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                arrayList.add(Boolean.valueOf(json.optBoolean(i)));
            } else {
                arrayList.add(null);
            }
        }
        return arrayList;
    }

    public static Map LIZIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = json.opt(next);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Long.valueOf(json.optLong(next)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Double.valueOf(json.optDouble(next)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, Integer.valueOf(json.optInt(next)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNull(next);
                linkedHashMap.put(next, json.optString(next));
            } else {
                Object objLIZIZ = null;
                if (objOpt instanceof JSONObject) {
                    Intrinsics.checkNotNull(next);
                    JSONObject jSONObjectOptJSONObject = json.optJSONObject(next);
                    if (jSONObjectOptJSONObject != null) {
                        objLIZIZ = LIZIZ(jSONObjectOptJSONObject);
                    }
                    linkedHashMap.put(next, objLIZIZ);
                } else if (objOpt instanceof JSONArray) {
                    Intrinsics.checkNotNull(next);
                    JSONArray jSONArrayOptJSONArray = json.optJSONArray(next);
                    if (jSONArrayOptJSONArray != null) {
                        objLIZIZ = LIZ(jSONArrayOptJSONArray);
                    }
                    linkedHashMap.put(next, objLIZIZ);
                } else if (objOpt instanceof Boolean) {
                    Intrinsics.checkNotNull(next);
                    linkedHashMap.put(next, Boolean.valueOf(json.optBoolean(next)));
                } else {
                    Intrinsics.checkNotNull(next);
                    linkedHashMap.put(next, null);
                }
            }
        }
        return linkedHashMap;
    }

    public static JSONArray LIZJ(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Float) {
                jSONArray.put(((Number) obj).floatValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                jSONArray.put(obj);
            } else if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Map) {
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    jSONArray.put(LIZLLL((Map) obj));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.jso.jso1", "litjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    boolean z = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(374));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.im.ut.jso.jso1", "litjson", "org/json/JSONException", ProfileManager.VERSION);
                    boolean z2 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(373));
                }
            } else if (obj instanceof List) {
                try {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any>");
                    jSONArray.put(LIZJ((List) obj));
                } catch (ClassCastException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.im.ut.jso.jso1", "litjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    boolean z3 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(376));
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.l.im.ut.jso.jso1", "litjson", "org/json/JSONException", ProfileManager.VERSION);
                    boolean z4 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(375));
                }
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZLLL(Map map) throws JSONException {
        Intrinsics.checkNotNullParameter(map, "map");
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Long) {
                jSONObject.put(str, ((Number) value).longValue());
            } else if (value instanceof Float) {
                jSONObject.put(str, ((Number) value).floatValue());
            } else if (value instanceof Integer) {
                jSONObject.put(str, ((Number) value).intValue());
            } else if (value instanceof Double) {
                jSONObject.put(str, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                jSONObject.put(str, value);
            } else if (value instanceof Boolean) {
                jSONObject.put(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Map) {
                try {
                    jSONObject.put(str, LIZLLL((Map) value));
                } catch (ClassCastException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.jso.jso1", "matjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    boolean z = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(378));
                } catch (JSONException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.l.im.ut.jso.jso1", "matjson", "org/json/JSONException", ProfileManager.VERSION);
                    boolean z2 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(377));
                }
            } else if (value instanceof List) {
                try {
                    jSONObject.put(str, LIZJ((List) value));
                } catch (ClassCastException e3) {
                    CatcherTrace.reportThrowable(e3, "c.b.a.l.im.ut.jso.jso1", "matjson", "java/lang/ClassCastException", ProfileManager.VERSION);
                    boolean z3 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(380));
                } catch (JSONException e4) {
                    CatcherTrace.reportThrowable(e4, "c.b.a.l.im.ut.jso.jso1", "matjson", "org/json/JSONException", ProfileManager.VERSION);
                    boolean z4 = C08EE.LIZ;
                    C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(379));
                }
            }
        }
        return jSONObject;
    }

    public static List LJ(String it, JsonItemType jsonItemType) {
        Intrinsics.checkNotNullParameter(it, "it");
        Intrinsics.checkNotNullParameter(jsonItemType, "jsonItemType");
        try {
            JsonArray asJsonArray = new JsonParser().parse(it).getAsJsonArray();
            ArrayList arrayList = new ArrayList();
            if (asJsonArray != null) {
                Iterator<JsonElement> it2 = asJsonArray.iterator();
                Intrinsics.checkNotNullExpressionValue(it2, "iterator(...)");
                while (it2.hasNext()) {
                    arrayList.add(C0E5W.LIZJ.fromJson(it2.next(), (Class) C918460Ztp.LIZ.get(jsonItemType)));
                }
            }
            return arrayList;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.im.ut.jso.jso1", "pad", "java/lang/Exception", ProfileManager.VERSION);
            boolean z = C08EE.LIZ;
            C08EE.LIZIZ("LFM-FeatureManager", AFLambdaS320S0000000_22.get$arr$(381));
            return null;
        }
    }
}
