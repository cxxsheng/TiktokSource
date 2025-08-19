package X;

import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14K3, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C14K3 implements IInterceptor {
    public static final C14K3 a = new C14K3();

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "FeedShareRouterInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        if (routeIntent == null) {
            return false;
        }
        Uri uri = routeIntent.getUri();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(uri.getHost());
        sb.append(uri.getPath());
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "afd/playRemote/entrance");
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(final Context context, final RouteIntent routeIntent) throws NumberFormatException {
        Uri uri;
        String queryParameter;
        Context currentActivity;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null && (queryParameter = uri.getQueryParameter("type")) != null && queryParameter.hashCode() == 48 && queryParameter.equals("0")) {
            if (!AccountProxyService.userService().isLogin()) {
                if (context instanceof Activity) {
                    currentActivity = context;
                } else {
                    currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
                }
                AccountProxyService.showLogin(currentActivity, "feed_share_schema", "schema", null, new AccountProxyService.OnLoginCallback() { // from class: X.14K4
                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final /* synthetic */ void onResultCancelled(Bundle bundle) {
                        AccountProxyService.OnLoginCallback.CC.$default$onResultCancelled(this, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.account.AccountProxyService.OnLoginCallback
                    public final void onResultOK() throws NumberFormatException {
                        C14K3.LIZ(context, routeIntent.getUri());
                    }
                });
                return true;
            }
            LIZ(context, routeIntent.getUri());
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x024d  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0255  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x0144  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0205  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZ(android.content.Context r29, android.net.Uri r30) throws java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 603
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C14K3.LIZ(android.content.Context, android.net.Uri):void");
    }
}
