package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.ad.adtracker.model.C2STrackEvent;
import com.bytedance.android.ad.sdk.api.IAdEventDepend;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collection;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GOe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2335691GOe {
    public static void onEventExpired(C2STrackEvent c2STrackEvent) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("track_url_list", new JSONArray((Collection) c2STrackEvent.LJFF)).put("is_retry", c2STrackEvent.LJIIIZ);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.uti.EventV3Util", "onEventExpired", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        LIZ("track_url_expired", c2STrackEvent, jSONObject);
    }

    public static void LIZIZ(String str, Object obj, JSONObject jSONObject) {
        if (jSONObject.has(str)) {
            return;
        }
        try {
            jSONObject.putOpt(str, obj);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.uti.EventV3Util", "puifabs2", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LIZ(String str, C2STrackEvent c2STrackEvent, JSONObject jSONObject) {
        JSONObject jSONObject2;
        Object objOpt;
        LIZIZ("track_url_list", "", jSONObject);
        LIZIZ("track_status", -1, jSONObject);
        LIZIZ("ts", Long.valueOf(c2STrackEvent.LJIIIIZZ), jSONObject);
        LIZIZ("local_time_ms", String.valueOf(System.currentTimeMillis()), jSONObject);
        LIZIZ("is_retry", 0, jSONObject);
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject("ad_extra_data");
        if (jSONObjectOptJSONObject == null) {
            jSONObjectOptJSONObject = new JSONObject();
        }
        try {
            jSONObjectOptJSONObject.put("expire_seconds", c2STrackEvent.LJIILJJIL).put("is_c2s_sdk", 1);
            jSONObject.put("ad_extra_data", jSONObjectOptJSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ad.adtracker.uti.EventV3Util", "onC2SLogEvent", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        IAdEventDepend iAdEventDepend = (IAdEventDepend) C21377018eT.a.getService(IAdEventDepend.class);
        if (iAdEventDepend != null) {
            System.currentTimeMillis();
            Object obj = c2STrackEvent.LJIIJ;
            long j = c2STrackEvent.LIZJ;
            Object obj2 = c2STrackEvent.LJI;
            try {
                LIZIZ("ts", Long.valueOf(c2STrackEvent.LJIIIIZZ), jSONObject);
                jSONObject.put("tag", "track_ad").put("value", j).put("track_label", obj).put("log_extra", obj2).put("category", "umeng").put("is_ad_event", ProfileManager.VERSION).put("ad_event_type", "monitor");
                AbstractC2335701GOf abstractC2335701GOf = C2335721GOh.LJIIJJI().LJI;
                if (abstractC2335701GOf != null) {
                    jSONObject.put("user_agent", C0H87.LIZ(abstractC2335701GOf.LIZ()));
                }
                if (!jSONObject.has("ad_extra_data") || (jSONObject2 = jSONObject.optJSONObject("ad_extra_data")) == null) {
                    jSONObject2 = new JSONObject();
                }
                JSONObject jSONObject3 = c2STrackEvent.LJII;
                if (jSONObject3 != null) {
                    Iterator<String> itKeys = jSONObject3.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        if (!TextUtils.isEmpty(next) && (objOpt = jSONObject3.opt(next)) != null) {
                            LIZIZ(next, objOpt, jSONObject2);
                        }
                    }
                }
                if (!c2STrackEvent.LIZLLL) {
                    long j2 = c2STrackEvent.LJ;
                    if (j2 > 0) {
                        jSONObject2.put("non_std_ad_id", j2);
                    }
                }
                jSONObject2.put("sdk_name", "tracker_ad");
                jSONObject2.put("sdk_version", "1.7.3-rc.6");
                jSONObject.put("ad_extra_data", jSONObject2);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.adtracker.uti.EventV3Util", "onLogEvent", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            iAdEventDepend.onEventV3(str, jSONObject);
        }
    }
}
