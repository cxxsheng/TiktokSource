package X;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.business.base.IBusinessToolsService;
import com.bytedance.business.base.jira.IGoToFeedbackListener;
import com.bytedance.business.base.jira.IOnGetMoreParamsListener;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.app.api.Api;
import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0qB2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1544170qB2 {
    public static IBusinessToolsService LIZ;
    public static final C1094850eUK LIZIZ = new IOnGetMoreParamsListener() { // from class: X.0eUK
        @Override // com.bytedance.business.base.jira.IOnGetMoreParamsListener
        public final List getMoreJIRAParams() {
            return new ArrayList();
        }
    };
    public static final C818590Vx8 LIZJ = new IGoToFeedbackListener() { // from class: X.0Vx8
        @Override // com.bytedance.business.base.jira.IGoToFeedbackListener
        public final void gotoFeedback(Context context, String str) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(Api.LIZIZ);
            sb.append("/falcon/douyin_falcon/faq_beta_version/");
            C1440650nU4 c1440650nU4 = new C1440650nU4(StringBuilderCache.release(sb));
            c1440650nU4.LIZLLL("enter_from", "settings");
            c1440650nU4.LIZLLL("imgUrl", str);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview");
            smartRouteBuildRoute.withParam("url", Uri.parse(c1440650nU4.LJ()));
            smartRouteBuildRoute.withParam("hide_nav_bar", true);
            smartRouteBuildRoute.open();
        }
    };

    public static boolean LIZJ() {
        IBusinessToolsService iBusinessToolsServiceLIZ = LIZ();
        if (LIZIZ() && iBusinessToolsServiceLIZ != null) {
            return true;
        }
        return false;
    }

    public static boolean LIZIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        if (!TextUtils.equals(appContextManager.getChannel(), "business") && !TextUtils.equals(appContextManager.getChannel(), "release_outer_test")) {
            return false;
        }
        return true;
    }

    public static IBusinessToolsService LIZ() {
        if (LIZ == null) {
            try {
                LIZ = (IBusinessToolsService) ServiceManager.get().getService(IBusinessToolsService.class);
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.uti.bus14", "g", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                LIZ = null;
            }
        }
        return LIZ;
    }
}
