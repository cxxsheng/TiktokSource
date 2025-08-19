package X;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0bUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C979730bUe implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "PoiCommonRouteInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String path;
        if (routeIntent != null && (path = routeIntent.getPath()) != null) {
            return path.equals("/common/route");
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        Bundle extras;
        String string;
        String string2;
        Intent extra;
        if (context == null) {
            return false;
        }
        if (routeIntent != null && (extra = routeIntent.getExtra()) != null) {
            extras = extra.getExtras();
        } else {
            extras = null;
        }
        if (extras != null && (string = extras.getString("use_aweme")) != null && StringsKt__StringsJVMKt.equals(ProfileManager.VERSION, string, true) && (string2 = extras.getString("aweme_url")) != null && string2.length() != 0) {
            SmartRouter.buildRoute(context, string2).open();
        }
        return true;
    }
}
