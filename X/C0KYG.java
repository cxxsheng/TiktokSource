package X;

import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0KYG, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KYG implements C0KPG {
    public final C0KYI LIZ;
    public final Map<String, Object> LIZIZ;
    public Number LIZJ;
    public Number LIZLLL;
    public Map<String, ? extends Object> LJ;
    public Map<String, ? extends Object> LJFF;
    public String LJI;
    public String LJII;
    public Number LJIIIIZZ;

    @Override // X.C0KPG
    public final Number getClientCode() {
        return this.LIZLLL;
    }

    @Override // X.C0KPG
    public final Map<String, Object> getHeader() {
        return this.LJ;
    }

    @Override // X.C0KPG
    public final Number getHttpCode() {
        return this.LIZJ;
    }

    @Override // X.C0KPG
    public final Number getPrefetchStatus() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0KPG
    public final String getRawResponse() {
        return this.LJII;
    }

    @Override // X.C0KPG
    public final Map<String, Object> getResponse() {
        return this.LJFF;
    }

    @Override // X.C0KPG
    public final String getResponseType() {
        return this.LJI;
    }

    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
    public final JSONObject toJSON() {
        Map<String, Object> mapConvert = convert();
        if (mapConvert == null) {
            return new JSONObject();
        }
        return new JSONObject(mapConvert);
    }

    @Override // com.bytedance.ies.xbridge.model.idl.XBaseModel
    public final Map<String, Object> convert() {
        Map<String, ? extends Object> mapLIZ = this.LIZ.LIZJ;
        if (mapLIZ != null && !mapLIZ.isEmpty()) {
            C0KYI c0kyi = this.LIZ;
            Map<String, Object> map = this.LIZIZ;
            if (map != null) {
                mapLIZ = LIZ(map, mapLIZ);
            }
            c0kyi.LIZJ = mapLIZ;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Integer num = this.LIZ.LIZ;
            Intrinsics.checkNotNull(num);
            linkedHashMap.put("httpCode", num);
            Map<String, ? extends Object> map2 = this.LIZ.LIZJ;
            Intrinsics.checkNotNull(map2);
            linkedHashMap.put("response", map2);
            Number number = this.LJIIIIZZ;
            Intrinsics.checkNotNull(number);
            linkedHashMap.put("prefetchStatus", number);
            Map<String, ? extends Object> map3 = this.LIZ.LIZIZ;
            if (map3 != null) {
                linkedHashMap.put("header", map3);
            }
            return linkedHashMap;
        }
        return null;
    }

    @Override // X.C0KPG
    public final void setClientCode(Number number) {
        this.LIZLLL = number;
    }

    @Override // X.C0KPG
    public final void setHeader(Map<String, ? extends Object> map) {
        this.LJ = map;
    }

    @Override // X.C0KPG
    public final void setHttpCode(Number number) {
        this.LIZJ = number;
    }

    @Override // X.C0KPG
    public final void setPrefetchStatus(Number number) {
        this.LJIIIIZZ = number;
    }

    @Override // X.C0KPG
    public final void setRawResponse(String str) {
        this.LJII = str;
    }

    @Override // X.C0KPG
    public final void setResponse(Map<String, ? extends Object> map) {
        this.LJFF = map;
    }

    @Override // X.C0KPG
    public final void setResponseType(String str) {
        this.LJI = str;
    }

    public static JSONObject LIZIZ(Map map, JSONObject jSONObject) throws JSONException {
        Object objOpt;
        JSONObject jSONObject2 = new JSONObject();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Integer) {
                if (entry.getValue() == 1 && (objOpt = jSONObject.opt((String) entry.getKey())) != null) {
                    jSONObject2.put((String) entry.getKey(), objOpt);
                }
            } else if (value instanceof Map) {
                Object objOpt2 = jSONObject.opt((String) entry.getKey());
                if (objOpt2 instanceof JSONObject) {
                    String str = (String) entry.getKey();
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    jSONObject2.put(str, LIZIZ((Map) value2, (JSONObject) objOpt2));
                } else if (objOpt2 instanceof JSONArray) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = (JSONArray) objOpt2;
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject3 = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject3, "this.getJSONObject(i)");
                        Object value3 = entry.getValue();
                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        jSONArray.put(LIZIZ((Map) value3, jSONObject3));
                    }
                    jSONObject2.put((String) entry.getKey(), jSONArray);
                }
            }
        }
        return jSONObject2;
    }

    public static Map LIZ(Map map, Map map2) {
        Object obj;
        Object obj2;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof Integer) {
                if (entry.getValue() == 1 && (obj = map2.get(entry.getKey())) != null) {
                    linkedHashMap.put(entry.getKey(), obj);
                }
            } else if ((value instanceof Map) && (obj2 = map2.get(entry.getKey())) != null) {
                if (obj2 instanceof Map) {
                    Object key = entry.getKey();
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    linkedHashMap.put(key, LIZ((Map) value2, (Map) obj2));
                } else if (obj2 instanceof List) {
                    Object key2 = entry.getKey();
                    Iterable iterable = (Iterable) obj2;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterable, 10));
                    for (Object obj3 : iterable) {
                        Object value3 = entry.getValue();
                        Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        arrayList.add(LIZ((Map) value3, (Map) obj3));
                    }
                    linkedHashMap.put(key2, arrayList);
                } else if (obj2 instanceof JSONArray) {
                    JSONArray jSONArray = new JSONArray();
                    JSONArray jSONArray2 = (JSONArray) obj2;
                    int length = jSONArray2.length();
                    for (int i = 0; i < length; i++) {
                        JSONObject jSONObject = JSONArrayProtectorUtils.getJSONObject(jSONArray2, i);
                        Intrinsics.checkNotNullExpressionValue(jSONObject, "this.getJSONObject(i)");
                        Object value4 = entry.getValue();
                        Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                        jSONArray.put(LIZIZ((Map) value4, jSONObject));
                    }
                    linkedHashMap.put(entry.getKey(), jSONArray);
                } else if (obj2 instanceof JSONObject) {
                    Object key3 = entry.getKey();
                    Object value5 = entry.getValue();
                    Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.collections.Map<kotlin.String, kotlin.Any>");
                    linkedHashMap.put(key3, LIZIZ((Map) value5, (JSONObject) obj2));
                } else {
                    CrashlyticsWrapper.log("[cropResponse] failed to crop ");
                }
            }
        }
        return linkedHashMap;
    }

    public C0KYG(C0KYI requestResult, Map map, Number number, int i) {
        Integer num;
        Map<String, ? extends Object> map2;
        Map<String, ? extends Object> map3;
        if ((i & 4) != 0) {
            num = requestResult.LIZ;
        } else {
            num = null;
        }
        if ((i & 16) != 0) {
            map2 = requestResult.LIZIZ;
        } else {
            map2 = null;
        }
        if ((i & 32) != 0) {
            map3 = requestResult.LIZJ;
        } else {
            map3 = null;
        }
        number = (i & 256) != 0 ? 0 : number;
        Intrinsics.checkNotNullParameter(requestResult, "requestResult");
        this.LIZ = requestResult;
        this.LIZIZ = map;
        this.LIZJ = num;
        this.LIZLLL = null;
        this.LJ = map2;
        this.LJFF = map3;
        this.LJI = null;
        this.LJII = null;
        this.LJIIIIZZ = number;
    }
}
