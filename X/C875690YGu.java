package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.commercialize.model.AdEventData;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YGu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C875690YGu {
    public static JSONObject LIZ(SearchAggregateCommodity searchAggregateCommodity) {
        String creativeIdStr;
        String creativeIdStr2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pipeline_version", ProfileManager.VERSION);
            AwemeRawAd awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
            String str = "";
            if (awemeRawAd == null || (creativeIdStr = awemeRawAd.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            jSONObject.put("search_result_id", creativeIdStr);
            AwemeRawAd awemeRawAd2 = searchAggregateCommodity.getAwemeRawAd();
            if (awemeRawAd2 != null && (creativeIdStr2 = awemeRawAd2.getCreativeIdStr()) != null) {
                str = creativeIdStr2;
            }
            jSONObject.put("value", str);
            jSONObject.put("is_ad", "true");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.jum1", "buadgra6seap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static JSONObject LIZIZ(SearchAggregateCommodity searchAggregateCommodity) {
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr2;
        AwemeRawAd awemeRawAdLIZIZ2;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("pipeline_version", ProfileManager.VERSION);
            Aweme aweme = searchAggregateCommodity.getAweme();
            String str = "";
            if (aweme == null || (awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (creativeIdStr = awemeRawAdLIZIZ2.getCreativeIdStr()) == null) {
                creativeIdStr = "";
            }
            jSONObject.put("search_result_id", creativeIdStr);
            Aweme aweme2 = searchAggregateCommodity.getAweme();
            if (aweme2 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme2)) != null && (creativeIdStr2 = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                str = creativeIdStr2;
            }
            jSONObject.put("value", str);
            jSONObject.put("is_ad", "true");
            return jSONObject;
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.jum1", "buadviorlivseap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return jSONObject;
        }
    }

    public static JSONObject LIZJ(SearchAggregateCommodity searchAggregateCommodity, String str) {
        boolean z;
        String enterFrom;
        SearchUser searchUser;
        Object obj;
        String str2;
        String uid;
        EcomInfo eComInfo;
        Map<String, Object> extra;
        Object obj2;
        Double d;
        String groupId;
        Aweme liveInfo;
        Object obj3;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        JSONObject jSONObject = new JSONObject();
        try {
            List<SearchUser> users = searchAggregateCommodity.getUsers();
            z = false;
            enterFrom = null;
            if (users != null) {
                searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0);
            } else {
                searchUser = null;
            }
            Map<String, Object> logInfo = searchAggregateCommodity.getLogInfo();
            if (logInfo != null) {
                obj = logInfo.get("search_result_id");
            } else {
                obj = null;
            }
            if (obj != null) {
                z = true;
            }
            str2 = "";
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.jum1", "buseap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        if (z) {
            Map<String, Object> logInfo2 = searchAggregateCommodity.getLogInfo();
            if (logInfo2 != null) {
                obj3 = logInfo2.get("search_result_id");
            } else {
                obj3 = null;
            }
            uid = String.valueOf(obj3);
        } else {
            uid = searchAggregateCommodity.getDocType() == 290 ? "" : "";
            return jSONObject;
        }
        if (searchUser == null || (eComInfo = searchUser.getEComInfo()) == null || (extra = eComInfo.getExtra()) == null) {
            obj2 = null;
        } else {
            obj2 = extra.get("is_search_supermarket");
        }
        if (obj2 instanceof Double) {
            d = (Double) obj2;
        } else {
            d = null;
        }
        if (d != null) {
            jSONObject.put("is_search_supermarket", (int) d.doubleValue());
        }
        if (searchUser == null || (liveInfo = searchUser.getLiveInfo()) == null || (groupId = liveInfo.getGroupId()) == null) {
            groupId = "";
        }
        jSONObject.put("search_id", str);
        jSONObject.put("search_result_id", uid);
        jSONObject.put("list_item_id", groupId);
        jSONObject.put("pipeline_version", ProfileManager.VERSION);
        AwemeRawAd awemeRawAd = searchAggregateCommodity.getAwemeRawAd();
        if (awemeRawAd != null) {
            jSONObject.put("search_result_id", awemeRawAd.getCreativeIdStr());
            AdEventData adEventData = awemeRawAd.getAdEventData();
            if (adEventData != null) {
                enterFrom = adEventData.getEnterFrom();
            }
            jSONObject.put("search_enter_from_merge", enterFrom);
            String creativeIdStr = awemeRawAd.getCreativeIdStr();
            if (creativeIdStr != null) {
                str2 = creativeIdStr;
            }
            jSONObject.put("value", str2);
            jSONObject.put("is_ad", "true");
            return jSONObject;
        }
        return jSONObject;
    }
}
