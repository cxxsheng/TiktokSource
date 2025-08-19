package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.settings.BdpInnerSettingsHelper;
import com.bytedance.bdp.service.plug.event.applog.timeline.BizPathModel;
import com.bytedance.bdp.service.plug.event.applog.timeline.StagesModel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.02FK, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02FK {
    public static JSONObject LIZ;
    public static HashMap<String, HashSet<String>> LIZIZ;
    public static JSONObject LIZJ;
    public static HashMap<String, BizPathModel> LIZLLL;
    public static HashSet<String> LJ;

    public static JSONObject LIZIZ() {
        JSONObject jSONObjectOptJSONObject = LIZJ;
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = LIZJ().optJSONObject("biz_paths");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            LIZJ = jSONObjectOptJSONObject;
        }
        return jSONObjectOptJSONObject;
    }

    public static JSONObject LIZJ() {
        JSONObject miniAppSettings = LIZ;
        if (miniAppSettings == null) {
            miniAppSettings = BdpInnerSettingsHelper.getMiniAppSettings("bdp_biz_paths_config");
            if (miniAppSettings == null) {
                miniAppSettings = new JSONObject();
            }
            LIZ = miniAppSettings;
        }
        return miniAppSettings;
    }

    public static HashMap LIZ() throws JSONException {
        JSONObject jSONObject;
        ArrayList<StagesModel> stages;
        JSONArray jSONArrayOptJSONArray;
        JSONObject jSONObject2;
        JSONObject jSONObjectOptJSONObject;
        HashMap map = LIZLLL;
        if (map == null) {
            map = new HashMap();
            try {
                Gson gson = new Gson();
                Iterator<String> itKeys = LIZIZ().keys();
                Intrinsics.checkNotNullExpressionValue(itKeys, "getBizPaths().keys()");
                while (itKeys.hasNext()) {
                    String bizName = itKeys.next();
                    Intrinsics.checkNotNullExpressionValue(bizName, "bizName");
                    Object objFromJson = gson.fromJson(LIZIZ().get(bizName).toString(), new TypeToken<BizPathModel>() { // from class: X.02FL
                    }.getType());
                    Intrinsics.checkNotNullExpressionValue(objFromJson, "gson.fromJson(getBizPath…<BizPathModel>() {}.type)");
                    map.put(bizName, objFromJson);
                    Object obj = LIZIZ().get(bizName);
                    if (obj instanceof JSONObject) {
                        jSONObject = (JSONObject) obj;
                    } else {
                        jSONObject = null;
                    }
                    if (jSONObject != null) {
                        BizPathModel bizPathModel = (BizPathModel) map.get(bizName);
                        if (bizPathModel != null) {
                            bizPathModel.setDefaultMatchParams(jSONObject.optJSONObject("default_match_params"));
                        }
                        BizPathModel bizPathModel2 = (BizPathModel) map.get(bizName);
                        if (bizPathModel2 != null && (stages = bizPathModel2.getStages()) != null && (jSONArrayOptJSONArray = jSONObject.optJSONArray("stages")) != null) {
                            int size = stages.size();
                            for (int i = 0; i < size; i++) {
                                StagesModel stagesModel = stages.get(i);
                                Object obj2 = jSONArrayOptJSONArray.get(i);
                                if (obj2 instanceof JSONObject) {
                                    jSONObject2 = (JSONObject) obj2;
                                } else {
                                    jSONObject2 = null;
                                }
                                if (jSONObject2 == null) {
                                    jSONObjectOptJSONObject = null;
                                } else {
                                    jSONObjectOptJSONObject = jSONObject2.optJSONObject("match_params");
                                }
                                stagesModel.setMatchParams(jSONObjectOptJSONObject);
                            }
                        }
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ev.app1.ti.biz3", "inbizpatcon21", "java/lang/Exception", ProfileManager.VERSION);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("initBizPathConfigs:");
                sb.append(e.getMessage());
                BdpLogger.e("BizPathTimeline", StringBuilderCache.release(sb));
            }
            LIZLLL = map;
        }
        return map;
    }

    public static HashMap LIZLLL() {
        HashMap<String, HashSet<String>> map = new HashMap<>();
        LIZIZ = map;
        HashSet<String> hashSet = new HashSet<>();
        Collection collectionValues = LIZ().values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "getBizPathConfigs().values");
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            Iterator<StagesModel> it2 = ((BizPathModel) it.next()).getStages().iterator();
            while (it2.hasNext()) {
                hashSet.add(it2.next().getName());
            }
        }
        map.put("event", hashSet);
        JSONObject jSONObjectOptJSONObject = LIZJ().optJSONObject("enableConfig");
        if (jSONObjectOptJSONObject != null) {
            Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "it.keys()");
            while (itKeys.hasNext()) {
                String key = itKeys.next();
                HashMap<String, HashSet<String>> map2 = LIZIZ;
                if (map2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("enable");
                    map2 = null;
                }
                if (!map2.containsKey(key)) {
                    HashMap<String, HashSet<String>> map3 = LIZIZ;
                    if (map3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("enable");
                        map3 = null;
                    }
                    Intrinsics.checkNotNullExpressionValue(key, "key");
                    map3.put(key, new HashSet<>());
                }
                JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(jSONObjectOptJSONObject, key);
                int length = jSONArray.length();
                for (int i = 0; i < length; i++) {
                    HashMap<String, HashSet<String>> map4 = LIZIZ;
                    if (map4 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("enable");
                        map4 = null;
                    }
                    HashSet<String> hashSet2 = map4.get(key);
                    if (hashSet2 != null) {
                        hashSet2.add(JSONArrayProtectorUtils.getString(jSONArray, i));
                    }
                }
            }
        } else {
            HashMap<String, HashSet<String>> map5 = LIZIZ;
            if (map5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("enable");
                map5 = null;
            }
            map5.put("enableIsNone", new HashSet<>());
        }
        HashMap<String, HashSet<String>> map6 = LIZIZ;
        if (map6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enable");
            return null;
        }
        return map6;
    }

    public static boolean LJ(String eventName, JSONObject jSONObject) {
        HashMap<String, HashSet<String>> mapLIZLLL;
        String strOptString;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        try {
            mapLIZLLL = LIZIZ;
            if (mapLIZLLL == null) {
                mapLIZLLL = LIZLLL();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.se.plu1.ev.app1.ti.biz3", "isena", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("BizPathTimeline", e);
        }
        if (mapLIZLLL.containsKey("enableIsNone")) {
            return false;
        }
        Set<String> setKeySet = mapLIZLLL.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "enableMap.keys");
        for (String str : setKeySet) {
            HashSet<String> hashSet = mapLIZLLL.get(str);
            if (hashSet != null) {
                if (str.hashCode() == 96891546 && str.equals("event")) {
                    if (hashSet.size() != 0 && !hashSet.contains(eventName)) {
                        return false;
                    }
                } else {
                    if (jSONObject == null || (strOptString = jSONObject.optString(str)) == null) {
                        strOptString = "";
                    }
                    if (!hashSet.contains(strOptString)) {
                        return false;
                    }
                }
            }
        }
        return true;
    }
}
