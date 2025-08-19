package X;

import X.C09BK;
import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.09BK, reason: invalid class name */
/* loaded from: classes45.dex */
public abstract class C09BK<T extends C09BK<T>> {
    public final SmartRoute LIZ;

    public C09BK(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        this.LIZ = smartRouteBuildRoute;
    }

    public final void LIZ(Object obj, String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        if (obj instanceof Integer) {
            this.LIZ.withParam(key, ((Number) obj).intValue());
        } else if (obj instanceof Long) {
            this.LIZ.withParam(key, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            this.LIZ.withParam(key, (String) obj);
        } else if (obj instanceof Boolean) {
            this.LIZ.withParam(key, ((Boolean) obj).booleanValue());
        }
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.feed.plato.business.contentconsumption.desclayermaskv2.utils.GenericRouter");
    }
}
