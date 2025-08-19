package X;

import android.util.Base64;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.bytertc.engine.utils.LogUtil;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Ozz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C642000Ozz {
    public static C641780Ozd LIZ(String str) {
        LogUtil.i("RTCInfoUtils", "rtcExtInfo:" + str);
        if (str != null && !"".equals(str)) {
            C641780Ozd c641780Ozd = new C641780Ozd();
            try {
                JSONObject jSONObject = new JSONObject(str);
                JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("live_rtc_engine_config");
                if (jSONObjectOptJSONObject != null) {
                    c641780Ozd.LIZ = jSONObjectOptJSONObject.optString("rtc_token");
                    c641780Ozd.LIZIZ = jSONObjectOptJSONObject.optInt("rtc_vendor");
                    c641780Ozd.LIZJ = Base64.decode(jSONObjectOptJSONObject.optString("rtc_app_sign"), 0);
                    c641780Ozd.LIZLLL = jSONObjectOptJSONObject.optString("rtc_channel_id");
                    c641780Ozd.LJFF = jSONObjectOptJSONObject.optString("rtc_user_id");
                    c641780Ozd.LJIIIIZZ = jSONObjectOptJSONObject.optInt("rtc_user_id_mode");
                    c641780Ozd.LJI = "byte";
                    c641780Ozd.LJ = jSONObjectOptJSONObject.optString("user_id");
                }
                c641780Ozd.LJIIIZ = jSONObject.optString("rtc_business_id");
                LogUtil.i("RTCInfoUtils", "rtcExtInfo:" + str + " sToken:" + c641780Ozd.LIZ + " rtc_vendor" + c641780Ozd.LIZIZ + " rtc_app_sign:" + c641780Ozd.LIZJ + " mChannelId:" + c641780Ozd.LIZLLL + " mUserId" + c641780Ozd.LJFF + " mEnableInteractIdIntMode" + c641780Ozd.LJIIIIZZ + " mTraceId" + c641780Ozd.LJ);
                return c641780Ozd;
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.liv6.ut.RTCInfoUtils", "partcext1i", "org/json/JSONException", ProfileManager.VERSION);
                LogUtil.w("RTCInfoUtils", "parseRTCExtInfo happen exception" + e.getStackTrace().toString());
            }
        }
        return null;
    }
}
