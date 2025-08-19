package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.Mob;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewareLiveSearchFilter;
import com.bytedance.android.livesdk.log.filter.IMiddlewarePageFilter;
import com.bytedance.android.livesdk.log.model.LiveSearchLog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.074l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18452074l {
    public static String LIZIZ() {
        return Mob.CC.getValue("action_type", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
    }

    public static String LIZLLL() {
        return Mob.CC.getValue("enter_method", MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class));
    }

    public static String LIZ() {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if ((filter instanceof IMiddlewarePageFilter) && filter.getMap().containsKey("video_id")) {
            return filter.getMap().get("video_id");
        }
        return "";
    }

    public static String LIZJ() {
        String str;
        String str2;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter instanceof IMiddlewarePageFilter) {
            if (!filter.getMap().containsKey("enter_from") || filter.getMap().get("enter_from") == null) {
                str = "";
            } else {
                str = filter.getMap().get("enter_from");
            }
            if (!filter.getMap().containsKey("source") || filter.getMap().get("source") == null) {
                str2 = "";
            } else {
                str2 = filter.getMap().get("source");
            }
            Map<String, String> map = filter.getMap();
            InterfaceC1613830rzO interfaceC1613830rzOLIZJ = C1689206ch.LIZJ(0L, null);
            if (interfaceC1613830rzOLIZJ != null && str != null) {
                interfaceC1613830rzOLIZJ.dataMapping(str, str2, map);
            }
            if (map.containsKey("enter_from_ad_type") && !TextUtils.isEmpty(map.get("enter_from_ad_type"))) {
                return map.get("enter_from_ad_type");
            }
            if (map.containsKey("enter_from_merge") && !TextUtils.isEmpty(map.get("enter_from_merge"))) {
                return map.get("enter_from_merge");
            }
        }
        return "";
    }

    public static void LJFF(JSONObject jSONObject) {
        try {
            jSONObject.put("action_type", LIZIZ());
            jSONObject.put("enter_method", LIZLLL());
            jSONObject.put("enter_from_merge", LIZJ());
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ut.liv701", "hlivadexd", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static Map<String, String> LJ(long j) {
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        ILiveLogFilter filter2 = MiddlewareLiveLogger.inst().getFilter(LiveSearchLog.class);
        HashMap map = new HashMap(2);
        if (filter instanceof IMiddlewarePageFilter) {
            if (filter.getMap().containsKey("search_id")) {
                map.put("search_id", filter.getMap().get("search_id"));
            }
            if (filter.getMap().containsKey("search_type")) {
                map.put("search_type", filter.getMap().get("search_type"));
            }
        }
        if (filter2 instanceof IMiddlewareLiveSearchFilter) {
            IMiddlewareLiveSearchFilter iMiddlewareLiveSearchFilter = (IMiddlewareLiveSearchFilter) filter2;
            if (iMiddlewareLiveSearchFilter.getData() != null && iMiddlewareLiveSearchFilter.getData().getSearchParams() != null) {
                map.put("search_params", iMiddlewareLiveSearchFilter.getData().getSearchParams());
            }
            if (iMiddlewareLiveSearchFilter.getData() != null && iMiddlewareLiveSearchFilter.getData().getSearchParamsMap().containsKey(Long.valueOf(j))) {
                map.put("search_params", iMiddlewareLiveSearchFilter.getData().getSearchParamsMap().get(Long.valueOf(j)));
            }
        }
        return map;
    }
}
