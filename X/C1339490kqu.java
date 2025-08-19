package X;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.feed.FeedRawAdLogServiceImpl;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0kqu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1339490kqu {
    public static final /* synthetic */ int LIZ = 0;

    static {
        new C1339490kqu();
    }

    @JvmStatic
    public static final long LIZIZ(Aweme aweme) {
        AwemeRawAd awemeRawAdLIZIZ;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        if (!aweme.isAd() || (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) == null) {
            return 0L;
        }
        return FeedRawAdLogServiceImpl.LJLLI().LJLL(awemeRawAdLIZIZ);
    }

    @JvmStatic
    public static final JSONObject LIZ(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            FeedRawAdLogServiceImpl.LJLLI().LJJI(context, str, jSONObject);
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.int36", "gext1j", "org/json/JSONException", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
            return jSONObject;
        }
    }

    @JvmStatic
    public static final JSONObject LIZJ(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = (JSONObject) jSONObject.opt("ad_extra_data");
        if (jSONObject2 == null) {
            jSONObject2 = new JSONObject();
        }
        if (str != null) {
            try {
                if (str.length() != 0) {
                    jSONObject2.put("poi_ad_list", str);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.log.int36", "gpoiext1j", "org/json/JSONException", ProfileManager.VERSION);
                CrashlyticsWrapper.catchException(e);
                return jSONObject;
            }
        }
        jSONObject.put("ad_extra_data", jSONObject2);
        return jSONObject;
    }

    @JvmStatic
    public static final void LIZLLL(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
        String str4 = "draw_ad";
        if (TextUtils.equals(str2, "challenge") || TextUtils.equals(str2, "challenge_fresh")) {
            if (TextUtils.equals("draw_ad", "background_ad")) {
                str4 = "background_ads";
            } else {
                str4 = "topic_ads";
            }
        }
        FeedRawAdLogServiceImpl.LJLLI().onV1AdEvent(context, str4, str, jSONObject, str3, Long.valueOf(j));
    }
}
