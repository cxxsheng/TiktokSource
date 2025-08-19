package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.fastgjson.FastJSONObject;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.01yS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C550101yS {
    public static Long LIZ;
    public static AbstractC1253030ibS LIZIZ;

    public static List LIZIZ(String str) {
        JSONObject jSONObject;
        ArrayList arrayList = new ArrayList();
        Map<String, JsonObject> mapLIZ = C01QV.LIZ().LIZ();
        if (mapLIZ != null) {
            try {
                JsonObject jsonObject = mapLIZ.get(str);
                if (jsonObject == null || (jSONObject = FastJSONObject.LIZIZ(jsonObject)) == null) {
                    jSONObject = new JSONObject(String.valueOf(mapLIZ.get(str)));
                }
                if (!jSONObject.has("pair_keys")) {
                    return arrayList;
                }
                Object objFromJson = new Gson().fromJson(jSONObject.optString("pair_keys"), new TypeToken<List<? extends String>>() { // from class: X.01oI
                }.getType());
                Intrinsics.checkNotNull(objFromJson, "null cannot be cast to non-null type java.util.ArrayList<kotlin.String>");
                return (ArrayList) objFromJson;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.col4.upl11", "gpai2key1", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("UploaderEventColoringManager", "解析pairs失败");
            }
        }
        return arrayList;
    }

    public static Map LIZJ(List list, JSONObject jSONObject) {
        if (list != null && !list.isEmpty()) {
            HashMap map = new HashMap();
            try {
                Iterator<String> itKeys = jSONObject.keys();
                Intrinsics.checkNotNull(itKeys);
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str = (String) it.next();
                        if (Intrinsics.areEqual(str, next)) {
                            map.put(str, jSONObject.optString(next));
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.col4.upl11", "gvapai3", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("UploaderEventColoringManager", "getValuePairs 失败");
            }
            return map;
        }
        return null;
    }

    public static boolean LIZ(JSONArray jSONArray, JSONObject jSONObject) {
        if (!C373601Ql.LIZ()) {
            CrashlyticsWrapper.log("UploaderEventColoringManager", "开始过滤filter filterArray " + jSONArray + " eventValuePairsObj " + jSONObject);
        }
        if (jSONArray == null || jSONArray.length() < 1) {
            return true;
        }
        int length = jSONArray.length();
        int length2 = jSONArray.length();
        for (int i = 0; i < length2; i++) {
            try {
                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArray, i);
                Iterator<String> itKeys = jSONObject2.keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    CrashlyticsWrapper.log("UploaderEventColoringManager", "filter key " + next);
                    Iterator<String> itKeys2 = jSONObject.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (true) {
                        if (itKeys2.hasNext()) {
                            String next2 = itKeys2.next();
                            CrashlyticsWrapper.log("UploaderEventColoringManager", "pairs key " + next2);
                            if (Intrinsics.areEqual(next, next2) && !jSONObject2.get(next).equals(jSONObject.get(next2))) {
                                length--;
                                CrashlyticsWrapper.log("UploaderEventColoringManager", "mapping count " + length);
                                break;
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.col4.upl11", "fil", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("BizEventFilterInfo", "解析失败");
            }
        }
        CrashlyticsWrapper.log("UploaderEventColoringManager", "return mapping count " + length);
        if (length > 0) {
            return true;
        }
        return false;
    }

    public static boolean LIZLLL(String eventName, JSONObject jSONObject) {
        Map<String, JsonObject> mapLIZ;
        JSONObject jSONObject2;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (!C373601Ql.LIZ()) {
            CrashlyticsWrapper.log("UploaderEventColoringManager", "开始匹配，eventName " + eventName + "  eventDataObj " + jSONObject);
        }
        boolean zLIZ = false;
        if (jSONObject != null && (mapLIZ = C01QV.LIZ().LIZ()) != null) {
            try {
                if (mapLIZ.get(eventName) == null) {
                    return false;
                }
                if (!C373601Ql.LIZ()) {
                    CrashlyticsWrapper.log("UploaderEventColoringManager", "isMapping canRecordBizEventMap " + mapLIZ + ' ');
                }
                JsonObject jsonObject = mapLIZ.get(eventName);
                if (jsonObject == null || (jSONObject2 = FastJSONObject.LIZIZ(jsonObject)) == null) {
                    jSONObject2 = new JSONObject(String.valueOf(mapLIZ.get(eventName)));
                }
                if (!jSONObject2.has("pairs_filter")) {
                    return true;
                }
                zLIZ = LIZ(JSONObjectProtectorUtils.getJSONArray(jSONObject2, "pairs_filter"), jSONObject);
                return zLIZ;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.rou1.col4.upl11", "ismap3", "java/lang/Exception", ProfileManager.VERSION);
                CrashlyticsWrapper.log("UploaderEventColoringManager", "filter 失败");
            }
        }
        return zLIZ;
    }
}
