package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.XBridge;
import com.bytedance.sdk.xbridge.cn.utils.ConvertUtils;
import com.bytedance.vmsdk.jsbridge.utils.Dynamic;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableArray;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516900pT3 {
    public static final C1516900pT3 LIZ = new C1516900pT3();

    public static Number LJI(Number rawNumber) {
        Object objCreateFailure;
        int iIntValue;
        Object objCreateFailure2;
        double dDoubleValue;
        Intrinsics.checkNotNullParameter(rawNumber, "rawNumber");
        try {
            objCreateFailure = Integer.valueOf(rawNumber.intValue());
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann1.wo.wor", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Object obj = null;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Integer num = (Integer) objCreateFailure;
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        try {
            objCreateFailure2 = Double.valueOf(rawNumber.doubleValue());
            Result.m1866constructorimpl(objCreateFailure2);
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.ann1.wo.wor", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure2 = ResultKt.createFailure(th2);
            Result.m1866constructorimpl(objCreateFailure2);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure2)) {
            obj = objCreateFailure2;
        }
        Double d = (Double) obj;
        if (d != null) {
            dDoubleValue = d.doubleValue();
        } else {
            dDoubleValue = 0.0d;
        }
        if (Double.compare(iIntValue, dDoubleValue) == 0) {
            return Integer.valueOf(iIntValue);
        }
        long j = (long) dDoubleValue;
        if (Double.compare(dDoubleValue, j) == 0) {
            return Long.valueOf(j);
        }
        return Double.valueOf(dDoubleValue);
    }

    public static Object LJII(Dynamic dynamic) {
        Intrinsics.checkNotNullParameter(dynamic, "<this>");
        ReadableType type = dynamic.getType();
        if (type != null) {
            int i = C1517000pTD.LIZ[type.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                return dynamic.asArray();
                            }
                            return null;
                        }
                        return dynamic.asMap();
                    }
                    return Boolean.valueOf(dynamic.asBoolean());
                }
                return LJI(Double.valueOf(dynamic.asDouble()));
            }
            return dynamic.asString();
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [java.util.HashMap] */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.util.ArrayList] */
    public static Object LJIIIIZZ(Object obj) {
        Object map;
        if (obj instanceof ReadableArray) {
            ReadableArray readableArray = (ReadableArray) obj;
            int size = readableArray.size();
            map = new ArrayList();
            for (int i = 0; i < size; i++) {
                Dynamic dynamic = readableArray.getDynamic(i);
                Intrinsics.checkNotNullExpressionValue(dynamic, "value.getDynamic(i)");
                map.add(LJIIIIZZ(LJII(dynamic)));
            }
        } else if (obj instanceof ReadableMap) {
            ReadableMap value = (ReadableMap) obj;
            Intrinsics.checkNotNullParameter(value, "value");
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = value.keySetIterator();
            map = new HashMap();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String key = readableMapKeySetIteratorKeySetIterator.nextKey();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Dynamic dynamic2 = value.getDynamic(key);
                Intrinsics.checkNotNullExpressionValue(dynamic2, "value.getDynamic(key)");
                map.put(key, LJIIIIZZ(LJII(dynamic2)));
            }
        } else {
            if (obj instanceof Number) {
                return LJI((Number) obj);
            }
            return obj;
        }
        return map;
    }

    @JvmStatic
    public static final JavaOnlyArray LIZ(List<? extends Object> sourceArray) {
        Intrinsics.checkNotNullParameter(sourceArray, "sourceArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = sourceArray.size();
        for (int i = 0; i < size; i++) {
            Object obj = sourceArray.get(i);
            if (obj instanceof Map) {
                try {
                    javaOnlyArray.pushMap(LJFF((Map) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.wo.wor", "con1artjaonlar", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    javaOnlyArray.pushArray(LIZ((List) obj));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ann1.wo.wor", "con1artjaonlar", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                javaOnlyArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                javaOnlyArray.pushDouble(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                javaOnlyArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyArray.pushString((String) obj);
            } else {
                javaOnlyArray.pushString(obj.toString());
            }
        }
        return javaOnlyArray;
    }

    @JvmStatic
    public static final List<Object> LIZIZ(JavaOnlyArray javaOnlyArray) {
        int i;
        ArrayList arrayList = new ArrayList();
        int size = javaOnlyArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object value = javaOnlyArray.get(i2);
            try {
                ReadableType type = javaOnlyArray.getType(i2);
                if (type != null) {
                    i = C1517000pTD.LIZ[type.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            Intrinsics.checkNotNullExpressionValue(value, "value");
                            arrayList.add(value);
                        } else {
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray");
                            arrayList.add(LIZIZ((JavaOnlyArray) value));
                        }
                    } else {
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap");
                        arrayList.add(LIZJ((JavaOnlyMap) value));
                    }
                } else {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Number");
                    LIZ.getClass();
                    arrayList.add(LJI((Number) value));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.wo.wor", "con1jaonlartli", "java/lang/Throwable", ProfileManager.VERSION);
                XBridge.LIZ("convertJavaOnlyArrayToList " + th);
            }
        }
        return arrayList;
    }

    @JvmStatic
    public static final Map<String, Object> LIZJ(JavaOnlyMap map) {
        int i;
        Intrinsics.checkNotNullParameter(map, "map");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (map.isEmpty()) {
            return linkedHashMap;
        }
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String nextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            Object obj = map.get(nextKey);
            try {
                ReadableType type = map.getType(nextKey);
                if (type != null) {
                    i = C1517000pTD.LIZ[type.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 2) {
                    if (i != 4) {
                        if (i != 5) {
                            Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                            linkedHashMap.put(nextKey, obj);
                        } else {
                            Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray");
                            linkedHashMap.put(nextKey, LIZIZ((JavaOnlyArray) obj));
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap");
                        linkedHashMap.put(nextKey, LIZJ((JavaOnlyMap) obj));
                    }
                } else {
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                    Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                    LIZ.getClass();
                    linkedHashMap.put(nextKey, LJI((Number) obj));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.wo.wor", "con1jaonlmatma", "java/lang/Throwable", ProfileManager.VERSION);
                XBridge.LIZ("convertJavaOnlyMapToMap " + th);
            }
        }
        return linkedHashMap;
    }

    @JvmStatic
    public static final JavaOnlyArray LIZLLL(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            if (obj instanceof JSONObject) {
                javaOnlyArray.pushMap(LJ((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyArray.pushArray(LIZLLL((JSONArray) obj));
            } else if (obj instanceof Boolean) {
                javaOnlyArray.pushBoolean(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                javaOnlyArray.pushInt(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                javaOnlyArray.pushDouble(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                javaOnlyArray.pushDouble(((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                javaOnlyArray.pushDouble(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyArray.pushString((String) obj);
            } else {
                javaOnlyArray.pushString(obj.toString());
            }
        }
        return javaOnlyArray;
    }

    @JvmStatic
    public static final JavaOnlyMap LJ(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            String str = next;
            Object obj = jsonObject.get(str);
            if (obj instanceof JSONObject) {
                javaOnlyMap.putMap(str, LJ((JSONObject) obj));
            } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                javaOnlyMap.putMap(str, null);
            } else if (obj instanceof JSONArray) {
                javaOnlyMap.putArray(str, LIZLLL((JSONArray) obj));
            } else if (obj instanceof Boolean) {
                javaOnlyMap.putBoolean(str, ((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                javaOnlyMap.putInt(str, ((Number) obj).intValue());
            } else if (obj instanceof Long) {
                javaOnlyMap.putDouble(str, ((Number) obj).longValue());
            } else if (obj instanceof Float) {
                javaOnlyMap.putDouble(str, ((Number) obj).floatValue());
            } else if (obj instanceof Double) {
                javaOnlyMap.putDouble(str, ((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                javaOnlyMap.putString(str, (String) obj);
            } else {
                javaOnlyMap.putString(str, obj.toString());
            }
        }
        return javaOnlyMap;
    }

    @JvmStatic
    public static final JavaOnlyMap LJFF(Map<String, ? extends Object> source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        for (Map.Entry<String, ? extends Object> entry : source.entrySet()) {
            String key = entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                try {
                    javaOnlyMap.putMap(key, LJFF((Map) value));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.ann1.wo.wor", "con1matjaonlma", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    javaOnlyMap.putArray(key, LIZ((List) value));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.ann1.wo.wor", "con1matjaonlma", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof Boolean) {
                javaOnlyMap.putBoolean(key, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                javaOnlyMap.putInt(key, ((Number) value).intValue());
            } else if (value instanceof Long) {
                javaOnlyMap.putDouble(key, ((Number) value).longValue());
            } else if (value instanceof Float) {
                javaOnlyMap.putDouble(key, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                javaOnlyMap.putDouble(key, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                javaOnlyMap.putString(key, (String) value);
            } else if (value instanceof JSONObject) {
                javaOnlyMap.putMap(key, LJ((JSONObject) value));
            } else if (value instanceof JSONArray) {
                javaOnlyMap.putArray(key, LIZLLL((JSONArray) value));
            } else if (value != null && !Intrinsics.areEqual(value, JSONObject.NULL)) {
                javaOnlyMap.putString(key, value.toString());
            } else {
                javaOnlyMap.putNull(key);
            }
        }
        return javaOnlyMap;
    }

    public static Map LJIIIZ(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator<String> itKeys = json.keys();
        while (itKeys.hasNext()) {
            String key = itKeys.next();
            Object objOpt = json.opt(key);
            if (objOpt instanceof Long) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Long.valueOf(json.optLong(key)));
            } else if (objOpt instanceof Double) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Double.valueOf(json.optDouble(key)));
            } else if (objOpt instanceof Integer) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Integer.valueOf(json.optInt(key)));
            } else if (objOpt instanceof String) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, json.optString(key));
            } else if (objOpt instanceof JSONObject) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                C1516900pT3 c1516900pT3 = LIZ;
                JSONObject jSONObjectOptJSONObject = json.optJSONObject(key);
                Intrinsics.checkNotNullExpressionValue(jSONObjectOptJSONObject, "json.optJSONObject(key)");
                c1516900pT3.getClass();
                linkedHashMap.put(key, LJIIIZ(jSONObjectOptJSONObject));
            } else if (objOpt instanceof JSONArray) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                ConvertUtils convertUtils = ConvertUtils.INSTANCE;
                JSONArray jSONArrayOptJSONArray = json.optJSONArray(key);
                Intrinsics.checkNotNullExpressionValue(jSONArrayOptJSONArray, "json.optJSONArray(key)");
                convertUtils.getClass();
                linkedHashMap.put(key, ConvertUtils.LIZ(jSONArrayOptJSONArray));
            } else if (objOpt instanceof Boolean) {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, Boolean.valueOf(json.optBoolean(key)));
            } else {
                Intrinsics.checkNotNullExpressionValue(key, "key");
                linkedHashMap.put(key, null);
            }
        }
        return linkedHashMap;
    }
}
