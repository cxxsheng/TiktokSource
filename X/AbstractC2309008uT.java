package X;

import X.AbstractC2309008uT;
import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public abstract class AbstractC2309008uT<T extends AbstractC2309008uT<T>> {
    public final SmartRoute LIZ;

    public AbstractC2309008uT(Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
        Intrinsics.checkNotNullExpressionValue(smartRouteBuildRoute, "buildRoute(...)");
        this.LIZ = smartRouteBuildRoute;
    }

    public final void LIZIZ(Object obj, String key) {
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
        Intrinsics.checkNotNull(this, "null cannot be cast to non-null type T of com.bytedance.ies.ugc.aweme.category.router.GenericRouter");
    }

    public static void LIZ(C2308908uS c2308908uS, Function0 function0, int i) {
        if ((i & 1) != 0) {
            function0 = null;
        }
        if (c2308908uS.LIZJ()) {
            c2308908uS.LIZ.open();
            if (function0 != null) {
                function0.invoke();
            }
        }
    }
}
