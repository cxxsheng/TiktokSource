package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.ad.search.experiment.AdSearchXScreenEnterIMAddQuery;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.im.service.model.SearchAdQuestion;
import com.ss.android.ugc.aweme.utils.JsonParseUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import org.json.JSONObject;

/* renamed from: X.116R, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C116R {
    public static SearchAdQuestion LIZ(AwemeRawAd awemeRawAd) {
        String queryParameter;
        String strOptString;
        if (((Boolean) AdSearchXScreenEnterIMAddQuery.LIZ.getValue()).booleanValue() && awemeRawAd != null && awemeRawAd.getOpenUrl() != null) {
            try {
                Uri uri = Uri.parse(awemeRawAd.getOpenUrl());
                if (uri == null || (queryParameter = uri.getQueryParameter(MiPushMessage.KEY_EXTRA)) == null || queryParameter.length() == 0 || (strOptString = new JSONObject(queryParameter).optString("search_ad_question")) == null || strOptString.length() == 0) {
                    return null;
                }
                return (SearchAdQuestion) JsonParseUtils.LIZJ(strOptString, SearchAdQuestion.class);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com1.ut.SearchAdQueryUtils", "getSearchAdQuestion", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
