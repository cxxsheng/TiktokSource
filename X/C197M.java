package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.log.AdLogService;
import com.ss.android.ugc.aweme.commercialize.log.IAdLogService;
import com.ss.android.ugc.aweme.commercialize.service.ISendTrackService;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import java.util.HashMap;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.197M, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C197M {
    public static void LIZIZ(Aweme aweme) {
        LIZJ(null, String.valueOf(aweme.authorUserId), null, AwemeRawAdExtensions.LIZIZ(aweme));
    }

    public static void LJI(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return;
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZJ = false;
        iAdLogServiceLJI.onV1AdEvent("comment_end_ad", "click_message", c1033110csk.LIZ(), awemeRawAd);
    }

    public static void LJII(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return;
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZJ = false;
        iAdLogServiceLJI.onV1AdEvent("comment_end_ad", "click_message", c1033110csk.LIZ(), awemeRawAd);
    }

    public static void LJIIIIZZ(AwemeRawAd awemeRawAd) {
        if (awemeRawAd == null) {
            return;
        }
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZJ = false;
        iAdLogServiceLJI.onV1AdEvent("comment_end_ad", "click_message", c1033110csk.LIZ(), awemeRawAd);
    }

    public static void LIZ(AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZLLL = jSONObject;
        LJIIJJI(awemeRawAd, "ad_click", c1033110csk.LIZ());
    }

    public static void LIZLLL(AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZLLL = jSONObject;
        LJIIJJI(awemeRawAd, "click_source", c1033110csk.LIZ());
    }

    public static void LJ(AwemeRawAd awemeRawAd, JSONObject jSONObject) {
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZLLL = jSONObject;
        LJIIJJI(awemeRawAd, "close", c1033110csk.LIZ());
    }

    public static void LJIIJJI(AwemeRawAd awemeRawAd, String str, JSONObject jSONObject) {
        if (awemeRawAd == null) {
            return;
        }
        AdLogService.LJI().onV1AdEvent("comment_end_ad", str, jSONObject, awemeRawAd);
    }

    public static void LJIIL(AwemeRawAd awemeRawAd, String str, JSONObject jSONObject) {
        if (awemeRawAd == null) {
            return;
        }
        AdLogService.LJI().onV1AdEvent("comment_first_ad", str, jSONObject, awemeRawAd);
    }

    public static void LJIIJ(String str, String str2, String str3) throws JSONException {
        IAdLogService iAdLogServiceLJI = AdLogService.LJI();
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("refer", "comment_sign");
            jSONObject.put("log_extra", str3);
            jSONObject.put("is_ad_event", ProfileManager.VERSION);
            C21403418ij.LIZLLL(str2, jSONObject);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.log.com65", "gseaext1j", "org/json/JSONException", ProfileManager.VERSION);
        }
        iAdLogServiceLJI.LJFF("result_ad", str, str2, jSONObject);
    }

    public static void LJIIIZ(AwemeRawAd awemeRawAd, String str, String str2, String str3) {
        AwemeSplashInfo splashInfo;
        HashMap map = new HashMap();
        map.put("refer", str2);
        HashMap map2 = new HashMap();
        if (awemeRawAd != null && (splashInfo = awemeRawAd.getSplashInfo()) != null && !TextUtils.isEmpty(splashInfo.getAwesomeSplashId()) && splashInfo.getSplashFeedType() == 1) {
            map2.put("anchor_id", str3);
        }
        SplashAdServices.getSplashAdService().LJJIIZ(awemeRawAd, str, "topview_splash_click", map, map2);
    }

    public static void LIZJ(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZLLL = jSONObject;
        c1033110csk.LIZJ = true;
        JSONObject jSONObjectLIZ = c1033110csk.LIZ();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObjectLIZ.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.log.com65", "lfecom1endwref4", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (awemeRawAd != null && !TextUtils.isEmpty(awemeRawAd.getCreativeIdStr())) {
            C21403418ij.LIZLLL(awemeRawAd.getCreativeIdStr(), jSONObjectLIZ);
        }
        LJIIJJI(awemeRawAd, "click", jSONObjectLIZ);
        if (awemeRawAd != null && C1066270dkE.LIZ != null) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
        LJIIIZ(awemeRawAd, "comment_end_ad", str, str2);
    }

    public static void LJFF(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        JSONObject jSONObject2;
        C1033110csk c1033110csk = new C1033110csk();
        c1033110csk.LIZ = awemeRawAd;
        c1033110csk.LIZLLL = jSONObject;
        c1033110csk.LIZJ = true;
        JSONObject jSONObjectLIZ = c1033110csk.LIZ();
        if (!TextUtils.isEmpty(str)) {
            try {
                jSONObjectLIZ.put("refer", str);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ad.com4.log.com65", "lfecom1firwref4", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        if (!TextUtils.isEmpty(awemeRawAd.getCreativeIdStr())) {
            C21403418ij.LIZLLL(awemeRawAd.getCreativeIdStr(), jSONObjectLIZ);
        }
        if (awemeRawAd.getMicroAppId() != null && !TextUtils.isEmpty(awemeRawAd.getMicroAppId())) {
            try {
                String strOptString = jSONObjectLIZ.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject2 = new JSONObject();
                } else {
                    jSONObject2 = new JSONObject(strOptString);
                }
                jSONObject2.put("mp_id", awemeRawAd.getMicroAppId());
                jSONObjectLIZ.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } catch (JSONException e2) {
                CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.ad.com4.log.com65", "lfecom1firwref4", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
        LJIIL(awemeRawAd, "click", jSONObjectLIZ);
        if (C1066270dkE.LIZ != null) {
            ISendTrackService.LIZ.getClass();
            C930390aD4.LIZ().LIZ("click", awemeRawAd.getClickTrackUrlList(), awemeRawAd.getCreativeId(), awemeRawAd.getLogExtra());
        }
        LJIIIZ(awemeRawAd, "comment_first_ad", str, str2);
    }
}
