package X;

import android.app.Application;
import android.content.Context;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.SmartRoute;
import com.bytedance.router.SmartRouter;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.router.LoadingDialog;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.1CwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2250601CwB implements IInterceptor {
    public String a;
    public boolean b;
    public Context c;
    public RouteIntent d;
    public LoadingDialog e;
    public boolean f;

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    public final void LIZ() {
        Context context;
        RouteIntent routeIntent;
        String str = this.a;
        if (str == null || (context = this.c) == null || (routeIntent = this.d) == null) {
            return;
        }
        LoadingDialog loadingDialog = this.e;
        if (loadingDialog != null) {
            loadingDialog.dismiss();
        }
        this.b = false;
        SmartRoute smartRouteBuildRoute = SmartRouter.buildRoute(context, str);
        smartRouteBuildRoute.withAnimation(routeIntent.getEnterAnim(), routeIntent.getExitAnim());
        smartRouteBuildRoute.withBundleAnimation(routeIntent.getAnimationBundle());
        smartRouteBuildRoute.withCallback(routeIntent.getCallback());
        smartRouteBuildRoute.withStatusCallback(routeIntent.getStatusCallback());
        smartRouteBuildRoute.withSafeMode(routeIntent.isSafeMode());
        smartRouteBuildRoute.open();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String url;
        if (routeIntent == null || (url = routeIntent.getUrl()) == null || !StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) "annie_redirect", false, 2, (Object) null)) {
            return false;
        }
        AnnieX annieX = AnnieX.INSTANCE;
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        Context applicationContext = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext, "null cannot be cast to non-null type android.app.Application");
        annieX.getClass();
        AnnieX.LJFF((Application) applicationContext).LIZ(new C1024030ce6(appContextManager.getVersionName(), Boolean.FALSE, 2));
        this.a = null;
        this.c = null;
        this.d = routeIntent;
        this.f = false;
        Context applicationContext2 = appContextManager.getApplicationContext();
        Intrinsics.checkNotNull(applicationContext2, "null cannot be cast to non-null type android.app.Application");
        if (!AnnieX.LJFF((Application) applicationContext2).redirect(url, new IAnnieXRedirectProcessor.RedirectCallback() { // from class: X.1CwC
            @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
            public final void onSuccess(String finalSchema) {
                Intrinsics.checkNotNullParameter(finalSchema, "finalSchema");
                C2250601CwB c2250601CwB = this.LIZ;
                c2250601CwB.a = finalSchema;
                if (c2250601CwB.b) {
                    c2250601CwB.LIZ();
                }
            }

            @Override // com.bytedance.ies.bullet.redirect.api.IAnnieXRedirectProcessor.RedirectCallback
            public final void onFail(int i, String msg) {
                Intrinsics.checkNotNullParameter(msg, "msg");
                C2250601CwB c2250601CwB = this.LIZ;
                c2250601CwB.f = true;
                LoadingDialog loadingDialog = c2250601CwB.e;
                if (loadingDialog != null) {
                    loadingDialog.dismiss();
                }
            }
        })) {
            return false;
        }
        String str = this.a;
        if (str != null && str.length() != 0) {
            Context applicationContext3 = appContextManager.getApplicationContext();
            Intrinsics.checkNotNull(applicationContext3, "null cannot be cast to non-null type android.app.Application");
            IAnnieXRedirectProcessor iAnnieXRedirectProcessorLJFF = AnnieX.LJFF((Application) applicationContext3);
            Uri uri = Uri.parse(this.a);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            if (iAnnieXRedirectProcessorLJFF.LIZIZ(uri)) {
                routeIntent.setUrl(this.a);
                return false;
            }
        }
        this.b = true;
        return true;
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean onInterceptRoute(Context context, RouteIntent routeIntent) {
        this.c = context;
        this.d = routeIntent;
        if (!this.f && this.b && context != null) {
            LoadingDialog loadingDialog = new LoadingDialog(context);
            this.e = loadingDialog;
            GlobalProxyLancet.com_ss_android_ugc_aweme_teen_host_lancet_DialogLancet_show_com_ss_android_ugc_aweme_lancet_view_OperateLancet_dialogShow_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_show_com_ss_android_ugc_aweme_lancet_dialog_GlobalDialogLancet_show_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$DialogShowLancet_show_com_bytedance_scalpel_scenemanager_lancet_common_DialogLancet_show(loadingDialog);
        }
        LIZ();
        return true;
    }
}
