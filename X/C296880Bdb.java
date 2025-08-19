package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Bdb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296880Bdb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String schema) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(schema, "schema");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview/");
        if (!(context instanceof Activity)) {
            smartRouteBuildRoute.addFlags(268435456);
        }
        smartRouteBuildRoute.withParam("url", schema);
        smartRouteBuildRoute.withParam("bundle_webview_background", -1);
        smartRouteBuildRoute.open();
    }
}
