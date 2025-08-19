package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lDs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1353730lDs {
    public static void LIZ(Context context, String enterFrom, String friendPanelPage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(friendPanelPage, "friendPanelPage");
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//mate_obd");
        smartRouteBuildRoute.withParam("enter_from", enterFrom);
        smartRouteBuildRoute.withParam("friend_panel_page", friendPanelPage);
        smartRouteBuildRoute.open();
    }
}
