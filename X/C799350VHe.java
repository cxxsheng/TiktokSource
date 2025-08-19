package X;

import android.app.Activity;
import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VHe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799350VHe {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final void LIZIZ(Context context, String url, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        LIZ(context, url, "", z);
    }

    @JvmStatic
    public static final void LIZLLL(Context context, String url, String headStr) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headStr, "headStr");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview/");
        if (!(context instanceof Activity)) {
            smartRouteBuildRoute.addFlags(268435456);
        }
        smartRouteBuildRoute.withParam("url", url);
        smartRouteBuildRoute.withParam("hide_nav_bar", true);
        smartRouteBuildRoute.withParam("wap_headers", headStr);
        smartRouteBuildRoute.open();
    }

    @JvmStatic
    public static final void LIZ(Context context, String url, String title, boolean z) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(title, "title");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//webview/");
        if (!(context instanceof Activity)) {
            smartRouteBuildRoute.addFlags(268435456);
        }
        smartRouteBuildRoute.withParam("url", url);
        smartRouteBuildRoute.withParam("hide_nav_bar", z);
        if (title.length() > 0) {
            smartRouteBuildRoute.withParam(MiPushMessage.KEY_TITLE, title);
        }
        smartRouteBuildRoute.open();
    }
}
