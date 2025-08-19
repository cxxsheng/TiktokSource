package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.setting.search.data.ISettingSearchRegistry;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03BQ, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03BQ {
    public static void LIZ(ISettingSearchRegistry iSettingSearchRegistry, Context context, String url) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, url);
        if (iSettingSearchRegistry.LIZLLL().length() > 0) {
            smartRouteBuildRoute.withParam("search_highlight_id", iSettingSearchRegistry.LIZLLL());
        }
        smartRouteBuildRoute.open();
    }
}
