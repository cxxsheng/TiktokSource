package X;

import com.bytedance.router.SmartRoute;
import com.ss.android.ugc.aweme.article.ArticleDetailParams;
import com.ss.android.ugc.aweme.detail.arch.EzSingletonManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0drM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070690drM {
    public final SmartRoute LIZ;

    public C1070690drM(SmartRoute route) {
        Intrinsics.checkNotNullParameter(route, "route");
        this.LIZ = route;
    }

    public final void LIZ(ArticleDetailParams articleDetailParams) {
        Intrinsics.checkNotNullParameter(articleDetailParams, "articleDetailParams");
        this.LIZ.withParam("ARTICLE_DETAIL_PARAMS", articleDetailParams);
    }

    public final void LIZIZ(Aweme aweme) {
        if (aweme != null) {
            SmartRoute smartRoute = this.LIZ;
            Intrinsics.checkNotNullParameter(smartRoute, "<this>");
            String strValueOf = String.valueOf(smartRoute.hashCode());
            EzSingletonManager.INSTANCE.getClass();
            EzSingletonManager.LIZIZ(strValueOf, aweme);
            smartRoute.withParam("EZ_SINGLETON_PAGE_KEY", strValueOf);
        }
    }
}
