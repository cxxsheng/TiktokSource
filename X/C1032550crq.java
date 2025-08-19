package X;

import android.content.Context;
import com.bytedance.router.RouteManager;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0crq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1032550crq {
    public static final void LIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        Context context = RouteManager.getInstance().getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SmartRouter.buildRoute(context, url).open();
    }
}
