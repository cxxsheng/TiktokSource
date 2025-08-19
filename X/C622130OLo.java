package X;

import O.O;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.model.response.RoomInfo;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.ExtraController;
import com.bytedance.android.livesdk.livecommerce.room.controller.business.PromotionListController;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.Deprecated;
import kotlin.Pair;
import org.json.JSONException;
import org.json.JSONObject;

@Deprecated(message = "直播间减少单例获取信息, 改为LiveRoomParams")
/* renamed from: X.0OLo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C622130OLo {
    public static String LIZ;

    public static String LJFF() {
        return LJIIJJI("enter_from_merge");
    }

    public static String LJI() {
        return LJIIJJI("enter_method");
    }

    public static String LJII() {
        return LJIIJJI("follow_status");
    }

    public static String LJIILIIL() {
        return LJIIIIZZ().get("request_id");
    }

    public static String LJIILLIIL() {
        HashMap<String, String> mapLJIIIIZZ = LJIIIIZZ();
        String str = mapLJIIIIZZ.get("enter_from_merge");
        String str2 = mapLJIIIIZZ.get("enter_method");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("");
        sb.append(str);
        sb.append("_temai_");
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static HashMap<String, String> LJIIIIZZ() {
        HashMap<String, String> map;
        Map<String, String> explainReplayCommonParams;
        if (C0OV6.LJJIJIL().LJJI()) {
            map = new HashMap<>(C0OV6.LJJIJIL().LJJJJLL());
        } else {
            C0OWG c0owgLJJJJJL = PromotionListController.LJJJJJL();
            if (c0owgLJJJJJL != null) {
                map = new HashMap<>(c0owgLJJJJJL.getReportParams());
            } else {
                map = new HashMap<>();
            }
        }
        map.put("room_unique_key", C0OV6.LJJIJIL().LJJIIZI());
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null && (explainReplayCommonParams = iECCommonService.getExplainReplayCommonParams()) != null && explainReplayCommonParams.size() > 0) {
            map.putAll(explainReplayCommonParams);
        }
        return map;
    }

    public static HashMap<String, String> LJIIZILJ() {
        C2346411GmK c2346411GmKLJIILLIIL;
        if (C0OV6.LJJIJIL().LJJI() && (c2346411GmKLJIILLIIL = C0OV6.LJJIJIL().LJIILLIIL()) != null) {
            if (c2346411GmKLJIILLIIL.gl1().getValue().containsKey("jump_schema")) {
                HashMap<String, String> map = new HashMap<>(c2346411GmKLJIILLIIL.gl1().getValue());
                map.remove("jump_schema");
                return map;
            }
            return (HashMap) c2346411GmKLJIILLIIL.gl1().getValue();
        }
        return new HashMap<>();
    }

    public static void LJIJI(JSONObject jSONObject) {
        jSONObject.remove("pass_through_log_data");
        jSONObject.remove("multi_room_data");
        jSONObject.remove("single_room_data");
    }

    public static String LIZLLL(Integer num) {
        if (num.intValue() == 1) {
            return "buynow_all";
        }
        if (num.intValue() == 2) {
            return "buynow_part";
        }
        return "live_bubble";
    }

    public static String LJIIJJI(String str) {
        String str2 = LJIIIIZZ().get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return "";
    }

    public static JSONObject LIZIZ(Map<String, String> map) {
        String str;
        if (map != null && (str = map.get("tracker_params")) != null) {
            try {
                return new JSONObject(str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "exttra7p", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
                return null;
            }
        }
        return null;
    }

    public static String LJIILL(HashMap<String, String> map) {
        if (map == null) {
            map = LJIIIIZZ();
        }
        String str = map.get("live_tracker_params");
        if (!TextUtils.isEmpty(str)) {
            try {
                return new JSONObject(str).optString("search_params", "");
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "gseap", "org/json/JSONException", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        return "";
    }

    public static JSONObject LJIJ(Map<String, String> map) {
        if (map == null) {
            return null;
        }
        String str = map.get("pass_through_log_data");
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "patra11lp", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return null;
        }
    }

    public static HashMap<String, String> LJIIIZ(C0OV6 c0ov6) {
        HashMap<String, String> map;
        Map<String, String> explainReplayCommonParams;
        if (c0ov6.LJJI()) {
            map = new HashMap<>(c0ov6.LJJJJLL());
        } else {
            C0OWG c0owgLJLIIL = PromotionListController.LJLIIL(c0ov6.LJJJJJL(), c0ov6.LJJIIZI());
            if (c0owgLJLIIL != null) {
                map = new HashMap<>(c0owgLJLIIL.getReportParams());
            } else {
                map = new HashMap<>();
            }
        }
        IECCommonService iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
        if (iECCommonService != null && (explainReplayCommonParams = iECCommonService.getExplainReplayCommonParams()) != null && explainReplayCommonParams.size() > 0) {
            map.putAll(explainReplayCommonParams);
        }
        return map;
    }

    public static Uri LJJ(Uri uri) {
        Uri.Builder builderBuildUpon = uri.buildUpon();
        builderBuildUpon.clearQuery();
        for (String str : uri.getQueryParameterNames()) {
            if (!str.equals("as_panel")) {
                Iterator<String> it = uri.getQueryParameters(str).iterator();
                while (it.hasNext()) {
                    builderBuildUpon.appendQueryParameter(str, it.next());
                }
            } else {
                builderBuildUpon.appendQueryParameter(str, "0");
            }
        }
        return builderBuildUpon.build();
    }

    public static String LIZJ(HashMap<String, String> map) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("carrier_source", map.get("enter_from_merge"));
            jSONObject.putOpt("source_method", map.get("enter_method"));
            jSONObject.putOpt("ecom_group_type", "live");
            jSONObject.putOpt("carrier_type", "live_add_to_cart");
            jSONObject.putOpt("room_id", map.get("room_id"));
            jSONObject.putOpt("anchor_id", map.get("anchor_id"));
            jSONObject.putOpt("follow_status", map.get("follow_status"));
            jSONObject.putOpt("request_id", map.get("request_id"));
            jSONObject.putOpt("group_id", map.get("group_id"));
            jSONObject.putOpt("enter_from_merge", map.get("enter_from_merge"));
            jSONObject.putOpt("enter_method", map.get("enter_method"));
            jSONObject.putOpt("action_type", map.get("action_type"));
            jSONObject.putOpt("creative_id", map.get("creative_id"));
            jSONObject.putOpt("is_other_channel", map.get("is_other_channel"));
            jSONObject.putOpt("live_tracker_params", map.get("live_tracker_params"));
            jSONObject.putOpt("add_cart_source", "live");
            String str = map.get("search_params");
            if (str != null) {
                jSONObject.putOpt("search_params", str);
            } else {
                jSONObject.putOpt("search_params", LJIILL(map));
            }
            jSONObject.putOpt("log_extra", map.get("log_extra"));
            JSONObject jSONObjectLJJIL = ExtraController.LJJIJL().LJJIL();
            if (jSONObjectLJJIL != null) {
                Iterator<String> itKeys = jSONObjectLJJIL.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    Object objOpt = jSONObjectLJJIL.opt(next);
                    if (objOpt != null) {
                        jSONObject.putOpt(next, objOpt.toString());
                    }
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "geatcar1enti", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
    }

    public static String LJ(String str) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : LJIIIIZZ().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            jSONObject.put("enter_from", "live");
            new StringBuilder();
            jSONObject.put("category_name", O.C(LJFF(), "_temai_", LJIIJJI("enter_method")));
            HashMap<String, String> mapLJIIZILJ = LJIIZILJ();
            if (!mapLJIIZILJ.isEmpty()) {
                for (Map.Entry<String, String> entry2 : mapLJIIZILJ.entrySet()) {
                    jSONObject.put(entry2.getKey(), entry2.getValue());
                }
            }
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("carrier_type", str);
            }
            LJIJI(jSONObject);
            jSONObject.put("ecom_scene_id", C0OTZ.LIZIZ());
            C0OV6 c0ov6LJJIJIL = C0OV6.LJJIJIL();
            jSONObject.put("display_room_id", c0ov6LJJIJIL.LJJJJJL());
            jSONObject.put("display_anchor_id", c0ov6LJJIJIL.LJJJJI());
            jSONObject.put("display_sec_anchor_id", c0ov6LJJIJIL.LJJJJIZL());
            jSONObject.put("display_follow_status", c0ov6LJJIJIL.LJJJJLL().get("follow_status"));
            RoomInfo roomInfoLJJJJL = c0ov6LJJIJIL.LJJJJL();
            if (roomInfoLJJJJL != null && roomInfoLJJJJL.getEcomLinkmicRoomIds() != null) {
                jSONObject.put("ecom_linkmic_room_ids", C19871112iA.LIZ.toJson(roomInfoLJJJJL.getEcomLinkmicRoomIds()));
            }
            return Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "genti", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return "";
        }
    }

    public static String LJIIJ(C0OV6 c0ov6, String str) {
        if (c0ov6 == null) {
            return LJIIJJI(str);
        }
        String str2 = LJIIIZ(c0ov6).get(str);
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        return "";
    }

    public static String LJIILJJIL(String str, String str2) {
        C0OV6 c0ov6LJJLI = C0OV6.LJJLI(str, str2);
        if (c0ov6LJJLI.LJJI() && !c0ov6LJJLI.LJJJLZIJ()) {
            return ProfileManager.VERSION;
        }
        return "0";
    }

    public static String LIZ(String str, String str2, String str3) {
        try {
            Uri uri = Uri.parse(str);
            String queryParameter = uri.getQueryParameter("url");
            if (queryParameter != null) {
                return LJIL(uri, "url", LJIL(Uri.parse(queryParameter), str2, str3).toString()).toString();
            }
            return LJIL(uri, str2, str3).toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "aporreppartordsc", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return str;
        }
    }

    public static String LJIJJLI(String str, String str2, Pair<String, String>... pairArr) {
        Uri uri = Uri.parse(str);
        String queryParameter = uri.getQueryParameter(str2);
        if (queryParameter != null && !queryParameter.isEmpty()) {
            return LJIL(uri, str2, (String) LJIJJ(queryParameter, new String[]{"entrance_info"}, 0, pairArr)).toString();
        }
        return str;
    }

    public static Uri LJIL(Uri uri, String str, String str2) {
        if (str2 != null) {
            Uri.Builder builderBuildUpon = uri.buildUpon();
            if (TextUtils.isEmpty(uri.getQueryParameter(str))) {
                builderBuildUpon.appendQueryParameter(str, str2);
            } else {
                builderBuildUpon.clearQuery();
                for (String str3 : uri.getQueryParameterNames()) {
                    if (!str3.equals(str)) {
                        Iterator<String> it = uri.getQueryParameters(str3).iterator();
                        while (it.hasNext()) {
                            builderBuildUpon.appendQueryParameter(str3, it.next());
                        }
                    } else {
                        builderBuildUpon.appendQueryParameter(str3, str2);
                    }
                }
            }
            return builderBuildUpon.build();
        }
        return uri;
    }

    public static String LJIIL(String str, String str2, String str3) {
        try {
            JSONObject jSONObject = new JSONObject();
            for (Map.Entry<String, String> entry : LJIIIIZZ().entrySet()) {
                jSONObject.put(entry.getKey(), entry.getValue());
            }
            if (str3 != null) {
                try {
                    JSONObject jSONObject2 = new JSONObject(str3);
                    Iterator<String> itKeys = jSONObject2.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        Object objOpt = jSONObject2.opt(next);
                        if (objOpt != null) {
                            jSONObject.putOpt(next, objOpt.toString());
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "gpro11lienti", "java/lang/Exception", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(e);
                }
            }
            jSONObject.put("enter_from", "live");
            new StringBuilder();
            jSONObject.put("category_name", O.C(LJFF(), "_temai_", LJIIJJI("enter_method")));
            jSONObject.put("carrier_type", str2);
            HashMap<String, String> mapLJIIZILJ = LJIIZILJ();
            if (!mapLJIIZILJ.isEmpty()) {
                for (Map.Entry<String, String> entry2 : mapLJIIZILJ.entrySet()) {
                    jSONObject.put(entry2.getKey(), entry2.getValue());
                }
            }
            jSONObject.put("live_list_channel", str);
            LJIJI(jSONObject);
            jSONObject.put("ecom_scene_id", C0OTZ.LIZIZ());
            C0OV6 c0ov6LJJIJIL = C0OV6.LJJIJIL();
            jSONObject.put("display_room_id", c0ov6LJJIJIL.LJJJJJL());
            jSONObject.put("display_anchor_id", c0ov6LJJIJIL.LJJJJI());
            jSONObject.put("display_sec_anchor_id", c0ov6LJJIJIL.LJJJJIZL());
            jSONObject.put("display_follow_status", c0ov6LJJIJIL.LJJJJLL().get("follow_status"));
            RoomInfo roomInfoLJJJJL = c0ov6LJJIJIL.LJJJJL();
            if (roomInfoLJJJJL != null && roomInfoLJJJJL.getEcomLinkmicRoomIds() != null) {
                jSONObject.put("ecom_linkmic_room_ids", C19871112iA.LIZ.toJson(roomInfoLJJJJL.getEcomLinkmicRoomIds()));
            }
            return Uri.encode(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.li.liv.ev.ece1", "gpro11lienti", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e2);
            return "";
        }
    }

    public static Object LJIJJ(Object obj, String[] strArr, int i, Pair<String, String>... pairArr) throws JSONException {
        JSONObject jSONObject;
        boolean z;
        try {
            if (obj instanceof JSONObject) {
                jSONObject = (JSONObject) obj;
                z = true;
            } else if (obj instanceof String) {
                String str = (String) obj;
                if (TextUtils.isEmpty(str)) {
                    str = "{}";
                }
                jSONObject = new JSONObject(str);
                z = false;
            } else {
                return obj;
            }
            if (i >= strArr.length) {
                for (Pair<String, String> pair : pairArr) {
                    if (pair.getFirst() != null && pair.getSecond() != null) {
                        jSONObject.put(pair.getFirst(), pair.getSecond());
                    }
                }
            } else {
                Object objOpt = jSONObject.opt(strArr[i]);
                if (objOpt != null) {
                    jSONObject.put(strArr[i], LJIJJ(objOpt, strArr, i + 1, pairArr));
                }
            }
            if (z) {
                return jSONObject;
            }
            obj = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
            return obj;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ev.ece1", "repdeelevj", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            return obj;
        }
    }
}
