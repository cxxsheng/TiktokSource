package X;

import android.content.Context;
import android.content.ContextWrapper;
import android.net.Uri;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e3j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1078360e3j implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "NativeMallInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    static {
        new Object() { // from class: X.0e3k
        };
    }

    public static FragmentActivity LIZ(Context context) {
        if (context instanceof FragmentActivity) {
            return (FragmentActivity) context;
        }
        if (context instanceof ContextWrapper) {
            Context baseContext = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
            return LIZ(baseContext);
        }
        return null;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        Uri uri;
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            return Intrinsics.areEqual(uri.getHost(), "nativemall");
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004f A[RETURN] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r8, com.bytedance.router.RouteIntent r9) {
        /*
            r7 = this;
            r2 = 0
            if (r8 != 0) goto L4
            return r2
        L4:
            com.ss.android.ugc.aweme.deeplink.IDeepLinkService r0 = com.ss.android.ugc.aweme.app.service.DeepLinkServiceImpl.LIZ()
            java.lang.Class r0 = r0.DeepLinkHandlerActivity_class()
            java.lang.String r1 = r0.getName()
            android.app.Activity r3 = com.bytedance.android.ec.sdk.plugin.PluginHelper.getActivity(r8)
            if (r3 == 0) goto L41
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L50
            java.lang.Class r0 = r8.getClass()
            java.lang.String r0 = r0.getName()
            boolean r0 = android.text.TextUtils.equals(r0, r1)
            if (r0 == 0) goto L41
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r1 = r0.activity()
            monitor-enter(r1)
            android.app.Activity r3 = com.ss.android.ugc.aweme.utils.ActivityStack.getPreviousActivity(r3)     // Catch: java.lang.Throwable -> L3e
            goto L4c
        L3e:
            r0 = move-exception
            monitor-exit(r1)
            throw r0
        L41:
            com.bytedance.ies.ugc.aha.util.AhaUtil$Companion r0 = com.bytedance.ies.ugc.aha.util.AhaUtil.Companion
            com.bytedance.ies.ugc.aha.util.component.ActivityUtil r0 = r0.activity()
            android.app.Activity r3 = r0.LIZIZ()
            goto L4d
        L4c:
            monitor-exit(r1)
        L4d:
            if (r3 != 0) goto L50
            return r2
        L50:
            if (r9 == 0) goto L99
            android.net.Uri r6 = r9.getUri()
            if (r6 == 0) goto L99
            boolean r0 = r7.matchInterceptRules(r9)
            if (r0 == 0) goto L99
            java.lang.String r0 = "type"
            java.lang.String r1 = r6.getQueryParameter(r0)
            java.lang.String r0 = "popup"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L9a
            androidx.fragment.app.FragmentActivity r5 = LIZ(r3)
            if (r5 == 0) goto L98
            com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallPopupFragment r4 = new com.ss.android.ugc.aweme.commerce.sdk.mall.halfmall.HalfMallPopupFragment
            r4.<init>()
            android.os.Bundle r2 = new android.os.Bundle
            r2.<init>()
            java.lang.String r1 = "routerParams"
            java.lang.String r0 = r6.getQuery()
            r2.putString(r1, r0)
            java.lang.String r1 = "schema"
            java.lang.String r0 = r6.toString()
            r2.putString(r1, r0)
            r4.setArguments(r2)
            androidx.fragment.app.FragmentManager r0 = r5.getSupportFragmentManager()
            r4.showFragment(r3, r0)
        L98:
            r2 = 1
        L99:
            return r2
        L9a:
            android.content.Intent r2 = new android.content.Intent
            java.lang.Class<com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.MallContainerActivity> r0 = com.ss.android.ugc.aweme.commerce.sdk.mall.wholepage.MallContainerActivity.class
            r2.<init>(r3, r0)
            java.lang.String r1 = "routerParams"
            java.lang.String r0 = r6.getEncodedQuery()
            r2.putExtra(r1, r0)
            java.lang.String r1 = "schema"
            java.lang.String r0 = r6.toString()
            r2.putExtra(r1, r0)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(r3, r2)
            goto L98
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1078360e3j.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }
}
