package X;

import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.DetailFeedManager;
import com.ss.android.ugc.aweme.aspect.utils.NoDoubleClickUtils;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.bl.VideoPreLoadHelper;
import com.ss.android.ugc.aweme.feed.experiment.ClickVideoPreOptExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.play.EventTrackingUtils;
import com.ss.android.ugc.aweme.search.ecommerce.api.EcommerceService;
import com.ss.android.ugc.aweme.search.mob.ISearchCommonMobParamProvider;
import com.ss.android.ugc.aweme.search.mob.SearchCommonMobParam;
import com.ss.android.ugc.aweme.search.utils.SearchRouter;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0YAC, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YAC {
    @JvmStatic
    public static void LIZ(View view, Aweme aweme, String label, FragmentActivity activity, AbstractC1023460cdB baseListModel, int i, int i2, String keyword, String searchId, String enterFrom) {
        String str;
        SearchCommonMobParam searchCommonMobParamLIZ;
        SearchCommonMobParam searchCommonMobParamLIZ2;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(label, "label");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(baseListModel, "baseListModel");
        Intrinsics.checkNotNullParameter(keyword, "keyword");
        Intrinsics.checkNotNullParameter(searchId, "searchId");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (NoDoubleClickUtils.isDoubleClick(view)) {
            return;
        }
        C562600LvD.LIZ = baseListModel;
        if (C554210Lhg.LIZ) {
            DetailFeedManager.LIZJ(activity);
        }
        C20123413hl.LJ(label);
        Bundle bundle = new Bundle();
        bundle.putString("id", aweme.getAid());
        bundle.putString("refer", label);
        bundle.putString("video_from", "from_search");
        bundle.putInt("profile_enterprise_type", i);
        bundle.putInt("page_type", i2);
        bundle.putString("search_keyword", keyword);
        bundle.putString("search_id", searchId);
        String str2 = null;
        Map<String, String> mapLJ = C0YR2.LJ(aweme, "feed_enter", enterFrom, null);
        Intrinsics.checkNotNull(mapLJ, "null cannot be cast to non-null type java.util.HashMap<kotlin.String, kotlin.String>");
        HashMap map = (HashMap) mapLJ;
        C1178580gfN c1178580gfN = C1178580gfN.LIZ;
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ = c1178580gfN.LIZ();
        if (iSearchCommonMobParamProviderLIZ == null || (searchCommonMobParamLIZ2 = iSearchCommonMobParamProviderLIZ.LIZ()) == null || (str = searchCommonMobParamLIZ2.LIZ) == null) {
            str = "";
        }
        map.put("search_id", str);
        map.put("enter_from", "search_result");
        map.put("pipeline_version", ProfileManager.VERSION);
        bundle.putString("search_params", GsonUtil.toJson(map));
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("search_result_id", "aweme_id");
        bundle.putString("search_track_map", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        bundle.putInt("enter_from_hash_code", activity.hashCode());
        BtmSDK btmSDK = BtmSDK.INSTANCE;
        PageFinder pageFinderVia = PageFinder.via(view);
        Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
        bundle.putString("source_btm_token", btmSDK.createJumpSourceBtmToken("a1128.b0534.c451763.d0", pageFinderVia, null));
        bundle.putString("previous_page", label);
        C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
        Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
        if (C176400fH.LIZ && ComplianceServiceProvider.businessService().isGuestMode()) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, "//DetailBasicFunc");
            smartRouteBuildRoute.withParam(bundle);
            smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            smartRouteBuildRoute.open();
        } else {
            SearchRouter.LIZ.getClass();
            C0YXW c0yxw = new C0YXW(activity, "//aweme/detail", "video_page");
            c0yxw.LIZIZ(bundle);
            c0yxw.LIZLLL.withBundleAnimation(c1eaqLIZ.toBundle());
            c0yxw.LIZ();
        }
        if (!ClickVideoPreOptExperiment.LIZIZ(label)) {
            VideoPreLoadHelper.LIZ(aweme);
        } else {
            C20073913Zm.LIZLLL(aweme, label, null);
        }
        C19893212lj.LJI(label);
        ISearchCommonMobParamProvider iSearchCommonMobParamProviderLIZ2 = c1178580gfN.LIZ();
        if (iSearchCommonMobParamProviderLIZ2 != null && (searchCommonMobParamLIZ = iSearchCommonMobParamProviderLIZ2.LIZ()) != null) {
            str2 = searchCommonMobParamLIZ.LIZIZ;
        }
        int i3 = aweme.awemePosition;
        EcommerceService.LIZ.getClass();
        C0YSV.LJII(new C0YSW(i3, 0L, view, aweme, "search_result", str2, C895310Yxa.LIZ().LJIILIIL(aweme), "", searchId, EventTrackingUtils.getBtmMobParam("c451763.d0", view)));
    }
}
