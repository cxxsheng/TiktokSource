package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.discover.model.EcomInfo;
import com.ss.android.ugc.aweme.discover.model.SearchAggregateCommodity;
import com.ss.android.ugc.aweme.discover.model.SearchUser;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0YGX, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YGX {
    public static JSONObject LIZ(SearchAggregateCommodity searchAggregateCommodity, String str, Boolean bool) throws JSONException {
        SearchUser searchUser;
        String groupId;
        String shopId;
        String str2;
        AwemeRawAd awemeRawAdLIZIZ;
        String creativeIdStr;
        AwemeRawAd awemeRawAdLIZIZ2;
        EcomInfo eComInfo;
        Aweme aweme;
        AwemeRawAd awemeRawAdLIZIZ3;
        Intrinsics.checkNotNullParameter(searchAggregateCommodity, "searchAggregateCommodity");
        JSONObject jSONObject = new JSONObject();
        try {
            List<SearchUser> users = searchAggregateCommodity.getUsers();
            AwemeRawAd awemeRawAdLIZIZ4 = null;
            if (users != null) {
                searchUser = (SearchUser) CollectionsKt___CollectionsKt.getOrNull(users, 0);
            } else {
                searchUser = null;
            }
            String str3 = "";
            if (searchUser == null) {
                groupId = "";
                shopId = "";
            } else {
                Aweme aweme2 = searchAggregateCommodity.getAweme();
                if (aweme2 != null) {
                    awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(aweme2);
                } else {
                    awemeRawAdLIZIZ2 = null;
                }
                if (awemeRawAdLIZIZ2 == null ? (eComInfo = searchUser.getEComInfo()) == null || (shopId = eComInfo.getShopId()) == null : (aweme = searchAggregateCommodity.getAweme()) == null || (awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(aweme)) == null || (shopId = awemeRawAdLIZIZ3.getCreativeIdStr()) == null) {
                    shopId = "";
                }
                Aweme liveInfo = searchUser.getLiveInfo();
                if (liveInfo == null || (groupId = liveInfo.getGroupId()) == null) {
                    groupId = "";
                }
            }
            jSONObject.put("search_id", str);
            jSONObject.put("search_result_id", shopId);
            jSONObject.put("list_item_id", groupId);
            jSONObject.put("pipeline_version", ProfileManager.VERSION);
            Aweme aweme3 = searchAggregateCommodity.getAweme();
            if (aweme3 != null) {
                awemeRawAdLIZIZ4 = AwemeRawAdExtensions.LIZIZ(aweme3);
            }
            if (awemeRawAdLIZIZ4 != null) {
                if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
                    str2 = "search_order_center_tab_shop";
                } else {
                    str2 = "ecom_search_except_search_order_center_shop";
                }
                jSONObject.put("search_enter_from_merge", str2);
                Aweme aweme4 = searchAggregateCommodity.getAweme();
                if (aweme4 != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme4)) != null && (creativeIdStr = awemeRawAdLIZIZ.getCreativeIdStr()) != null) {
                    str3 = creativeIdStr;
                }
                jSONObject.put("value", str3);
                jSONObject.put("is_ad", "true");
                return jSONObject;
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.com5.hol.opt.us.sho1.sho96", "buseap", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return jSONObject;
    }
}
