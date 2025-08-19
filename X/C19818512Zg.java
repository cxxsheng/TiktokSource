package X;

import O.O;
import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.crash.Ensure;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.common.util.ToolUtils;
import com.ss.android.ugc.aweme.miniapp_api.services.MiniAppServiceProxy;
import com.ss.android.ugc.aweme.minigame_api.merge.services.MiniGameServiceProxy;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19818512Zg {
    public static void onAppSeeEvent(String str, Map<String, Object> map) {
        C1105300elB.LIZ.LJ(new C1104700ekD(str, map, 2));
    }

    public static void LIZ(String str, Map<String, String> map) {
        Set<Map.Entry<String, String>> setEntrySet;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            if (!TextUtils.isEmpty(null)) {
                if (map == null) {
                    map = new HashMap<>();
                }
                map.put("launch_from", null);
            }
            C21684019mt c21684019mt = C1105300elB.LIZ;
            HashMap map2 = new HashMap();
            if (map != null && (setEntrySet = map.entrySet()) != null) {
                for (Map.Entry<String, String> entry : setEntrySet) {
                    map2.put(entry.getKey(), entry.getValue());
                }
            }
            c21684019mt.LJ(new C1104700ekD(str, map2, 16));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob6", "oev3", "java/lang/Exception", ProfileManager.VERSION);
            Ensure.ensureNotReachHere(e, O.C("MobClickCombiner. Name：", str));
        }
    }

    public static void onEvent(Context context, String str) throws JSONException {
        if (!TextUtils.isEmpty(str) && context != null) {
            if (!TextUtils.isEmpty(null)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("launch_from", (Object) null);
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob6", "oe", "org/json/JSONException", ProfileManager.VERSION);
                }
                C1105300elB.LIZ.LIZLLL(null, null, "event_v1", str, null, jSONObject);
                return;
            }
            C1105300elB.LIZ.LIZLLL(null, null, "event_v1", str, null, null);
        }
    }

    public static void onEvent(Context context, String str, String str2) throws JSONException {
        if (!TextUtils.isEmpty(str) && context != null) {
            if (!TextUtils.isEmpty(null)) {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("launch_from", (Object) null);
                    return;
                } catch (JSONException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob6", "oe", "org/json/JSONException", ProfileManager.VERSION);
                    C1105300elB.LIZ.LIZLLL(null, null, "event_v1", str, str2, jSONObject);
                    return;
                }
            }
            C1105300elB.LIZ.LIZLLL(null, null, "event_v1", str, str2, null);
        }
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2) {
        onEvent(context, "event_v1", str, str2, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, j, j2, null);
    }

    public static void onEvent(Context context, String str, String str2, long j, long j2, JSONObject jSONObject) {
        onEvent(context, "event_v1", str, str2, j, j2, jSONObject);
    }

    public static void onEvent(Context context, String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject;
        String str4 = str;
        try {
            if (!ToolUtils.isMainProcess(context) && MiniGameServiceProxy.inst().getService().getMobClickCombinerIpcService().isEnabled()) {
                MiniGameServiceProxy.inst().getService().getMobClickCombinerIpcService().onEvent(context, str4, str2, str3, j, j2, jSONObject2);
                return;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com.mob6", "com_ss_android_ugc_aweme_common_MobClickCombiner_com_ss_android_ugc_aweme_minigame_impl_merge_lancet_StatisticLoggerMobClickCombinerLancet_onEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        try {
            if (!ToolUtils.isMainProcess(context) && MiniAppServiceProxy.inst().getService().getMobClickCombinerIpcService().isEnabled()) {
                MiniAppServiceProxy.inst().getService().getMobClickCombinerIpcService().onEvent(context, str4, str2, str3, j, j2, jSONObject2);
                return;
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.com.mob6", "com_ss_android_ugc_aweme_common_MobClickCombiner_com_ss_android_ugc_aweme_miniapp_impl_lancet_StatisticLoggerMobClickCombinerLancet_onEvent", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
        if (!TextUtils.isEmpty(str2)) {
            if (TextUtils.isEmpty(str4)) {
                str4 = "event_v1";
            }
            if (!StringUtils.isEmpty(null)) {
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                try {
                    jSONObject2.put("launch_from", (Object) null);
                } catch (JSONException e3) {
                    CatcherTrace.reportThrowable(e3, "c.s.a.u.aw.com.mob6", "com_ss_android_ugc_aweme_common_MobClickCombiner__onEvent$___twin___", "org/json/JSONException", ProfileManager.VERSION);
                }
            }
            if (context != null) {
                C1105300elB.LIZ.LIZLLL(Long.valueOf(j), Long.valueOf(j2), str4, str2, str3, jSONObject2);
            }
        }
    }
}
