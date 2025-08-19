package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.JavaOnlyArray;
import com.lynx.react.bridge.JavaOnlyMap;
import com.lynx.react.bridge.ReadableArray;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableMapKeySetIterator;
import com.lynx.react.bridge.ReadableType;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0pS4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1516290pS4 {
    public static final /* synthetic */ int LIZ = 0;

    public static Object LIZJ(Dynamic dynamic) {
        Intrinsics.checkNotNullParameter(dynamic, "<this>");
        ReadableType type = dynamic.getType();
        if (type != null) {
            int i = C1516150pRq.LIZ[type.ordinal()];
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
                double dAsDouble = dynamic.asDouble();
                int iAsInt = dynamic.asInt();
                if (iAsInt == dAsDouble) {
                    return Integer.valueOf(iAsInt);
                }
                return Double.valueOf(dAsDouble);
            }
            return dynamic.asString();
        }
        return null;
    }

    public static Object LIZLLL(Object obj) {
        if (obj instanceof ReadableArray) {
            ReadableArray readableArray = (ReadableArray) obj;
            int size = readableArray.size();
            ArrayList arrayList = new ArrayList();
            for (int i = 0; i < size; i++) {
                Dynamic dynamic = readableArray.getDynamic(i);
                Intrinsics.checkNotNullExpressionValue(dynamic, "value.getDynamic(i)");
                arrayList.add(LIZLLL(LIZJ(dynamic)));
            }
            return arrayList;
        }
        if (obj instanceof ReadableMap) {
            ReadableMap readableMap = (ReadableMap) obj;
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
            HashMap map = new HashMap();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String key = readableMapKeySetIteratorKeySetIterator.nextKey();
                Intrinsics.checkNotNullExpressionValue(key, "key");
                Dynamic dynamic2 = readableMap.getDynamic(key);
                Intrinsics.checkNotNullExpressionValue(dynamic2, "value.getDynamic(key)");
                map.put(key, LIZLLL(LIZJ(dynamic2)));
            }
            return map;
        }
        if (obj instanceof Number) {
            Number number = (Number) obj;
            double dDoubleValue = number.doubleValue();
            int iIntValue = number.intValue();
            if (dDoubleValue == iIntValue) {
                return Integer.valueOf(iIntValue);
            }
            return Double.valueOf(dDoubleValue);
        }
        return obj;
    }

    @JvmStatic
    public static final JavaOnlyArray LIZ(List sourceArray) {
        Intrinsics.checkNotNullParameter(sourceArray, "sourceArray");
        JavaOnlyArray javaOnlyArray = new JavaOnlyArray();
        int size = sourceArray.size();
        for (int i = 0; i < size; i++) {
            Object obj = sourceArray.get(i);
            if (obj instanceof Map) {
                try {
                    javaOnlyArray.pushMap(LIZIZ((Map) obj));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xb.pla.ly.inn1.LynxMap", "convertArrayToWritableArray", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (obj instanceof List) {
                try {
                    javaOnlyArray.pushArray(LIZ((List) obj));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.xb.pla.ly.inn1.LynxMap", "convertArrayToWritableArray", "java/lang/Exception", ProfileManager.VERSION);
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
    public static final JavaOnlyMap LIZIZ(Map source) {
        Intrinsics.checkNotNullParameter(source, "source");
        JavaOnlyMap javaOnlyMap = new JavaOnlyMap();
        for (Map.Entry entry : source.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof Map) {
                try {
                    javaOnlyMap.putMap(str, LIZIZ((Map) value));
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.ie.xb.pla.ly.inn1.LynxMap", "convertMapToReadableMap", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof List) {
                try {
                    javaOnlyMap.putArray(str, LIZ((List) value));
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.ie.xb.pla.ly.inn1.LynxMap", "convertMapToReadableMap", "java/lang/Exception", ProfileManager.VERSION);
                }
            } else if (value instanceof Boolean) {
                javaOnlyMap.putBoolean(str, ((Boolean) value).booleanValue());
            } else if (value instanceof Integer) {
                javaOnlyMap.putInt(str, ((Number) value).intValue());
            } else if (value instanceof Long) {
                javaOnlyMap.putDouble(str, ((Number) value).longValue());
            } else if (value instanceof Float) {
                javaOnlyMap.putDouble(str, ((Number) value).floatValue());
            } else if (value instanceof Double) {
                javaOnlyMap.putDouble(str, ((Number) value).doubleValue());
            } else if (value instanceof String) {
                javaOnlyMap.putString(str, (String) value);
            } else if (value instanceof JSONObject) {
                javaOnlyMap.putMap(str, C1516300pS5.LIZIZ((JSONObject) value));
            } else if (value instanceof JSONArray) {
                javaOnlyMap.putArray(str, C1516300pS5.LIZ((JSONArray) value));
            } else if (value != null && !Intrinsics.areEqual(value, JSONObject.NULL)) {
                javaOnlyMap.putString(str, value.toString());
            } else {
                javaOnlyMap.putNull(str);
            }
        }
        return javaOnlyMap;
    }
}
