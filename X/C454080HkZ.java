package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.push.PushBody;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.routemonitor.RouteMonitor;
import com.ss.android.ugc.awemepushlib.model.PushMsg;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HkZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C454080HkZ {
    public static volatile long LIZ;

    public static void LIZ(String str, boolean z) {
        String str2;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Uri uri = Uri.parse(str);
        if (uri.isOpaque()) {
            return;
        }
        String host = uri.getHost();
        List<String> pathSegments = uri.getPathSegments();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        StringBuilder sb = new StringBuilder("//");
        sb.append(host);
        for (String str3 : pathSegments) {
            if (!TextUtils.isEmpty(str3)) {
                sb.append("/");
                try {
                    Long.parseLong(str3);
                    sb.append("xxx");
                } catch (NumberFormatException e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "ropur", "java/lang/NumberFormatException", ProfileManager.VERSION);
                    sb.append(str3);
                }
            }
        }
        if (queryParameterNames != null && !queryParameterNames.isEmpty()) {
            sb.append("?");
            Iterator<String> it = queryParameterNames.iterator();
            while (it.hasNext()) {
                sb.append(it.next());
                if (it.hasNext()) {
                    sb.append("&");
                }
            }
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("open_url", sb.toString());
            if (z) {
                str2 = ProfileManager.VERSION;
            } else {
                str2 = "0";
            }
            jSONObject.put("is_push", str2);
            TerminalMonitor.monitorCommonLog("deep_link_collect", "", jSONObject);
        } catch (JSONException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.awe.int1.pus4", "ropur", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
        }
    }

    public static void LIZLLL(PushMsg pushMsg, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", pushMsg.rid64);
            jSONObject.put("open_url", pushMsg.openUrl);
            jSONObject.put("pass_through", pushMsg.pass_through);
            jSONObject.put("push_show_type", pushMsg.pushShowType);
            int i = pushMsg.extra.badgeCount;
            if (i < 0) {
                i = pushMsg.badge;
            }
            jSONObject.put("badge", i);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, str);
            jSONObject.put("error_msg", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_push_click_exception", jSONObject, "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "sendPushClickException", "(Lcom/ss/android/ugc/awemepushlib/model/PushMsg;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "senpusclexc", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJ(PushMsg pushMsg, String str, String str2) throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("id", pushMsg.id);
            jSONObject.put("open_url", pushMsg.openUrl);
            jSONObject.put("pass_through", pushMsg.pass_through);
            jSONObject.put("push_show_type", pushMsg.pushShowType);
            jSONObject.put("push_channel", C21754719yI.LIZ(pushMsg.channel));
            int i = pushMsg.extra.badgeCount;
            if (i < 0) {
                i = pushMsg.badge;
            }
            jSONObject.put("badge", i);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, str);
            jSONObject.put("error_msg", str2);
            TrackerAttributionWrapper.mobClickHelperOnEventV3("ug_push_receive_exception", jSONObject, "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "sendPushReceiveException", "(Lcom/ss/android/ugc/awemepushlib/model/PushMsg;Ljava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "senpusrec1exc", "org/json/JSONException", ProfileManager.VERSION);
        }
    }

    public static void LJFF(int i, PushMsg pushMsg, boolean z) {
        boolean z2;
        Object obj;
        Object obj2;
        if (AppMonitor.INSTANCE.getCurrentActivity() == null) {
            z2 = true;
        } else {
            z2 = false;
        }
        Map mapLIZIZ = C454150Hkg.LIZIZ(i, pushMsg, z2);
        String str = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        HashMap map = (HashMap) mapLIZIZ;
        map.put("has_image", obj);
        if (pushMsg.extra.style != 5) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("mediastyle", obj2);
        if (TextUtils.isEmpty(pushMsg.extra.bg_color)) {
            str = "0";
        }
        map.put("colorized", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_show", new JSONObject(mapLIZIZ), "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "sendPushShowEvent", "(Lcom/ss/android/ugc/awemepushlib/model/PushMsg;ZI)V", ProfileManager.VERSION);
    }

    public static void LIZIZ(String str, String str2, boolean z, JSONObject jSONObject) {
        if (!ABManager.getInstance().getBooleanValue(true, "push_click_new_report_opt", 31744, false)) {
            return;
        }
        try {
            LIZJ(str2, jSONObject, new JSONObject(str), z);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "rpusclne", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZJ(String str, JSONObject jSONObject, JSONObject jSONObject2, boolean z) {
        String str2;
        boolean zIsColdBoot;
        long jCurrentTimeMillis;
        JSONObject jSONObject3 = new JSONObject();
        try {
            JSONObject jSONObject4 = new JSONObject(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
            if (jSONObject2 != null) {
                try {
                    jSONObject4.put("push_type", new PushBody(jSONObject2).w);
                } catch (JSONException e) {
                    e = e;
                    jSONObject3 = jSONObject4;
                    CatcherTrace.reportThrowable(e, "c.s.a.u.awe.int1.pus4", "rpusclne", "org/json/JSONException", ProfileManager.VERSION);
                    CrashlyticsWrapper.log("PushAppLogApi", "reportPushClickNew: JSONException");
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("push_click_new", jSONObject3, "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "reportPushClickNew", "(Lorg/json/JSONObject;Lorg/json/JSONObject;ZLjava/lang/String;)V", ProfileManager.VERSION);
                }
            }
            if (z) {
                str2 = "outer";
            } else {
                str2 = "inner";
            }
            jSONObject4.put("surface", str2);
            jSONObject4.put("push_channel", jSONObject.optInt("message_from", -1));
            jSONObject4.put("route_stage", str);
            if (RouteMonitor.LJJJJLL().isInited()) {
                zIsColdBoot = RouteMonitor.LJJJJLL().isColdBoot();
            } else {
                zIsColdBoot = true;
            }
            jSONObject4.put("cold_launch", zIsColdBoot);
            if (LIZ != 0) {
                jCurrentTimeMillis = System.currentTimeMillis() - LIZ;
            } else {
                jCurrentTimeMillis = 0;
            }
            LIZ = System.currentTimeMillis();
            if (TextUtils.equals("activityOnResume", str)) {
                LIZ = 0L;
            }
            jSONObject4.put("cost_time", jCurrentTimeMillis);
            jSONObject3 = jSONObject4;
        } catch (JSONException e2) {
            e = e2;
        }
        TrackerAttributionWrapper.mobClickHelperOnEventV3("push_click_new", jSONObject3, "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "com.ss.android.ugc.awemepushlib.interaction.PushAppLogApi", "reportPushClickNew", "(Lorg/json/JSONObject;Lorg/json/JSONObject;ZLjava/lang/String;)V", ProfileManager.VERSION);
    }

    public static void onEvent(Context context, String str, long j, long j2, JSONObject... jSONObjectArr) {
        if (jSONObjectArr != null && jSONObjectArr.length > 0) {
            C19818512Zg.onEvent(context, "apn", str, j, j2, jSONObjectArr[0]);
        } else {
            C19818512Zg.onEvent(context, "apn", str, j, j2);
        }
    }
}
