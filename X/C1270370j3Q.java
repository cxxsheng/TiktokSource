package X;

import android.content.Context;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.RouteManager;
import com.bytedance.router.interceptor.IInterceptor;

/* renamed from: X.0j3Q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270370j3Q implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "InletSecurityInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        if (!RouteManager.getInstance().getExpConfig().enableInterceptorArchOpt || (routeIntent != null && routeIntent.curInterceptorExecMode == 1)) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        if (!C1236000i9z.LIZ.LJFF(context, routeIntent)) {
            return true;
        }
        return false;
    }
}
