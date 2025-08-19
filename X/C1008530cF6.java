package X;

import android.content.Context;
import android.os.Parcelable;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cF6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1008530cF6 {
    public static final void LIZ(Context context, NearbyPageType pageType, String str, String str2) {
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//nearby/select/nearby");
        smartRouteBuildRoute.withParam("enable_affect_title_by_tab_name", true);
        smartRouteBuildRoute.withParam("select_city_launch_params", (Parcelable) pageType);
        if (C0X27.LIZ) {
            smartRouteBuildRoute.withParam("custom_style", true);
            smartRouteBuildRoute.withParam("only_show_l2", true);
            smartRouteBuildRoute.withParam("only_show_l2_include_search", false);
        }
        if (StringUtilsKt.isNonNullOrEmpty(str)) {
            smartRouteBuildRoute.withParam("enter_from", str);
        }
        if (C1009520cGh.LIZ(str2)) {
            smartRouteBuildRoute.withParam("source_btm_token", str2);
        }
        smartRouteBuildRoute.open();
    }
}
