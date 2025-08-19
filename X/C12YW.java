package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12YW, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12YW {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZLLL(AwemeRawAd awemeRawAd) {
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZIZ = "button";
        JSONObject jSONObjectLIZ = c1033110csk.LIZ();
        if (awemeRawAd != null) {
            AdLogService.LJI().onV1AdEvent("background_ad", "replay", jSONObjectLIZ, awemeRawAd);
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("play", awemeRawAd.getPlayTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
    }

    public static JSONObject LIZ(AwemeRawAd awemeRawAd, String str) throws JSONException {
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZJ = false;
        JSONObject jSONObjectLIZ = c1033110csk.LIZ();
        try {
            jSONObjectLIZ.put("refer", "fancy");
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("is_fancy", 1);
            if (!TextUtils.isEmpty(str)) {
                jSONObject.put("type", str);
            }
            jSONObjectLIZ.put("ad_extra_data", jSONObject);
            return jSONObjectLIZ;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.log.fee", "getPlayFunExtJson", "org/json/JSONException", ProfileManager.VERSION);
            return jSONObjectLIZ;
        }
    }

    public static void LJFF(AwemeRawAd awemeRawAd, String str, JSONObject jSONObject) {
        String awesomeSplashId;
        if (awemeRawAd == null) {
            return;
        }
        AwemeSplashInfo splashInfo = awemeRawAd.getSplashInfo();
        if (splashInfo != null && (awesomeSplashId = splashInfo.getAwesomeSplashId()) != null && AwemeRawAdExtensions.LJIIZILJ(awesomeSplashId)) {
            SplashAdServices.getSplashAdService().LJJIIJZLJL().LIZ(awemeRawAd, jSONObject);
        }
        AdLogService.LJI().onV1AdEvent("draw_ad", str, jSONObject, awemeRawAd);
    }

    public static void LJ(AwemeRawAd awemeRawAd, String str, Map map) throws JSONException {
        LinkedHashMap linkedHashMap;
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        LinkedHashMap linkedHashMap2 = null;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap instanceof Map) {
            linkedHashMap2 = linkedHashMap;
        }
        c1033110csk.LJ = linkedHashMap2;
        JSONObject jSONObjectLIZ = c1033110csk.LIZ();
        try {
            jSONObjectLIZ.put("refer", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.log.fee", "lferaadcl", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJFF(awemeRawAd, "click", jSONObjectLIZ);
        if (awemeRawAd != null) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
    }

    public static void LIZIZ(String str, String str2, String str3, String str4) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refer", str3);
            if (str4 != null) {
                jSONObject.put("log_extra", str4);
            }
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.log.fee", "ldetade", "org/json/JSONException", ProfileManager.VERSION);
        }
        AdLogService.LJI().LJFF("draw_ad", str, str2, jSONObject);
    }

    public static void LIZJ(String label, String str, AwemeRawAd awemeRawAd, Map map) throws JSONException {
        LinkedHashMap linkedHashMap;
        Intrinsics.checkNotNullParameter(label, "label");
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZJ = true;
        LinkedHashMap linkedHashMap2 = null;
        if (map != null) {
            linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    linkedHashMap.put(entry.getKey(), entry.getValue());
                }
            }
        } else {
            linkedHashMap = null;
        }
        if (linkedHashMap instanceof Map) {
            linkedHashMap2 = linkedHashMap;
        }
        c1033110csk.LJ = linkedHashMap2;
        JSONObject jSONObjectLIZ = c1033110csk.LIZ();
        try {
            jSONObjectLIZ.put("refer", str);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.log.fee", "lfeacttycl", "org/json/JSONException", ProfileManager.VERSION);
        }
        LJFF(awemeRawAd, label, jSONObjectLIZ);
    }
}
