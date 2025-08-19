package X;

import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0pTQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1517130pTQ {
    public final Map<String, Object> LIZ;

    public C1517130pTQ(Map<String, ? extends Object> map) {
        this.LIZ = map;
    }

    public final String LIZLLL(String str) {
        Map<String, Object> map = this.LIZ;
        if (map != null) {
            Object obj = map.get(str);
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str2 = (String) obj;
            if (str2 != null) {
                return str2;
            }
            return "";
        }
        return "";
    }

    public static JSONArray LIZ(List list) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj instanceof Boolean) {
                jSONArray.put(((Boolean) obj).booleanValue());
            } else if (obj instanceof Integer) {
                jSONArray.put(((Number) obj).intValue());
            } else if (obj instanceof Long) {
                jSONArray.put(((Number) obj).longValue());
            } else if (obj instanceof Float) {
                jSONArray.put(obj);
            } else if (obj instanceof Double) {
                jSONArray.put(((Number) obj).doubleValue());
            } else if (obj instanceof String) {
                jSONArray.put(obj);
            } else if (obj instanceof JSONObject) {
                jSONArray.put(obj);
            } else if (obj instanceof JSONArray) {
                jSONArray.put(obj);
            } else if (obj instanceof Map) {
                jSONArray.put(LIZIZ((Map) obj));
            } else if (obj instanceof List) {
                jSONArray.put(LIZ((List) obj));
            }
        }
        return jSONArray;
    }

    public static JSONObject LIZIZ(Map map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object key = entry.getKey();
            if (!(key instanceof String)) {
                key = null;
            }
            String str = (String) key;
            if (str != null) {
                Object value = entry.getValue();
                if (value instanceof Boolean) {
                    jSONObject.put(str, ((Boolean) value).booleanValue());
                } else if (value instanceof Integer) {
                    jSONObject.put(str, ((Number) value).intValue());
                } else if (value instanceof Long) {
                    jSONObject.put(str, ((Number) value).longValue());
                } else if (value instanceof Float) {
                    jSONObject.put(str, value);
                } else if (value instanceof Double) {
                    jSONObject.put(str, ((Number) value).doubleValue());
                } else if (value instanceof String) {
                    jSONObject.put(str, value);
                } else if (value instanceof JSONObject) {
                    jSONObject.put(str, value);
                } else if (value instanceof JSONArray) {
                    jSONObject.put(str, value);
                } else if (value instanceof Map) {
                    jSONObject.put(str, LIZIZ((Map) value));
                } else if (value instanceof List) {
                    jSONObject.put(str, LIZ((List) value));
                }
            }
        }
        return jSONObject;
    }

    public final boolean LIZJ(String str, boolean z) {
        Map<String, Object> map = this.LIZ;
        if (map != null) {
            Object obj = map.get(str);
            if (!(obj instanceof Boolean)) {
                obj = null;
            }
            Boolean bool = (Boolean) obj;
            if (bool != null) {
                return bool.booleanValue();
            }
            return z;
        }
        return z;
    }

    public final String LJ(String str, String str2) {
        Map<String, Object> map = this.LIZ;
        if (map != null) {
            Object obj = map.get(str);
            if (!(obj instanceof String)) {
                obj = null;
            }
            String str3 = (String) obj;
            if (str3 != null) {
                return str3;
            }
        }
        return str2;
    }
}
