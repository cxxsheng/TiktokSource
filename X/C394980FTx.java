package X;

import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.ab.CommonSubscribeManagePageExperiment;
import com.ss.android.ugc.aweme.homepage.commonsubscribe.impl.CommonSubscribeManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FTx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394980FTx implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "CommonSubscribeManageInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("//");
        String path = null;
        if (routeIntent != null) {
            host = routeIntent.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null) {
            path = routeIntent.getPath();
        }
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "//common/subscribe/manage");
    }

    public final void LIZ(Context context, RouteIntent routeIntent) {
        if (context == null || routeIntent == null) {
            return;
        }
        C0FV4.LIZIZ("CommonSubscribePageRouteIntercept", "CommonSubscribeManagePage");
        Intent extra = routeIntent.getExtra();
        if (extra != null) {
            String stringExtra = extra.getStringExtra("enter_from");
            if (stringExtra == null) {
                stringExtra = "unknown";
            }
            C389490F8u.LIZIZ(stringExtra);
        }
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(final Context context, final RouteIntent routeIntent) {
        boolean z;
        Intent extra;
        Intent extra2;
        Intent extra3;
        if (routeIntent != null && (((extra2 = routeIntent.getExtra()) == null || (extra2.getLongExtra("trigger_time", 0L) <= 0 && routeIntent != null)) && (extra3 = routeIntent.getExtra()) != null)) {
            extra3.putExtra("trigger_time", SystemClock.elapsedRealtime());
        }
        CommonSubscribeManager.ServiceEnableReason reason = CommonSubscribeManager.LIZIZ(false);
        Intrinsics.checkNotNullParameter(reason, "reason");
        if (reason == CommonSubscribeManager.ServiceEnableReason.ENABLE && ((Boolean) CommonSubscribeManagePageExperiment.LIZ.getValue()).booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        if (!z) {
            C0FV4.LIZIZ("CommonSubscribeManageInterceptor", "enableManagePage: false");
            return true;
        }
        if (routeIntent != null && (extra = routeIntent.getExtra()) != null && extra.getStringExtra("enter_from") != null) {
            if (!AccountProxyService.userService().isLogin()) {
                C0FV4.LIZIZ("CommonSubscribeManageInterceptor", "isLogin: false");
                CommonSubscribeManager.LIZ(context, new Runnable() { // from class: X.1Cw6
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        if (!C390120FBf.LIZ()) {
                            C394980FTx c394980FTx = this.a;
                            Context context2 = context;
                            RouteIntent routeIntent2 = routeIntent;
                            c394980FTx.getClass();
                            if (context2 != null && routeIntent2 != null) {
                                Intent extra4 = routeIntent2.getExtra();
                                if (extra4 != null) {
                                    extra4.putExtra("trigger_time", SystemClock.elapsedRealtime());
                                }
                                SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context2, routeIntent2.getOriginUrl());
                                smartRouteBuildRoute.withParam(routeIntent2.getExtra());
                                smartRouteBuildRoute.withAnimation(routeIntent2.getEnterAnim(), routeIntent2.getExitAnim());
                                smartRouteBuildRoute.withSafeMode(routeIntent2.isSafeMode());
                                smartRouteBuildRoute.withParam(routeIntent2.getData());
                                smartRouteBuildRoute.withBundleAnimation(routeIntent2.getAnimationBundle());
                                smartRouteBuildRoute.withCallback(routeIntent2.getCallback());
                                smartRouteBuildRoute.withStatusCallback(routeIntent2.getStatusCallback());
                                if (routeIntent2.hasRequestCode()) {
                                    smartRouteBuildRoute.open(routeIntent2.getRequestCode(), routeIntent2.getOnActivityResultCallback());
                                    return;
                                } else {
                                    smartRouteBuildRoute.open();
                                    return;
                                }
                            }
                            return;
                        }
                        this.a.LIZ(context, routeIntent);
                    }
                });
                return true;
            }
            if (!C390120FBf.LIZ()) {
                return false;
            }
            LIZ(context, routeIntent);
            return true;
        }
        C0FV4.LIZIZ("CommonSubscribeManageInterceptor", "isDataAvailable: false");
        return true;
    }
}
