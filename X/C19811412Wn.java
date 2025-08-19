package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Wn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19811412Wn {
    public static void onV1AdEvent(String str, String str2, JSONObject jSONObject, AwemeRawAd awemeRawAd) {
        String strValueOf;
        long jLongValue;
        JSONObject jSONObject2;
        String str3 = str;
        String pageFrom = awemeRawAd.getPageFrom();
        if (TextUtils.equals(pageFrom, "challenge") || TextUtils.equals(pageFrom, "challenge_fresh")) {
            if (TextUtils.equals(str3, "background_ad")) {
                str3 = "background_ads";
            } else {
                str3 = "topic_ads";
            }
        }
        AwemeSplashInfo splashInfo = awemeRawAd.getSplashInfo();
        if (splashInfo != null && !TextUtils.isEmpty(splashInfo.getAwesomeSplashId()) && splashInfo.getSplashFeedType() == 1) {
            try {
                String strOptString = jSONObject.optString("ad_extra_data");
                if (TextUtils.isEmpty(strOptString)) {
                    jSONObject2 = new JSONObject();
                } else {
                    jSONObject2 = new JSONObject(strOptString);
                }
                jSONObject2.put("anchor_id", awemeRawAd.getSplashInfo().anchorId);
                jSONObject.put("ad_extra_data", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2));
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.com386", "ov1ade", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        Long creativeId = awemeRawAd.getCreativeId();
        if (creativeId == null) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(creativeId);
        }
        Long groupId = awemeRawAd.getGroupId();
        if (groupId == null) {
            jLongValue = 0;
        } else {
            jLongValue = groupId.longValue();
        }
        C12YT.LIZ(str3, str2, strValueOf, null, jLongValue, jSONObject);
    }
}
