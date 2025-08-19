package X;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.router.RouteIntent;
import com.bytedance.router.interceptor.IInterceptor;
import com.ss.android.ugc.aweme.miniapp.anchor.GameAnchorUtils;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import java.net.URLDecoder;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346310l1u implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final /* synthetic */ String getName() {
        return getClass().getName();
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        Uri uri;
        Uri uri2;
        StringBuilder sb = StringBuilderCache.get();
        String path = null;
        if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
            host = uri2.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
            path = uri.getPath();
        }
        sb.append(path);
        return Intrinsics.areEqual(StringBuilderCache.release(sb), "vision/camera");
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0034 A[PHI: r2
      0x0034: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:14:0x0032, B:12:0x002e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c A[PHI: r2
      0x003c: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:14:0x0032, B:16:0x003a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r8, com.bytedance.router.RouteIntent r9) {
        /*
            r7 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "NewScanInterceptor  [onInterceptRoute] routeIntent?.uri = "
            r1.append(r0)
            r5 = 0
            if (r9 == 0) goto L7a
            android.net.Uri r0 = r9.getUri()
        L10:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.LIZ(r0)
            r6 = 0
            r4 = 1
            if (r8 == 0) goto L7c
            if (r9 == 0) goto L78
            android.net.Uri r1 = r9.getUri()
        L24:
            X.0jLC r3 = new X.0jLC
            if (r1 == 0) goto L30
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = r1.getQueryParameter(r0)
            if (r2 != 0) goto L34
        L30:
            java.lang.String r2 = "vision/camera"
            if (r1 == 0) goto L3c
        L34:
            java.lang.String r0 = "shoot_way"
            java.lang.String r1 = r1.getQueryParameter(r0)
            if (r1 != 0) goto L3e
        L3c:
            java.lang.String r1 = "RecordPermissionInterceptor_onInterceptRoute"
        L3e:
            java.lang.String r0 = "视频日记"
            r3.<init>(r2, r1, r0)
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r6)
            java.lang.String r0 = "m.l.plugin.tools_plugin"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.reportPluginsTrigger(r0, r3)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r0.asyncSpi(r5)
            r2.withDialog(r8)
            r2.setSnapshot(r3)
            java.lang.String r0 = "/plugin/tools/shoot"
            r2.loadingRoute(r0)
            kotlin.jvm.internal.ALambdaS251S0300000_28 r1 = new kotlin.jvm.internal.ALambdaS251S0300000_28
            r0 = 19
            r1.<init>(r7, r9, r8, r0)
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult r1 = r2.execute(r1)
            r0 = 134(0x86, float:1.88E-43)
            kotlin.jvm.internal.AFLambdaS386S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS386S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS386S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS386S0000000_28) r0
            r1.onSuccess(r0)
            return r4
        L78:
            r1 = r5
            goto L24
        L7a:
            r0 = r5
            goto L10
        L7c:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 != 0) goto L85
            return r6
        L85:
            r7.LIZ(r9, r8, r0)
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1346310l1u.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    public final boolean LIZ(final RouteIntent routeIntent, final Context context, IExternalService iExternalService) {
        if (routeIntent != null && routeIntent.getUri() != null && context != null) {
            IAVRouterIntentParser iAVRouterIntentParserProvideScanRouterIntentParser = iExternalService.legacyService().legacyRouterService().provideScanRouterIntentParser();
            Uri uri = routeIntent.getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            iAVRouterIntentParserProvideScanRouterIntentParser.parserTo(context, uri, routeIntent.getExtra());
            return true;
        }
        final Class<? extends Activity> videoRecordPermissionActivityClass = iExternalService.classnameService().getVideoRecordPermissionActivityClass();
        iExternalService.asyncService("RecordPermissionInterceptor", new IExternalService.ServiceLoadCallback() { // from class: X.0l1o
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onDismiss() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onDismiss(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onFailed() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onFailed(this);
            }

            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onOK() {
                IExternalService.ServiceLoadCallback.DefaultImpls.onOK(this);
            }

            /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
            java.lang.NullPointerException
             */
            @Override // com.ss.android.ugc.aweme.services.IExternalService.ServiceLoadCallback
            public final void onLoad(AsyncAVService service, long j) {
                String url;
                Uri uri2;
                Set<String> queryParameterNames;
                Intrinsics.checkNotNullParameter(service, "service");
                Context applicationContext = context;
                if (applicationContext instanceof Activity) {
                    Intent intent = new Intent(context, videoRecordPermissionActivityClass);
                    intent.putExtra("shoot_way", "openSchemaJsBridge");
                    C1346310l1u c1346310l1u = this;
                    RouteIntent routeIntent2 = routeIntent;
                    if (routeIntent2 != null) {
                        url = routeIntent2.getUrl();
                    } else {
                        url = null;
                    }
                    c1346310l1u.getClass();
                    if (url != null && (queryParameterNames = (uri2 = Uri.parse(url)).getQueryParameterNames()) != null && !queryParameterNames.isEmpty()) {
                        for (String str : queryParameterNames) {
                            if (str != null) {
                                switch (str.hashCode()) {
                                    case -2113579313:
                                        if (str.equals("shoot_way")) {
                                            intent.putExtra("shoot_way", uri2.getQueryParameter(str));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -1448674386:
                                        if (str.equals("activity_video_type")) {
                                            intent.putExtra("activity_video_type", uri2.getQueryParameter(str));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -1195408547:
                                        if (str.equals("sticker_id")) {
                                            intent.putExtra("sticker_id", uri2.getQueryParameter(str));
                                            intent.putExtra("use_preset_sticker_at_first", true);
                                            break;
                                        } else {
                                            break;
                                        }
                                    case -818786127:
                                        if (str.equals("enter_from")) {
                                            intent.putExtra("enter_from", uri2.getQueryParameter(str));
                                            break;
                                        } else {
                                            break;
                                        }
                                    case 1046359873:
                                        if (str.equals("commerce_data_in_tools_line")) {
                                            C702680RaZ.LJII(intent, GameAnchorUtils.LIZJ(URLDecoder.decode(uri2.getQueryParameter(str))));
                                            break;
                                        } else {
                                            break;
                                        }
                                }
                            }
                        }
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_legoImp_task_permissionkeeperpagercontainer_ListenPercentFragmentLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf((Activity) context, intent);
                    return;
                }
                if (applicationContext == null) {
                    applicationContext = AppContextManager.INSTANCE.getApplicationContext();
                }
                Intent intent2 = new Intent(context, videoRecordPermissionActivityClass);
                intent2.addFlags(268435456);
                GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_splash_hook_JumpMarketLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivitySelf_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(applicationContext, intent2);
            }
        });
        return false;
    }
}
