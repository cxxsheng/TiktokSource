package X;

import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import kotlin.jvm.JvmStatic;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0all, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C951900all {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZ(Aweme aweme, Integer num, String str, boolean z) throws JSONException {
        String creativeIdStr;
        int i = 1;
        if (aweme != null && aweme.isAd()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorMsg", str);
            jSONObject.put("errorCode", num);
            AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme);
            if (awemeRawAdLIZIZ != null) {
                creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr();
            } else {
                creativeIdStr = null;
            }
            jSONObject.put("creativeId", creativeIdStr);
            jSONObject.put("groupId", aweme.getAid());
            if (z) {
                i = 0;
            }
            TerminalMonitor.monitorStatusRate("aweme_ad_awesome_splash_download", i, jSONObject);
        }
    }
}
