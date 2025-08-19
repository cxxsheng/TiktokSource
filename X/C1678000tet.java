package X;

import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.detail.extensions.data.AwemeIdDataExtension;
import com.ss.android.ugc.aweme.detail.param.DetailFeedParam;
import com.ss.android.ugc.aweme.familiar.friends_story.detail.StoryFlowDetailFeedUIExtension;

/* renamed from: X.0tet, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1678000tet {
    public static final /* synthetic */ int LIZ = 0;

    public static SmartRoute LIZIZ(C1678020tev c1678020tev) {
        DetailFeedParam detailFeedParam = new DetailFeedParam();
        LIZ(c1678020tev.LIZLLL, detailFeedParam);
        detailFeedParam.setIds(c1678020tev.LIZIZ);
        detailFeedParam.setAid(c1678020tev.LIZIZ);
        DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(c1678020tev.LIZ);
        detailFeedRouterBuildRoute.feedParam(detailFeedParam);
        detailFeedRouterBuildRoute.uiExtension(StoryFlowDetailFeedUIExtension.class);
        detailFeedRouterBuildRoute.dataExtension(AwemeIdDataExtension.class, null);
        detailFeedRouterBuildRoute.withParam("ids", c1678020tev.LIZIZ);
        detailFeedRouterBuildRoute.withParam("id", c1678020tev.LIZIZ);
        if (c1678020tev.LIZJ) {
            detailFeedRouterBuildRoute.withParam("back_to", "familiar");
        }
        detailFeedRouterBuildRoute.withParam("extra_story_flow_modify_comment_hint", C19452010wl.LIZIZ.LJ().LJI());
        return detailFeedRouterBuildRoute;
    }

    public static void LIZ(C1678030tew c1678030tew, DetailFeedParam detailFeedParam) {
        String str;
        String str2;
        String str3;
        String str4 = "";
        if (c1678030tew == null || (str = c1678030tew.LIZ) == null) {
            str = "";
        }
        detailFeedParam.setEventType(str);
        if (c1678030tew == null || (str2 = c1678030tew.LIZIZ) == null) {
            str2 = "";
        }
        detailFeedParam.setEnterFrom(str2);
        if (c1678030tew != null && (str3 = c1678030tew.LIZJ) != null) {
            str4 = str3;
        }
        detailFeedParam.setPreviousPage(str4);
    }
}
