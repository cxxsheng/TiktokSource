package X;

import com.bytedance.android.atm.api.AtmSDK;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.mannor_data.model.AdData;
import com.ss.android.mannor_data.model.ComponentData;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18yl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21502818yl {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final String LIZLLL(C21505818zF c21505818zF, String type) {
        Map<String, ComponentData> map;
        ComponentData componentData;
        ComponentData.LayoutInformation layoutInformation;
        Intrinsics.checkNotNullParameter(type, "type");
        if (c21505818zF == null || (map = c21505818zF.LJI) == null || (componentData = map.get(type)) == null || (layoutInformation = componentData.getLayoutInformation()) == null) {
            return null;
        }
        return layoutInformation.getComponentId();
    }

    public static Map LIZIZ(String key, Map map) {
        Object obj;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = null;
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get(key);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.ut.ComponentUtils", "getAsMap", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (obj instanceof Map) {
            objCreateFailure = (Map) obj;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (Map) obj2;
    }

    public static List LIZJ(String key, Map map) {
        Object obj;
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj2 = null;
        if (map == null) {
            obj = null;
        } else {
            try {
                obj = map.get(key);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.man1.ut.ComponentUtils", "getAsMapList", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
        }
        if (obj instanceof List) {
            objCreateFailure = (List) obj;
        } else {
            objCreateFailure = null;
        }
        Result.m1866constructorimpl(objCreateFailure);
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (List) obj2;
    }

    @JvmStatic
    public static final String LJ(InterfaceC21510018zv component, C21505818zF c21505818zF) {
        Map<String, InterfaceC21506818zP> map;
        Intrinsics.checkNotNullParameter(component, "component");
        if (c21505818zF == null || (map = c21505818zF.LJIIIIZZ) == null) {
            return null;
        }
        for (String str : map.keySet()) {
            if (component.LIZLLL(str)) {
                return str;
            }
        }
        return null;
    }

    @JvmStatic
    public static final InterfaceC21506818zP LJFF(InterfaceC21510018zv component, C21505818zF c21505818zF) {
        Map<String, InterfaceC21506818zP> map;
        Intrinsics.checkNotNullParameter(component, "component");
        if (c21505818zF == null || (map = c21505818zF.LJIIIIZZ) == null) {
            return null;
        }
        for (String str : map.keySet()) {
            if (component.LIZLLL(str)) {
                return map.get(str);
            }
        }
        return null;
    }

    @JvmStatic
    public static final void LJI(C21505818zF c21505818zF, Map map) {
        String str;
        String str2;
        String str3;
        JSONObject jSONObject;
        Object creativeId;
        Object creativeId2;
        Object obj = "";
        if (c21505818zF == null || map == null) {
            return;
        }
        Object obj2 = map.get("key_type");
        if ((obj2 instanceof String) && (str = (String) obj2) != null) {
            Object obj3 = map.get("key_view");
            if ((obj3 instanceof String) && (str2 = (String) obj3) != null) {
                Object obj4 = map.get("key_life");
                if ((obj4 instanceof String) && (str3 = (String) obj4) != null) {
                    Object obj5 = map.get("key_extra");
                    if (!(obj5 instanceof JSONObject) || (jSONObject = (JSONObject) obj5) == null) {
                        jSONObject = new JSONObject();
                    }
                    try {
                        Map<String, ? extends Object> mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        List listLIZJ = LIZJ(str3, LIZIZ(str2, LIZIZ(str, c21505818zF.LIZLLL)));
                        if (listLIZJ != null) {
                            Iterator it = listLIZJ.iterator();
                            while (it.hasNext()) {
                                Map<String, ? extends Object> mapLIZIZ = LIZIZ("track_params", (Map) it.next());
                                if (mapLIZIZ != null) {
                                    LIZ(c21505818zF, str, jSONObject);
                                    C21505118z8.LIZ.LIZ();
                                    AtmSDK.INSTANCE.reportComponentEvent(mapLIZIZ, jSONObject, mapEmptyMap);
                                }
                            }
                            if (Unit.INSTANCE != null) {
                                return;
                            }
                        }
                        StringBuilder sb = new StringBuilder();
                        sb.append("Get config error，type=");
                        sb.append(str);
                        sb.append(", eventArea=");
                        sb.append(str2);
                        sb.append(", eventName=");
                        sb.append(str3);
                        sb.append(", cid=");
                        AdData adData = c21505818zF.LIZIZ;
                        if (adData == null || (creativeId2 = adData.getCreativeId()) == null) {
                            creativeId2 = "";
                        }
                        sb.append(creativeId2);
                        sb.append(", error=\"componentRule empty\"");
                        C21504918z6.LIZIZ("Spider_Mannor_SDK_ParseConfig", sb.toString());
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.man1.ut.ComponentUtils", "sendATMEvent", "java/lang/Exception", ProfileManager.VERSION);
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("ATM send error，eventArea=");
                        sb2.append(str2);
                        sb2.append(", eventName=");
                        sb2.append(str3);
                        sb2.append(", extraData=");
                        sb2.append(jSONObject);
                        sb2.append(", cid=");
                        AdData adData2 = c21505818zF.LIZIZ;
                        if (adData2 != null && (creativeId = adData2.getCreativeId()) != null) {
                            obj = creativeId;
                        }
                        sb2.append(obj);
                        sb2.append(", error=");
                        sb2.append(e);
                        C21504918z6.LIZIZ("Spider_Mannor_SDK_Send", StringBuilderCache.release(sb2));
                    }
                }
            }
        }
    }

    public static void LIZ(C21505818zF c21505818zF, String str, JSONObject jSONObject) throws JSONException {
        String string;
        Long lValueOf;
        Long creativeId;
        try {
            AdData adData = c21505818zF.LIZIZ;
            if (adData == null || (creativeId = adData.getCreativeId()) == null || (string = creativeId.toString()) == null) {
                string = "";
            }
            jSONObject.put("value", string);
            jSONObject.put("log_extra", c21505818zF.LJ);
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
            if (jSONObjectOptJSONObject == null) {
                jSONObjectOptJSONObject = new JSONObject();
            }
            jSONObjectOptJSONObject.put("component_type", str);
            jSONObjectOptJSONObject.put("style_id", c21505818zF.LJFF);
            ComponentData componentData = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(str);
            String uri = null;
            if (componentData == null) {
                lValueOf = null;
            } else {
                lValueOf = Long.valueOf(componentData.getId());
            }
            jSONObjectOptJSONObject.put("component_id", lValueOf);
            ComponentData componentData2 = (ComponentData) ((LinkedHashMap) c21505818zF.LJI).get(str);
            if (componentData2 != null) {
                uri = componentData2.getUri();
            }
            jSONObjectOptJSONObject.put("uri", uri);
            jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.man1.ut.ComponentUtils", "addRuntimeParams", "java/lang/Exception", ProfileManager.VERSION);
            C21504918z6.LIZIZ("Spider_Mannor_SDK_Crash", e.toString());
        }
    }
}
