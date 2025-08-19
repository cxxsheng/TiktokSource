package X;

import Y.AObjectS26S1000000_19;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0cc9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1022820cc9 {
    public static String LIZ;

    public static void LIZIZ(String str) {
        C997103oM.LIZ.LIZLLL(str, false);
        AwemePaasTargetUtilsKt.call(new AObjectS26S1000000_19(str, 1));
    }

    public static void LIZJ(String str) {
        C997103oM.LIZ.LJI(str, false);
        AwemePaasTargetUtilsKt.call(new AObjectS26S1000000_19(str, 0));
    }

    public static void LIZ(String str, Object obj) {
        C997103oM.LIZ.LIZIZ(str, obj);
        if (obj != null) {
            C789040UqZ.LJ.put(str, obj);
        }
    }

    public static void LJ(int i, int i2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("type", i);
            jSONObject.put("is_retreive_scrollin3s", i2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("toast_video_show", jSONObject, "com.ss.android.ugc.aweme.feed.cache.FeedLogger", "com.ss.android.ugc.aweme.feed.cache.FeedLogger", "reportReviseSkip", "(II)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.fee58", "rrev3sk", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }

    public static void LIZLLL(int i, int i2, String str, String str2) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("action", i2);
            jSONObject.put("type", i);
            jSONObject.put("msg", LIZ);
            jSONObject.put("video_id", str);
            jSONObject.put("item_id", str2);
            TrackerAttributionWrapper.appLogNewUtilsOnEventV3("first_cache_action_result", jSONObject, "com.ss.android.ugc.aweme.feed.cache.FeedLogger", "com.ss.android.ugc.aweme.feed.cache.FeedLogger", "reportFeedCacheRevise", "(IILjava/lang/String;Ljava/lang/String;)V", ProfileManager.VERSION);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.f.ca.fee58", "rfecarev3", "org/json/JSONException", ProfileManager.VERSION);
            throw new RuntimeException(e);
        }
    }
}
