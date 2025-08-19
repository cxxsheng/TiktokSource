package X;

import android.content.Context;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;

/* renamed from: X.0VMF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VMF {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Context context, String str, String str2, Integer num, String str3, String str4, String str5) {
        if (context != null) {
            SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, "//user/banned");
            smartRouteBuildRoute.withParam("verify_ticket", str);
            smartRouteBuildRoute.withParam("sec_uid", str2);
            smartRouteBuildRoute.withParam("banned_code", num);
            smartRouteBuildRoute.withParam("enter_type", str3);
            smartRouteBuildRoute.withParam("enter_method", str4);
            smartRouteBuildRoute.withParam("platfrom", str5);
            smartRouteBuildRoute.open();
        }
    }
}
