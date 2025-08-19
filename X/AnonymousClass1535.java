package X;

import android.text.Html;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogAppLog;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.bytedance.ug.sdk.luckydog.api.window.LuckyDialogConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1535, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1535 {
    public static String LIZ(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return "";
            }
            return Html.fromHtml(str).toString();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "convertFromHtml", "java/lang/Throwable", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", th.getMessage(), th);
            return "";
        }
    }

    public static void LJIIIIZZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("toast_key", str2).put("toast_name", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_toast_receive", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendToastReceiveEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
    }

    public static void LJIIIZ(String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("toast_key", str2).put("toast_name", str);
            LuckyDogAppLog.onAppLogEvent("luckydog_toast_show", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendToastShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
    }

    public static void LIZLLL(long j, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("push_id", j).put("push_name", LIZ(str)).put("push_key", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendFakePushReceiveEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
        LuckyDogAppLog.onAppLogEvent("basic_fake_push_receive", jSONObject);
    }

    public static void LJ(long j, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("push_id", j).put("push_name", LIZ(str)).put("push_key", str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendFakePushShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
        LuckyDogAppLog.onAppLogEvent("basic_fake_push_show", jSONObject);
    }

    public static void LJII(String str, String str2, boolean z) throws JSONException {
        int i;
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObjectPut = jSONObject.put("sidebar_key", str);
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObjectPut.put("success", i).put(MiPushCommandMessage.KEY_REASON, str2);
            LuckyDogAppLog.onAppLogEvent("luckydog_task_sidebar_show", jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendSideBarShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
    }

    public static void LIZJ(long j, String str, String str2, String str3, boolean z) throws JSONException {
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("success", i);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("push_id", j);
            jSONObject.put("push_name", LIZ(str2));
            jSONObject.put("push_key", str3);
            LuckyDogAppLog.onAppLogEvent("luckydog_fake_push_dequeue", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "onLetterRequestPoll", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
    }

    public static void LJFF(int i, long j, String str, String str2, String str3) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pop_id", j).put("pop_name", LIZ(str)).put("button_name", LIZ(str2)).put("show_time", i).put("pop_key", str3);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendPopupClickEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
        LuckyDogAppLog.onAppLogEvent("basic_pop_click", jSONObject);
    }

    public static void LJI(int i, String str, String str2, String str3, long j, long j2, String str4) {
        long jCurrentTimeMillis = System.currentTimeMillis() - j2;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pop_id", j).put("pop_name", LIZ(str)).put("pop_key", str2).put("enter_from", str3).put("show_time", jCurrentTimeMillis).put("is_force", i).put("activiy_name", str4);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "sendPopupShowEvent", "org/json/JSONException", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
        LuckyDogAppLog.onAppLogEvent("basic_pop_show", jSONObject);
        C204938150z.LJIIJ(j, LuckyDialogConstants.PopupStatus.SHOW.getStatus());
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        C204938150z.LJI(j, str, str2, str3, "success", z);
        C151E.LJ(j);
    }

    public static void LIZIZ(String str, long j, String str2, String str3, String str4, boolean z, int i, String str5) throws JSONException {
        int i2;
        try {
            JSONObject jSONObject = new JSONObject();
            if (z) {
                i2 = 1;
            } else {
                i2 = 0;
            }
            jSONObject.put("success", i2);
            jSONObject.put(MiPushCommandMessage.KEY_REASON, str);
            jSONObject.put("pop_id", j);
            jSONObject.put("pop_name", LIZ(str2));
            jSONObject.put("pop_key", str3);
            jSONObject.put("enter_from", str4);
            jSONObject.put("reason_number", i);
            jSONObject.put("reason_str", str5);
            LuckyDogAppLog.onAppLogEvent("luckydog_pop_dequeue", jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ug.sd.luc.wi.man.WindowEventHelper", "onDialogRequestPoll", "java/lang/Exception", ProfileManager.VERSION);
            LuckyDogLogger.e("WindowEventHelper", e.getLocalizedMessage(), e);
        }
    }
}
