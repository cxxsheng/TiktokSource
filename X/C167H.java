package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.statisticlogger.DeviceidManager;
import com.bytedance.ies.xbridge.ReadableMapImpl;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.poi.service.IPoiDebugService;
import com.ss.android.ugc.aweme.utils.Md5Utils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.167H, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C167H {
    public static final HashMap<String, ConcurrentHashMap<String, String>> LIZ = new HashMap<>();

    @JvmStatic
    public static final String LIZJ() {
        StringBuilder sb = StringBuilderCache.get();
        String strTryGetDeviceId = DeviceidManager.INSTANCE.tryGetDeviceId();
        if (strTryGetDeviceId == null) {
            strTryGetDeviceId = "";
        }
        sb.append(strTryGetDeviceId);
        sb.append(System.currentTimeMillis());
        String strHexDigest = Md5Utils.hexDigest(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(strHexDigest, "hexDigest(...)");
        return strHexDigest;
    }

    @JvmStatic
    public static final synchronized String LIZLLL(HashMap<String, String> infoMap) {
        String strLIZJ;
        Intrinsics.checkNotNullParameter(infoMap, "infoMap");
        strLIZJ = LIZJ();
        LIZ.put(strLIZJ, C01V0.LIZ(infoMap));
        return strLIZJ;
    }

    @JvmStatic
    public static final synchronized void LJFF(String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        LIZ.remove(sessionId);
    }

    public static JSONObject LIZ(ConcurrentHashMap concurrentHashMap) {
        JSONObject jSONObject;
        String str = (String) concurrentHashMap.get(MiPushMessage.KEY_EXTRA);
        if (C041T.LIZ(str)) {
            try {
                Intrinsics.checkNotNull(str);
                jSONObject = new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.tr.tra25", "apadp", "org/json/JSONException", ProfileManager.VERSION);
                jSONObject = new JSONObject();
            }
        } else {
            jSONObject = new JSONObject();
        }
        C1022980ccP.LIZ("ad_entrance", concurrentHashMap.get("ad_entrance"), jSONObject);
        C1022980ccP.LIZ("value", concurrentHashMap.get("creative_id"), jSONObject);
        C1022980ccP.LIZ("group_id", concurrentHashMap.get("ad_groupid"), jSONObject);
        C1022980ccP.LIZ("is_other_channel", concurrentHashMap.get("is_other_channel"), jSONObject);
        C1022980ccP.LIZ("log_extra", concurrentHashMap.get("log_extra"), jSONObject);
        C1022980ccP.LIZ("ad_type", concurrentHashMap.get("ad_type"), jSONObject);
        C1022980ccP.LIZ("groupon_id", concurrentHashMap.get("groupon_id"), jSONObject);
        C1022980ccP.LIZ("ad_extra_data", concurrentHashMap.get("ad_extra_data"), jSONObject);
        return jSONObject;
    }

    public static String LIZIZ(ConcurrentHashMap concurrentHashMap) {
        JSONObject jSONObject;
        String strOptString;
        try {
            String str = (String) concurrentHashMap.get("life_extra_info");
            if (C041T.LIZ(str)) {
                jSONObject = new JSONObject(str);
            } else {
                jSONObject = new JSONObject();
            }
            if (C041T.LIZ(jSONObject.optString("life_share_ext"))) {
                strOptString = jSONObject.optString("life_share_ext");
            } else {
                strOptString = (String) concurrentHashMap.get("life_share_ext");
                if (strOptString == null) {
                    strOptString = "{}";
                }
            }
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject.put("life_share_ext", C18S2.LIZ(strOptString)));
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.tr.tra25", "bulifexi", "java/lang/Exception", ProfileManager.VERSION);
            String str2 = (String) concurrentHashMap.get("life_extra_info");
            if (str2 == null) {
                return "{}";
            }
            return str2;
        }
    }

    /* JADX WARN: Failed to find 'out' block for switch in B:10:0x0035. Please report as an issue. */
    @JvmStatic
    public static final synchronized JSONObject LJ(String sessionId) {
        JSONObject jSONObject;
        boolean z;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        ConcurrentHashMap<String, String> concurrentHashMap = LIZ.get(sessionId);
        if (concurrentHashMap != null) {
            jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : concurrentHashMap.entrySet()) {
                String key = entry.getKey();
                switch (key.hashCode()) {
                    case -1152230954:
                        if (!key.equals("ad_type")) {
                            z = false;
                            break;
                        }
                        z = true;
                        break;
                    case -831224811:
                        if (!key.equals("ad_extra_data")) {
                            z = false;
                            break;
                        }
                        z = true;
                        break;
                    case 1297081436:
                        if (!key.equals("groupon_id")) {
                            z = false;
                            break;
                        }
                        z = true;
                        break;
                    case 1609017170:
                        if (key.equals("ad_entrance")) {
                            z = true;
                            break;
                        }
                        z = false;
                        break;
                    default:
                        z = false;
                        break;
                }
                if (!z) {
                    if (Intrinsics.areEqual(entry.getKey(), "creative_id")) {
                        jSONObject.put("cid", entry.getValue());
                    }
                    jSONObject.put(entry.getKey(), entry.getValue());
                }
            }
            jSONObject.put(MiPushMessage.KEY_EXTRA, LIZ(concurrentHashMap));
            jSONObject.put("life_extra_info", LIZIZ(concurrentHashMap));
        } else {
            jSONObject = null;
        }
        return jSONObject;
    }

    @JvmStatic
    public static final synchronized boolean LJII(String sessionId, HashMap<String, String> map) {
        boolean z;
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        HashMap<String, ConcurrentHashMap<String, String>> map2 = LIZ;
        ConcurrentHashMap<String, String> concurrentHashMap = map2.get(sessionId);
        if (concurrentHashMap == null) {
            z = false;
        } else {
            z = true;
        }
        if (map == null) {
            return z;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("session_id", sessionId);
        EventCenter.enqueueEvent(new Event("poi_session_info_update", jCurrentTimeMillis, new ReadableMapImpl(jSONObject)));
        if (concurrentHashMap == null) {
            map2.put(sessionId, C01V0.LIZ(map));
        } else {
            C01V0.LIZIZ(map, concurrentHashMap);
        }
        return z;
    }

    @JvmStatic
    public static final synchronized boolean LJI(String sessionId, String caller, HashMap map) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(caller, "caller");
        ((IPoiDebugService) ServiceManager.get().getService(IPoiDebugService.class)).checkPoiCoreParamsConflict(sessionId, LIZ.get(sessionId), C01V0.LIZ(map), caller);
        return LJII(sessionId, map);
    }
}
