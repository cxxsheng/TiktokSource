package X;

import com.bytedance.android.ec.core.imagex.ImageExtensionsKt;
import com.bytedance.android.ec.host.api.core.api.ImagePreloadConfig;
import com.bytedance.forest.utils.LoaderUtils;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0O9X, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O9X {
    public static final Map<String, JSONObject> LIZ = new LinkedHashMap();
    public static final Map<String, Object> LIZIZ = new LinkedHashMap();

    public static C1886380z4z LIZ(String str, String str2, Map map) {
        LinkedHashMap linkedHashMap;
        Set<String> setKeySet;
        C1886380z4z c1886380z4z = new C1886380z4z(str, str2);
        if (map != null && (setKeySet = (linkedHashMap = (LinkedHashMap) map).keySet()) != null) {
            for (String str3 : setKeySet) {
                Object obj = linkedHashMap.get(str3);
                if (obj != null) {
                    c1886380z4z.recordBizCategory(str3, obj);
                }
            }
        }
        return c1886380z4z;
    }

    public static void LIZJ(JSONObject jSONObject, JSONObject data, final ImagePreloadConfig extras) throws JSONException {
        String saveConfigPageTag;
        JSONObject configCache;
        JSONObject jSONObjectOptJSONObject = jSONObject;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(extras, "extras");
        Map<String, Object> monitorParams = extras.getMonitorParams();
        if (monitorParams != null) {
            LIZIZ.putAll(monitorParams);
        }
        if (extras.getNeedSaveConfig() && LoaderUtils.INSTANCE.isNotNullOrEmpty(extras.getSaveConfigPageTag()) && (configCache = extras.getConfigCache()) != null) {
            Map<String, JSONObject> map = LIZ;
            String saveConfigPageTag2 = extras.getSaveConfigPageTag();
            Intrinsics.checkNotNull(saveConfigPageTag2);
            map.put(saveConfigPageTag2, configCache);
        }
        if (jSONObjectOptJSONObject == null && (saveConfigPageTag = extras.getSaveConfigPageTag()) != null) {
            JSONObject jSONObject2 = (JSONObject) ((LinkedHashMap) LIZ).get(saveConfigPageTag);
            jSONObjectOptJSONObject = jSONObject2 != null ? jSONObject2.optJSONObject(extras.getConfigUrlTag()) : null;
        }
        ArrayList arrayList = new ArrayList();
        final LinkedHashMap linkedHashMap = new LinkedHashMap();
        if (jSONObjectOptJSONObject != null) {
            LIZIZ(jSONObjectOptJSONObject, data, arrayList, linkedHashMap);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ImageExtensionsKt.LJJIFFI(null, null, LIZ(extras.getBizTag(), extras.getSceneTag(), LIZIZ), (String) it2.next(), null, extras.getPriority(), null, null, true);
        }
        Iterator it3 = linkedHashMap.keySet().iterator();
        while (it3.hasNext()) {
            final long jLongValue = ((Number) it3.next()).longValue();
            Schedulers.io().scheduleDirect(new Runnable() { // from class: X.0O9W
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    List<String> list = linkedHashMap.get(Long.valueOf(jLongValue));
                    if (list != null) {
                        ImagePreloadConfig imagePreloadConfig = extras;
                        Iterator<T> it4 = list.iterator();
                        while (it4.hasNext()) {
                            ImageExtensionsKt.LJJIFFI(null, null, C0O9X.LIZ(imagePreloadConfig.getBizTag(), imagePreloadConfig.getSceneTag(), C0O9X.LIZIZ), (String) it4.next(), null, imagePreloadConfig.getPriority(), null, null, true);
                        }
                    }
                }
            }, jLongValue, TimeUnit.MILLISECONDS);
        }
    }

    public static void LIZIZ(JSONObject jSONObject, JSONObject jSONObject2, List list, Map map) throws JSONException {
        JSONArray jSONArray;
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objOpt = jSONObject.opt(next);
            if (objOpt != null) {
                if (Intrinsics.areEqual(next, "__*_common_*__") && (objOpt instanceof JSONObject)) {
                    JSONObject jSONObject3 = (JSONObject) objOpt;
                    Iterator<String> itKeys2 = jSONObject2.keys();
                    Intrinsics.checkNotNullExpressionValue(itKeys2, "keys(...)");
                    while (itKeys2.hasNext()) {
                        Object objOpt2 = jSONObject2.opt(itKeys2.next());
                        if (objOpt2 instanceof JSONObject) {
                            LIZIZ(jSONObject3, (JSONObject) objOpt2, list, map);
                        }
                    }
                    return;
                }
                Object objOpt3 = jSONObject2.opt(next);
                if (objOpt3 == null) {
                    continue;
                } else if (objOpt instanceof JSONObject) {
                    if (objOpt3 instanceof JSONObject) {
                        LIZIZ((JSONObject) objOpt, (JSONObject) objOpt3, list, map);
                    }
                } else {
                    int i = 0;
                    if (objOpt instanceof String) {
                        if (Intrinsics.areEqual(objOpt, "__preload_this_image_url__")) {
                            if (objOpt3 instanceof String) {
                                list.add(objOpt3);
                            }
                        } else if (Intrinsics.areEqual(objOpt, "__preload_first_image_in_this_array__") && (objOpt3 instanceof JSONArray) && (jSONArray = (JSONArray) objOpt3) != null && jSONArray.length() > 0) {
                            Object obj = jSONArray.get(0);
                            if ((obj instanceof String) && obj != null) {
                                list.add(obj);
                            }
                        }
                    } else if (objOpt instanceof JSONArray) {
                        JSONArray jSONArray2 = (JSONArray) objOpt;
                        if (jSONArray2.length() != 0 && (jSONArray2.get(0) instanceof JSONObject) && (objOpt3 instanceof JSONArray)) {
                            JSONArray jSONArray3 = (JSONArray) objOpt3;
                            if (jSONArray3.length() >= jSONArray2.length()) {
                                Object obj2 = jSONArray2.get(0);
                                Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type org.json.JSONObject");
                                JSONObject jSONObject4 = (JSONObject) obj2;
                                int iMin = Math.min(jSONArray3.length(), jSONObject4.optInt("iterator_limit", 2147483637));
                                Object objOpt4 = jSONObject4.opt("iterator_rules");
                                if (objOpt4 != null && (objOpt4 instanceof JSONObject)) {
                                    int iOptInt = jSONObject4.optInt("immediate_limit", UserPublishActiveness.INVALID_VALUE);
                                    long jOptLong = jSONObject4.optLong("wait_time", -1L);
                                    if (iOptInt < iMin && jOptLong > 0) {
                                        while (i < iOptInt) {
                                            if (jSONArray3.get(i) instanceof JSONObject) {
                                                Object obj3 = jSONArray3.get(i);
                                                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type org.json.JSONObject");
                                                LIZIZ((JSONObject) objOpt4, (JSONObject) obj3, list, map);
                                            }
                                            i++;
                                        }
                                        List arrayList = (List) ((LinkedHashMap) map).get(Long.valueOf(jOptLong));
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            map.put(Long.valueOf(jOptLong), arrayList);
                                        }
                                        while (iOptInt < iMin) {
                                            if (jSONArray3.get(iOptInt) instanceof JSONObject) {
                                                Object obj4 = jSONArray3.get(iOptInt);
                                                Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type org.json.JSONObject");
                                                LIZIZ((JSONObject) objOpt4, (JSONObject) obj4, arrayList, map);
                                            }
                                            iOptInt++;
                                        }
                                    } else {
                                        while (i < iMin) {
                                            if (jSONArray3.get(i) instanceof JSONObject) {
                                                JSONObject jSONObject5 = (JSONObject) objOpt4;
                                                Object obj5 = jSONArray3.get(i);
                                                Intrinsics.checkNotNull(obj5, "null cannot be cast to non-null type org.json.JSONObject");
                                                LIZIZ(jSONObject5, (JSONObject) obj5, list, map);
                                            }
                                            i++;
                                        }
                                    }
                                }
                            } else {
                                continue;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
    }
}
