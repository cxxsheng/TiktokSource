package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;

/* renamed from: X.0cnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1029890cnY implements InterfaceC1271760j5f, IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "ChatSetRouter";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean open(String str) {
        return LIZ(null, null, str);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        return routeIntent.getOriginUrl().contains("privacy/setting/modify");
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZIZ(Activity activity, String str) {
        return LIZ(activity, null, str);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        LIZIZ((Activity) context, routeIntent.getOriginUrl());
        return true;
    }

    @Override // X.InterfaceC1271760j5f
    public final boolean LIZ(Activity activity, View view, String str) {
        if (activity == null && AppMonitor.INSTANCE.getCurrentActivity() == null) {
            AppContextManager.INSTANCE.getApplicationContext();
        }
        if (!TextUtils.isEmpty(C022H.LIZIZ(str, "type")) && TextUtils.equals(C022H.LIZIZ(str, "type"), "chat_privacy") && !TextUtils.isEmpty(C022H.LIZIZ(str, "user_id"))) {
            return true;
        }
        return false;
    }
}
