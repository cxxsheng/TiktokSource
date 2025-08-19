package X;

import android.app.Activity;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.core.app.ActivityOptionsCompat;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.poi.PoiProxyImpl;
import com.ss.android.ugc.aweme.poi.utils.IPoiProxy;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1662, reason: invalid class name */
/* loaded from: classes38.dex */
public final class AnonymousClass1662 {
    public static final /* synthetic */ int LIZ = 0;

    public static IPoiProxy LIZIZ() {
        IPoiProxy iPoiProxyLJIIL = PoiProxyImpl.LJIIL();
        Intrinsics.checkNotNullExpressionValue(iPoiProxyLJIIL, "getService(...)");
        return iPoiProxyLJIIL;
    }

    public static void LIZ(Activity activity, Bundle bundle, View view, String str) {
        if (activity != null) {
            String string = "//detail";
            if (StringExtKt.isNotNullOrEmpty(str)) {
                string = Uri.parse("//detail").buildUpon().appendQueryParameter("source_btm_token", str).build().toString();
            }
            Intrinsics.checkNotNull(string);
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(activity, string);
            smartRouteBuildRoute.withParam(bundle);
            if (view != null) {
                C1EAQ c1eaqLIZ = ActivityOptionsCompat.LIZ(view, view.getWidth(), view.getHeight());
                Intrinsics.checkNotNullExpressionValue(c1eaqLIZ, "makeClipRevealAnimation(...)");
                smartRouteBuildRoute.withBundleAnimation(c1eaqLIZ.toBundle());
            }
            smartRouteBuildRoute.open();
        }
    }
}
