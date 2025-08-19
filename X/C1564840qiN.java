package X;

import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAdExtensions;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;

/* renamed from: X.0qiN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564840qiN extends AbsAdRouterHandler {
    @Override // com.ss.android.ugc.aweme.commercialize.utils.adrouter.handler.AbsAdRouterHandler
    public final String LJI() {
        return AbsAdRouterHandler.LJJLIIIIJ;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean canHandle() {
        AwemeRawAd awemeRawAdLIZIZ;
        Integer numValueOf;
        Aweme aweme = this.LIZIZ.LIZ.LIZ;
        if (aweme != null && (awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(aweme)) != null && (numValueOf = Integer.valueOf(awemeRawAdLIZIZ.getCloudGameScene())) != null && numValueOf.intValue() == 2) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1557670qWo
    public final boolean LIZ() {
        String cloudGameOpenUrl;
        String logExtra;
        UrlModel clickTrackUrlList;
        List<String> urlList;
        String json;
        AwemeRawAd awemeRawAdLIZIZ = AwemeRawAdExtensions.LIZIZ(this.LIZIZ.LIZ.LIZ);
        if (awemeRawAdLIZIZ != null) {
            cloudGameOpenUrl = awemeRawAdLIZIZ.getCloudGameOpenUrl();
        } else {
            cloudGameOpenUrl = null;
        }
        AwemeRawAd awemeRawAdLIZIZ2 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ.LIZ.LIZ);
        String str = "";
        if (awemeRawAdLIZIZ2 == null || (logExtra = awemeRawAdLIZIZ2.getLogExtra()) == null) {
            logExtra = "";
        }
        AwemeRawAd awemeRawAdLIZIZ3 = AwemeRawAdExtensions.LIZIZ(this.LIZIZ.LIZ.LIZ);
        if (awemeRawAdLIZIZ3 != null && (clickTrackUrlList = awemeRawAdLIZIZ3.getClickTrackUrlList()) != null && (urlList = clickTrackUrlList.getUrlList()) != null && (json = GsonUtil.toJson(urlList)) != null) {
            str = json;
        }
        if (StringExtKt.isNotNullOrEmpty(cloudGameOpenUrl)) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(LJFF(), String.valueOf(cloudGameOpenUrl));
            smartRouteBuildRoute.withParam("ad_log_extra", logExtra);
            smartRouteBuildRoute.withParam("ad_click_track_url_list", str);
            smartRouteBuildRoute.open();
            return true;
        }
        return false;
    }
}
