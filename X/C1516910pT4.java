package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray;
import com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap;
import com.bytedance.vmsdk.jsbridge.utils.ReadableMapKeySetIterator;
import com.bytedance.vmsdk.jsbridge.utils.ReadableType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516910pT4 {
    public static List LIZ(JavaOnlyArray javaOnlyArray) {
        int i;
        ArrayList arrayList = new ArrayList();
        int size = javaOnlyArray.size();
        for (int i2 = 0; i2 < size; i2++) {
            Object value = javaOnlyArray.get(i2);
            try {
                ReadableType type = javaOnlyArray.getType(i2);
                if (type != null) {
                    i = C1517050pTI.LIZ[type.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            Intrinsics.checkNotNullExpressionValue(value, "value");
                            arrayList.add(value);
                        } else {
                            Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.Number");
                            arrayList.add(LJI((Number) value));
                        }
                    } else {
                        Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray");
                        arrayList.add(LIZ((JavaOnlyArray) value));
                    }
                } else {
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap");
                    arrayList.add(LIZIZ((JavaOnlyMap) value));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "con1jaonlartli", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return arrayList;
    }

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
            CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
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
            CatcherTrace.reportThrowable(th2, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "gnum", "java/lang/Throwable", ProfileManager.VERSION);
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

    public static Map LIZIZ(JavaOnlyMap map) {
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
                    i = C1517050pTI.LIZ[type.ordinal()];
                } else {
                    i = -1;
                }
                if (i != 1) {
                    if (i != 2) {
                        if (i != 3) {
                            Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                            linkedHashMap.put(nextKey, obj);
                        } else {
                            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Number");
                            Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                            linkedHashMap.put(nextKey, LJI((Number) obj));
                        }
                    } else {
                        Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyArray");
                        linkedHashMap.put(nextKey, LIZ((JavaOnlyArray) obj));
                    }
                } else {
                    Intrinsics.checkNotNullExpressionValue(nextKey, "nextKey");
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.vmsdk.jsbridge.utils.JavaOnlyMap");
                    linkedHashMap.put(nextKey, LIZIZ((JavaOnlyMap) obj));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "con1jaonlmatma", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return linkedHashMap;
    }

    public static JavaOnlyArray LIZJ(JSONArray jsonArray) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonArray, "jsonArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int length = jsonArray.length();
        for (int i = 0; i < length; i++) {
            Object obj = jsonArray.get(i);
            if (obj instanceof JSONObject) {
                javaOnlyArray.pushMap(LIZLLL((JSONObject) obj));
            } else if (obj instanceof JSONArray) {
                javaOnlyArray.pushArray(LIZJ((JSONArray) obj));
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

    public static JavaOnlyMap LIZLLL(JSONObject jsonObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        Iterator<String> itKeys = jsonObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Intrinsics.checkNotNullExpressionValue(next, "iterator.next()");
            String str = next;
            Object obj = jsonObject.get(str);
            if (obj instanceof JSONObject) {
                javaOnlyMap.putMap(str, LIZLLL((JSONObject) obj));
            } else if (Intrinsics.areEqual(obj, JSONObject.NULL)) {
                javaOnlyMap.putMap(str, null);
            } else if (obj instanceof JSONArray) {
                javaOnlyMap.putArray(str, LIZJ((JSONArray) obj));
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

    public static JavaOnlyArray LJ(List sourceArray) {
        Intrinsics.checkNotNullParameter(sourceArray, "sourceArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = sourceArray.size();
        for (int i = 0; i < size; i++) {
            Object obj = sourceArray.get(i);
            if (obj instanceof Map) {
                try {
                    javaOnlyArray.pushMap(LJFF((Map) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "convertListToJavaOnlyArray", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    javaOnlyArray.pushArray(LJ((List) obj));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "convertListToJavaOnlyArray", "java/lang/Exception", ProfileManager.VERSION);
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
                javaOnlyArray.pushString(String.valueOf(obj));
            }
        }
        return javaOnlyArray;
    }

    public static JavaOnlyMap LJFF(Map source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        for (Map.Entry entry : source.entrySet()) {
            String strValueOf = String.valueOf(entry.getKey());
            Object value = entry.getValue();
            if (value instanceof Map) {
                try {
                    C1516920pT5.LIZ.getClass();
                    javaOnlyMap.putMap(strValueOf, LJFF((Map) value));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "con1matjaonlma", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    C1516920pT5.LIZ.getClass();
                    javaOnlyMap.putArray(strValueOf, LJ((List) value));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.lo.tempo2.vmruntime.im.ut.DataTransUtils$Companion", "con1matjaonlma", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof Boolean) {
                javaOnlyMap.putBoolean(strValueOf, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                javaOnlyMap.putInt(strValueOf, ((Number) value).intValue());
            } else if (value instanceof Long) {
                javaOnlyMap.putDouble(strValueOf, ((Number) value).longValue());
            } else if (value instanceof Float) {
                javaOnlyMap.putDouble(strValueOf, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                javaOnlyMap.putDouble(strValueOf, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                javaOnlyMap.putString(strValueOf, (String) value);
            } else if (value instanceof JSONObject) {
                C1516920pT5.LIZ.getClass();
                javaOnlyMap.putMap(strValueOf, LIZLLL((JSONObject) value));
            } else if (value instanceof JSONArray) {
                C1516920pT5.LIZ.getClass();
                javaOnlyMap.putArray(strValueOf, LIZJ((JSONArray) value));
            } else if (value != null && !Intrinsics.areEqual(value, JSONObject.NULL)) {
                javaOnlyMap.putString(strValueOf, value.toString());
            } else {
                javaOnlyMap.putNull(strValueOf);
            }
        }
        return javaOnlyMap;
    }
}
