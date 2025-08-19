package X;

import android.content.Context;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.detail.arch.DetailFeedRouter;
import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.aweme.socialnotice.detail.NoticeDetailDataExtension;
import com.ss.android.ugc.aweme.socialnotice.expriment.SocialNoticeDetailUseCustomRoute;
import com.ss.android.ugc.aweme.utils.SocialLog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1Ck9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243141Ck9 {
    public static final void LIZIZ(String str) {
        if (str == null) {
            return;
        }
        SocialLog.LIZ.LIZLLL("UnreadClear", str);
    }

    public static final SmartRoute LIZ(String str, Context context, BaseNotice baseNotice) {
        String nid;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (context == null) {
            context = AppContextManager.INSTANCE.getApplicationContext();
        }
        if (((Boolean) SocialNoticeDetailUseCustomRoute.LIZ.getValue()).booleanValue()) {
            Long l = null;
            if (StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "/aweme/detail", false, 2, (Object) null)) {
                SocialLog socialLog = SocialLog.LIZ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("use detail router, schema ");
                sb.append(str);
                socialLog.LIZLLL("Social_Notice", StringBuilderCache.release(sb));
                DetailFeedRouter detailFeedRouterBuildRoute = DetailFeedRouter.Companion.buildRoute(context);
                detailFeedRouterBuildRoute.dataExtension(NoticeDetailDataExtension.class, null);
                detailFeedRouterBuildRoute.withUrl(str);
                if (baseNotice != null) {
                    nid = baseNotice.getNid();
                } else {
                    nid = null;
                }
                detailFeedRouterBuildRoute.withParam("notice_id", nid);
                if (baseNotice != null) {
                    l = baseNotice.interactiveBizId;
                }
                detailFeedRouterBuildRoute.withParam("notice_biz_id", l);
                Intrinsics.checkNotNull(detailFeedRouterBuildRoute);
                return detailFeedRouterBuildRoute;
            }
        }
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        Intrinsics.checkNotNull(smartRouteBuildRoute);
        return smartRouteBuildRoute;
    }
}
