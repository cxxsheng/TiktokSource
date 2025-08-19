package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.store.StrategyStore;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TypeCastException;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iXu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1250830iXu {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZJ(String str) {
        HashMap map = new HashMap();
        try {
            Set<Map.Entry<String, JsonElement>> setEntrySet = ((JsonObject) StrategyStore.LJI.fromJson(str, JsonObject.class)).entrySet();
            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "paramsData.entrySet()");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement != null) {
                    Object objLIZIZ = LIZIZ((JsonObject) jsonElement);
                    if (objLIZIZ != null) {
                        Object key = entry.getKey();
                        Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                        map.put(key, objLIZIZ);
                    }
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return map;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.rul3.str.ut.ParamsUtil", "pap", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return map;
        }
    }

    public static JsonObject LIZLLL(Object obj) {
        JsonObject jsonObject = new JsonObject();
        if (obj == null) {
            jsonObject.add("TYPE", new JsonPrimitive("Null"));
            jsonObject.add("VALUE", null);
            return jsonObject;
        }
        if (obj instanceof String) {
            jsonObject.add("TYPE", new JsonPrimitive("String"));
            jsonObject.add("VALUE", new JsonPrimitive((String) obj));
            return jsonObject;
        }
        if (obj instanceof Long) {
            jsonObject.add("TYPE", new JsonPrimitive("Long"));
            jsonObject.add("VALUE", new JsonPrimitive((Number) obj));
            return jsonObject;
        }
        if (obj instanceof Integer) {
            jsonObject.add("TYPE", new JsonPrimitive("Int"));
            jsonObject.add("VALUE", new JsonPrimitive((Number) obj));
            return jsonObject;
        }
        if (obj instanceof Float) {
            jsonObject.add("TYPE", new JsonPrimitive("Float"));
            jsonObject.add("VALUE", new JsonPrimitive((Number) obj));
            return jsonObject;
        }
        if (obj instanceof Double) {
            jsonObject.add("TYPE", new JsonPrimitive("Double"));
            jsonObject.add("VALUE", new JsonPrimitive((Number) obj));
            return jsonObject;
        }
        if (obj instanceof Byte) {
            jsonObject.add("TYPE", new JsonPrimitive("Byte"));
            jsonObject.add("VALUE", new JsonPrimitive((Number) obj));
            return jsonObject;
        }
        if (obj instanceof Character) {
            jsonObject.add("TYPE", new JsonPrimitive("Char"));
            jsonObject.add("VALUE", new JsonPrimitive((Character) obj));
            return jsonObject;
        }
        if (obj instanceof Short) {
            jsonObject.add("TYPE", new JsonPrimitive("Short"));
            jsonObject.add("VALUE", new JsonPrimitive((Number) obj));
            return jsonObject;
        }
        return null;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static Object LIZIZ(JsonObject jsonObject) {
        String asString;
        JsonElement jsonElement;
        JsonElement jsonElement2;
        JsonObject asJsonObject;
        JsonElement jsonElement3;
        JsonElement jsonElement4;
        JsonElement jsonElement5;
        JsonArray asJsonArray;
        JsonElement jsonElement6;
        JsonElement jsonElement7;
        JsonElement jsonElement8;
        JsonElement jsonElement9 = jsonObject.get("TYPE");
        HashMap map = null;
        arrayList = null;
        ArrayList arrayList = null;
        map = null;
        if (jsonElement9 != null && (asString = jsonElement9.getAsString()) != null) {
            switch (asString.hashCode()) {
                case -1808118735:
                    if (asString.equals("String") && (jsonElement = jsonObject.get("VALUE")) != null) {
                        return jsonElement.getAsString();
                    }
                    break;
                case 73679:
                    if (!asString.equals("Int") || (jsonElement2 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Integer.valueOf(jsonElement2.getAsInt());
                case 77116:
                    if (asString.equals("Map")) {
                        JsonElement jsonElement10 = jsonObject.get("VALUE");
                        if (jsonElement10 != null && (asJsonObject = jsonElement10.getAsJsonObject()) != null) {
                            map = new HashMap();
                            Set<Map.Entry<String, JsonElement>> setEntrySet = asJsonObject.entrySet();
                            Intrinsics.checkExpressionValueIsNotNull(setEntrySet, "jsonObject.entrySet()");
                            Iterator<T> it = setEntrySet.iterator();
                            while (it.hasNext()) {
                                Map.Entry entry = (Map.Entry) it.next();
                                Object value = entry.getValue();
                                if (value != null) {
                                    Object objLIZIZ = LIZIZ((JsonObject) value);
                                    if (objLIZIZ != null) {
                                        Object key = entry.getKey();
                                        Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                                        map.put(key, objLIZIZ);
                                    }
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                                }
                            }
                        }
                        return map;
                    }
                    break;
                case 2086184:
                    if (!asString.equals("Byte") || (jsonElement3 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Byte.valueOf(jsonElement3.getAsByte());
                case 2099062:
                    if (!asString.equals("Char") || (jsonElement4 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Character.valueOf(jsonElement4.getAsCharacter());
                case 2374300:
                    if (!asString.equals("Long") || (jsonElement5 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Long.valueOf(jsonElement5.getAsLong());
                case 63537721:
                    if (asString.equals("Array")) {
                        JsonElement jsonElement11 = jsonObject.get("VALUE");
                        if (jsonElement11 != null && (asJsonArray = jsonElement11.getAsJsonArray()) != null) {
                            arrayList = new ArrayList();
                            Iterator<JsonElement> it2 = asJsonArray.iterator();
                            while (it2.hasNext()) {
                                JsonElement next = it2.next();
                                if (next != null) {
                                    arrayList.add(LIZIZ((JsonObject) next));
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type com.google.gson.JsonObject");
                                }
                            }
                        }
                        return arrayList;
                    }
                    break;
                case 67973692:
                    if (!asString.equals("Float") || (jsonElement6 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Float.valueOf(jsonElement6.getAsFloat());
                case 79860828:
                    if (!asString.equals("Short") || (jsonElement7 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Short.valueOf(jsonElement7.getAsShort());
                case 2052876273:
                    if (!asString.equals("Double") || (jsonElement8 = jsonObject.get("VALUE")) == null) {
                        return null;
                    }
                    return Double.valueOf(jsonElement8.getAsDouble());
            }
        }
        return null;
    }

    public static String LIZ(List list, Map map) {
        JsonObject jsonObjectLIZLLL;
        JsonObject jsonObject = new JsonObject();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                Object obj = map.get(str);
                JsonObject jsonObjectLIZLLL2 = LIZLLL(obj);
                if (jsonObjectLIZLLL2 == null) {
                    if (obj instanceof Collection) {
                        JsonArray jsonArray = new JsonArray();
                        Iterator it2 = ((Collection) obj).iterator();
                        while (it2.hasNext()) {
                            JsonObject jsonObjectLIZLLL3 = LIZLLL(it2.next());
                            if (jsonObjectLIZLLL3 != null) {
                                jsonArray.add(jsonObjectLIZLLL3);
                            } else {
                                return "";
                            }
                        }
                        jsonObjectLIZLLL2 = new JsonObject();
                        jsonObjectLIZLLL2.add("TYPE", new JsonPrimitive("Array"));
                        jsonObjectLIZLLL2.add("VALUE", jsonArray);
                    } else if (obj instanceof Map) {
                        JsonObject jsonObject2 = new JsonObject();
                        for (Map.Entry entry : ((Map) obj).entrySet()) {
                            if ((entry.getKey() instanceof String) && (jsonObjectLIZLLL = LIZLLL(entry.getValue())) != null) {
                                Object key = entry.getKey();
                                if (key != null) {
                                    jsonObject2.add((String) key, jsonObjectLIZLLL);
                                } else {
                                    throw new TypeCastException("null cannot be cast to non-null type kotlin.String");
                                }
                            } else {
                                return "";
                            }
                        }
                        jsonObjectLIZLLL2 = new JsonObject();
                        jsonObjectLIZLLL2.add("TYPE", new JsonPrimitive("Map"));
                        jsonObjectLIZLLL2.add("VALUE", jsonObject2);
                    } else {
                        return "";
                    }
                }
                jsonObject.add(str, jsonObjectLIZLLL2);
            }
            String string = jsonObject.toString();
            Intrinsics.checkExpressionValueIsNotNull(string, "keyMap.toString()");
            return string;
        }
        return map.toString();
    }
}
