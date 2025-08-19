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
import com.ss.android.ugc.aweme.initializer.AVServiceProxyImpl;
import com.ss.android.ugc.aweme.services.AsyncAVService;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.legacy.IAVRouterIntentParser;
import java.net.URLDecoder;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0l1t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1346300l1t implements IInterceptor {
    @Override // com.bytedance.router.interceptor.IInterceptor
    public final String getName() {
        return "RecordPermissionInterceptor";
    }

    @Override // com.bytedance.router.interceptor.IInterceptor, com.bytedance.router.interceptor.IPriority
    public final /* synthetic */ int getPriority() {
        return IInterceptor.CC.$default$getPriority(this);
    }

    @Override // com.bytedance.router.interceptor.IInterceptor
    public final boolean matchInterceptRules(RouteIntent routeIntent) {
        String host;
        String path;
        String host2;
        String path2;
        Uri uri;
        Uri uri2;
        Uri uri3;
        Uri uri4;
        StringBuilder sb = StringBuilderCache.get();
        if (routeIntent != null && (uri4 = routeIntent.getUri()) != null) {
            host = uri4.getHost();
        } else {
            host = null;
        }
        sb.append(host);
        if (routeIntent != null && (uri3 = routeIntent.getUri()) != null) {
            path = uri3.getPath();
        } else {
            path = null;
        }
        sb.append(path);
        if (!Intrinsics.areEqual(StringBuilderCache.release(sb), "studio/task/create")) {
            StringBuilder sb2 = StringBuilderCache.get();
            if (routeIntent != null && (uri2 = routeIntent.getUri()) != null) {
                host2 = uri2.getHost();
            } else {
                host2 = null;
            }
            sb2.append(host2);
            if (routeIntent != null && (uri = routeIntent.getUri()) != null) {
                path2 = uri.getPath();
            } else {
                path2 = null;
            }
            sb2.append(path2);
            if (!StringsKt__StringsJVMKt.startsWith$default(StringBuilderCache.release(sb2), "studio/create", false, 2, null)) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00a3 A[PHI: r2
      0x00a3: PHI (r2v4 java.lang.String) = (r2v0 java.lang.String), (r2v5 java.lang.String) binds: [B:39:0x00a1, B:37:0x009d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab A[PHI: r2
      0x00ab: PHI (r2v3 java.lang.String) = (r2v0 java.lang.String), (r2v4 java.lang.String) binds: [B:39:0x00a1, B:41:0x00a9] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.bytedance.router.interceptor.IInterceptor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onInterceptRoute(android.content.Context r10, com.bytedance.router.RouteIntent r11) {
        /*
            r9 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "RecordPermissionInterceptor  [onInterceptRoute] routeIntent?.uri = "
            r1.append(r0)
            r4 = 0
            if (r11 == 0) goto L35
            android.net.Uri r0 = r11.getUri()
        L10:
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.shortvideo.util.ToolsLogUtil.LIZ(r0)
            r8 = 0
            r7 = 1
            if (r10 == 0) goto Le7
            if (r11 == 0) goto L33
            android.net.Uri r5 = r11.getUri()
        L24:
            com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable r0 = com.ss.android.ugc.aweme.setting.performance.SearchVisionScanNewPageEnable.INSTANCE
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto L93
            java.lang.String r6 = "1"
            if (r5 == 0) goto L93
            java.lang.String r1 = "enter_scan"
            goto L37
        L33:
            r5 = r4
            goto L24
        L35:
            r0 = r4
            goto L10
        L37:
            java.util.Set r0 = r5.getQueryParameterNames()     // Catch: java.lang.Throwable -> L53
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Throwable -> L53
            if (r0 == 0) goto L51
            java.lang.String r1 = r5.getQueryParameter(r1)     // Catch: java.lang.Throwable -> L53
            if (r1 == 0) goto L51
            int r0 = r1.length()     // Catch: java.lang.Throwable -> L53
            if (r0 <= 0) goto L51
        L4d:
            kotlin.Result.m1866constructorimpl(r1)     // Catch: java.lang.Throwable -> L53
            goto L64
        L51:
            r1 = r4
            goto L4d
        L53:
            r3 = move-exception
            java.lang.String r2 = "safgq"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "c.s.a.u.aw.t.ext.ro.int2.rec100"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r3, r0, r2, r1, r6)
            java.lang.Object r1 = kotlin.ResultKt.createFailure(r3)
            kotlin.Result.m1866constructorimpl(r1)
        L64:
            boolean r0 = kotlin.Result.m1872isFailureimpl(r1)
            if (r0 == 0) goto L6b
            r1 = r4
        L6b:
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r6)
            if (r0 == 0) goto L93
            if (r5 == 0) goto Le6
            android.net.Uri$Builder r1 = r5.buildUpon()
            java.lang.String r0 = "vision"
            android.net.Uri$Builder r1 = r1.authority(r0)
            java.lang.String r0 = "/camera"
            android.net.Uri$Builder r0 = r1.path(r0)
            android.net.Uri r0 = r0.build()
            java.lang.String r0 = r0.toString()
            com.bytedance.router.SmartRoute r0 = com.bytedance.router.SmartRouter.buildRoute(r10, r0)
            r0.open()
            return r7
        L93:
            X.0jLC r3 = new X.0jLC
            if (r5 == 0) goto L9f
            java.lang.String r0 = "enter_from"
            java.lang.String r2 = r5.getQueryParameter(r0)
            if (r2 != 0) goto La3
        L9f:
            java.lang.String r2 = "studio/create"
            if (r5 == 0) goto Lab
        La3:
            java.lang.String r0 = "shoot_way"
            java.lang.String r1 = r5.getQueryParameter(r0)
            if (r1 != 0) goto Lad
        Lab:
            java.lang.String r1 = "RecordPermissionInterceptor_onInterceptRoute"
        Lad:
            java.lang.String r0 = "视频日记"
            r3.<init>(r2, r1, r0)
            com.bytedance.ies.ugc.aweme.plugin.service.IPluginService r1 = com.ss.android.ugc.aweme.plugin.OldPluginService.createIPluginServicebyMonsterPlugin(r8)
            java.lang.String r0 = "m.l.plugin.tools_plugin"
            java.lang.String[] r0 = new java.lang.String[]{r0}
            r1.reportPluginsTrigger(r0, r3)
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncService r2 = r0.asyncSpi(r4)
            r2.withDialog(r10)
            r2.setSnapshot(r3)
            java.lang.String r0 = "/plugin/tools/shoot"
            r2.loadingRoute(r0)
            kotlin.jvm.internal.ALambdaS251S0300000_28 r1 = new kotlin.jvm.internal.ALambdaS251S0300000_28
            r0 = 28
            r1.<init>(r9, r11, r10, r0)
            com.ss.android.ugc.aweme.framework.services.dyext.AsyncResult r1 = r2.execute(r1)
            r0 = 202(0xca, float:2.83E-43)
            kotlin.jvm.internal.AFLambdaS386S0000000_28 r0 = kotlin.jvm.internal.AFLambdaS386S0000000_28.get$arr$(r0)
            kotlin.jvm.internal.AFLambdaS386S0000000_28 r0 = (kotlin.jvm.internal.AFLambdaS386S0000000_28) r0
            r1.onSuccess(r0)
        Le6:
            return r7
        Le7:
            com.ss.android.ugc.aweme.services.IExternalService$Companion r0 = com.ss.android.ugc.aweme.services.IExternalService.Companion
            com.ss.android.ugc.aweme.services.IExternalService r0 = r0.getOrNull()
            if (r0 != 0) goto Lf0
            return r8
        Lf0:
            r9.LIZ(r11, r10, r0)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1346300l1t.onInterceptRoute(android.content.Context, com.bytedance.router.RouteIntent):boolean");
    }

    public final boolean LIZ(final RouteIntent routeIntent, final Context context, IExternalService iExternalService) {
        if (routeIntent != null && routeIntent.getUri() != null && context != null) {
            IAVRouterIntentParser iAVRouterIntentParserProvideRouterIntentParser = iExternalService.legacyService().legacyRouterService().provideRouterIntentParser();
            Uri uri = routeIntent.getUri();
            Intrinsics.checkNotNullExpressionValue(uri, "getUri(...)");
            iAVRouterIntentParserProvideRouterIntentParser.parserTo(context, uri, routeIntent.getExtra());
            return true;
        }
        final Class<? extends Activity> videoRecordPermissionActivityClass = iExternalService.classnameService().getVideoRecordPermissionActivityClass();
        iExternalService.asyncService("RecordPermissionInterceptor", new IExternalService.ServiceLoadCallback() { // from class: X.0l1n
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
                    C1346300l1t c1346300l1t = this;
                    RouteIntent routeIntent2 = routeIntent;
                    if (routeIntent2 != null) {
                        url = routeIntent2.getUrl();
                    } else {
                        url = null;
                    }
                    c1346300l1t.getClass();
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
                                            C702680RaZ.LJII(intent, AVServiceProxyImpl.createIAVServiceProxybyMonsterPlugin(false).getCommerceService().getCommerceModelFromSchema(URLDecoder.decode(uri2.getQueryParameter(str))));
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
