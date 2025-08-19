package X;

import android.app.Activity;
import android.app.Application;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DigestUtils;
import com.bytedance.common.utility.persistent.SharedPrefsEditorCompat;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.ies.android.base.runtime.depend.IHostContextDepend;
import com.bytedance.ies.android.base.runtime.depend.IMonitorDepend;
import com.bytedance.ies.android.base.runtime.thread.ThreadUtils;
import com.bytedance.ies.android.rifle.initializer.web.RiflePassBackWebInfoHandler;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.service.base.web.IWebKitViewService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.net.URISyntaxException;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qBi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1544590qBi extends C1542570q8S {
    public static final String d = C1544690qBs.class.getSimpleName();
    public Activity c;

    public static String LIZLLL(ComponentName componentName) {
        if (HeliosOptimize.shouldSkip(101322, componentName)) {
            return componentName.getPackageName();
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101322, componentName, objArr)) {
            return componentName.getPackageName();
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "()Ljava/lang/String;");
        extraInfo.setHashTokenValue(-686991514);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, "java.lang.String", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return (String) resultPreInvoke.getReturnValue();
        }
        String packageName = componentName.getPackageName();
        heliosApiHook.postInvoke(101322, "android/content/ComponentName", "getPackageName", componentName, objArr, packageName, extraInfo, true);
        return packageName;
    }

    public C1544590qBi(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
    }

    public static C1548480qHz LJII(IBulletContainer iBulletContainer) {
        if (iBulletContainer != null) {
            return (C1548480qHz) iBulletContainer.extraSchemaModelOfType(C1548480qHz.class);
        }
        return null;
    }

    public static C1545410qD2 LJIIIIZZ(IBulletContainer iBulletContainer) {
        ISchemaModel kitModel;
        SchemaModelUnion schemaModelUnion;
        ISchemaModel iSchemaModel = null;
        if (iBulletContainer != null && (schemaModelUnion = iBulletContainer.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if (kitModel instanceof C1545410qD2) {
            iSchemaModel = kitModel;
        }
        return (C1545410qD2) iSchemaModel;
    }

    public final SSWebView LJIIIZ(IWebKitViewService iWebKitViewService) {
        if (iWebKitViewService != null) {
            try {
                View viewRealView = iWebKitViewService.realView();
                if (viewRealView != null) {
                    return (SSWebView) viewRealView;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.RifleAdWebViewClientDelegate", "gwev", "java/lang/Exception", ProfileManager.VERSION);
                return null;
            }
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
    }

    public final boolean LJ(String str) {
        ISchemaModel kitModel;
        IHostContextDepend iHostContextDepend;
        Application application;
        SchemaModelUnion schemaModelUnion;
        String strReplace$default = str;
        IBulletContainer iBulletContainer = (IBulletContainer) this.b.provideInstance(IBulletContainer.class);
        if (iBulletContainer != null && (schemaModelUnion = iBulletContainer.getSchemaModelUnion()) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if (!(kitModel instanceof C1543400q9n)) {
            kitModel = null;
        }
        C1543400q9n c1543400q9n = (C1543400q9n) kitModel;
        if (c1543400q9n != null) {
            BooleanParam booleanParam = c1543400q9n.LJJIIJ;
            if (booleanParam == null) {
                Intrinsics.throwUninitializedPropertyAccessException("openBrowserToDownloadApk");
            }
            if (Intrinsics.areEqual(booleanParam.getValue(), Boolean.TRUE) && strReplace$default != null && StringsKt__StringsJVMKt.endsWith$default(strReplace$default, ".apk", false, 2, null)) {
                IHostContextDepend iHostContextDepend2 = C1544500qBZ.LIZLLL;
                if (iHostContextDepend2 != null && (application = iHostContextDepend2.getApplication()) != null) {
                    Intent intent = new Intent();
                    intent.setAction("android.intent.action.VIEW");
                    intent.setData(Uri.parse(strReplace$default));
                    intent.addFlags(268435456);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_splash_hook_StartLaunchActivityLancet_startActivity_com_ss_android_ugc_aweme_lancet_ContextLancet_startActivityLancet_com_ss_android_ugc_aweme_app_tea_deeplink_track_ContextLancet_startActivity_com_bytedance_ies_security_lancet_ContextLancet_startActivitySelf(application, intent);
                }
                return true;
            }
        }
        if (!TextUtils.isEmpty(strReplace$default) && strReplace$default != null && StringsKt__StringsKt.contains$default((CharSequence) strReplace$default, (CharSequence) "__back_url__", false, 2, (Object) null) && (iHostContextDepend = C1544500qBZ.LIZLLL) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("snssdk");
            sb.append(iHostContextDepend.getAppId());
            sb.append("://adx");
            String strEncode = Uri.encode(StringBuilderCache.release(sb));
            Intrinsics.checkExpressionValueIsNotNull(strEncode, "Uri.encode(RifleConstant…it.getAppId() + \"://adx\")");
            strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, "__back_url__", strEncode, false, 4, (Object) null);
        }
        return LJI((IBulletContainer) this.b.provideInstance(IBulletContainer.class), strReplace$default);
    }

    public static void LJIIL(String str, boolean z) {
        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
        if (iMonitorDepend != null) {
            iMonitorDepend.monitorStatusRate("h5_block_app_url", 0, new JSONObject().put("jump_url", str).put("jump_has_click", z).put("jump_block_by", "apk_download").put("container_type", "bullet"));
        }
    }

    public final void LJIILJJIL(String str, boolean z) {
        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
        if (iMonitorDepend != null) {
            iMonitorDepend.monitorStatusRate("h5_block_app_url", 0, new JSONObject().put("jump_url", str).put("jump_has_click", z).put("jump_block_by", "blocked").put("container_type", "bullet"));
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
            return LJFF(this, webView, str);
        }
        if (LJFF(this, webView, str)) {
            return true;
        }
        try {
            return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.a.rif.ini2.ad.RifleAdWebViewClientDelegate", "com_bytedance_ies_android_rifle_initializer_ad_RifleAdWebViewClientDelegate_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }

    @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
    public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
        int iLJIIIZ;
        String str;
        if (iWebResourceRequest != null && iWebResourceRequest.getUrl() != null && (!iWebResourceRequest.getRequestHeaders().isEmpty())) {
            C1548480qHz c1548480qHzLJII = LJII((IBulletContainer) this.b.provideInstance(IBulletContainer.class));
            C1545410qD2 c1545410qD2LJIIIIZZ = LJIIIIZZ((IBulletContainer) this.b.provideInstance(IBulletContainer.class));
            RiflePassBackWebInfoHandler riflePassBackWebInfoHandler = RiflePassBackWebInfoHandler.LJI;
            String strValueOf = String.valueOf(iWebResourceRequest.getUrl());
            Map<String, String> requestHeaders = iWebResourceRequest.getRequestHeaders();
            riflePassBackWebInfoHandler.getClass();
            if (RiflePassBackWebInfoHandler.LIZ(c1548480qHzLJII, c1545410qD2LJIIIIZZ)) {
                RifleAdSettingManager.LIZLLL.getClass();
                C1544470qBW c1544470qBWLIZ = C1515010pQ0.LIZ().LIZ();
                if (c1544470qBWLIZ != null) {
                    iLJIIIZ = c1544470qBWLIZ.LJIIIZ();
                } else {
                    iLJIIIZ = 0;
                }
                if (RiflePassBackWebInfoHandler.LIZJ().size() < iLJIIIZ && !StringsKt__StringsKt.isBlank(strValueOf) && !Intrinsics.areEqual("about:blank", strValueOf) && !StringsKt__StringsJVMKt.endsWith$default(strValueOf, ".js", false, 2, null) && !StringsKt__StringsJVMKt.endsWith$default(strValueOf, ".css", false, 2, null) && (str = requestHeaders.get("Accept")) != null && StringsKt__StringsKt.contains$default((CharSequence) str, (CharSequence) "html", false, 2, (Object) null)) {
                    Lazy lazy = RiflePassBackWebInfoHandler.LJ;
                    KProperty[] kPropertyArr = RiflePassBackWebInfoHandler.LIZ;
                    Map map = (Map) lazy.getValue();
                    String strMd5Hex = DigestUtils.md5Hex(strValueOf);
                    Intrinsics.checkExpressionValueIsNotNull(strMd5Hex, "DigestUtils.md5Hex(url)");
                    map.put(strMd5Hex, requestHeaders);
                }
            }
        }
        return super.shouldInterceptRequest(webView, iWebResourceRequest);
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x025f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:155:0x0261 A[Catch: Exception -> 0x035d, TryCatch #10 {Exception -> 0x035d, blocks: (B:117:0x01e7, B:129:0x022c, B:134:0x0236, B:135:0x023a, B:110:0x01ba, B:112:0x01c2, B:114:0x01d2, B:116:0x01da, B:120:0x0200, B:122:0x0208, B:123:0x0216, B:125:0x021e, B:144:0x0249, B:145:0x024d, B:151:0x0259, B:155:0x0261, B:159:0x026a, B:161:0x026f), top: B:260:0x022c }] */
    /* JADX WARN: Removed duplicated region for block: B:256:0x0128 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e1 A[Catch: Exception -> 0x035b, TryCatch #11 {Exception -> 0x035b, blocks: (B:35:0x00a0, B:37:0x00a4, B:38:0x00aa, B:40:0x00b2, B:47:0x00c3, B:48:0x00ca, B:50:0x00e1, B:52:0x00e5, B:54:0x00ec, B:56:0x00f4, B:57:0x00f8, B:59:0x0107, B:60:0x010b, B:62:0x0115, B:63:0x0119), top: B:261:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0107 A[Catch: Exception -> 0x035b, TryCatch #11 {Exception -> 0x035b, blocks: (B:35:0x00a0, B:37:0x00a4, B:38:0x00aa, B:40:0x00b2, B:47:0x00c3, B:48:0x00ca, B:50:0x00e1, B:52:0x00e5, B:54:0x00ec, B:56:0x00f4, B:57:0x00f8, B:59:0x0107, B:60:0x010b, B:62:0x0115, B:63:0x0119), top: B:261:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0115 A[Catch: Exception -> 0x035b, TryCatch #11 {Exception -> 0x035b, blocks: (B:35:0x00a0, B:37:0x00a4, B:38:0x00aa, B:40:0x00b2, B:47:0x00c3, B:48:0x00ca, B:50:0x00e1, B:52:0x00e5, B:54:0x00ec, B:56:0x00f4, B:57:0x00f8, B:59:0x0107, B:60:0x010b, B:62:0x0115, B:63:0x0119), top: B:261:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0122  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0147  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean LJI(com.bytedance.ies.bullet.core.container.IBulletContainer r30, java.lang.String r31) {
        /*
            Method dump skipped, instructions count: 901
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1544590qBi.LJI(com.bytedance.ies.bullet.core.container.IBulletContainer, java.lang.String):boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x008c A[PHI: r10
      0x008c: PHI (r10v2 java.lang.String) = (r10v1 java.lang.String), (r10v3 java.lang.String) binds: [B:19:0x0071, B:24:0x008a] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // X.C1542570q8S, android.webkit.WebViewClient
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onPageFinished(android.webkit.WebView r22, java.lang.String r23) {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1544590qBi.onPageFinished(android.webkit.WebView, java.lang.String):void");
    }

    public static boolean LJFF(C1544590qBi c1544590qBi, WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
            return c1544590qBi.LJ(str);
        }
        boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(c1544590qBi.getClass().getCanonicalName());
        sb.append("@");
        sb.append(c1544590qBi.hashCode());
        StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
        sb2.append(!zShouldOverrideUrlLoading);
        sb2.append(" url: ");
        sb2.append(str);
        StringBuilderCache.release(sb2);
        if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str)) {
            return true;
        }
        return c1544590qBi.LJ(str);
    }

    @Override // X.C1542570q8S, android.webkit.WebViewClient
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        final String strLIZ;
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageStarted(webView, str, bitmap);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageStarted(webView, str, bitmap);
        }
        try {
            final Context context = (Context) this.b.provideInstance(Context.class);
            if (context != null) {
                RifleAdSettingManager.LIZLLL.getClass();
                C1544470qBW c1544470qBWLIZ = C1515010pQ0.LIZ().LIZ();
                if (c1544470qBWLIZ != null) {
                    strLIZ = c1544470qBWLIZ.LIZ();
                } else {
                    strLIZ = null;
                }
                C1544650qBo.LIZJ.getClass();
                ThreadUtils.LIZIZ().submit(new Runnable() { // from class: X.0qBk
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C1544670qBq c1544670qBq = C1544650qBo.LIZJ;
                        Context context2 = context;
                        c1544670qBq.getClass();
                        SharedPreferences sharedPreferences = C1544650qBo.LIZ;
                        boolean z = false;
                        if (sharedPreferences == null) {
                            sharedPreferences = KevaSpAopHook.getSharedPreferences(context2, "analytics_sp", 0);
                            C1544650qBo.LIZ = sharedPreferences;
                            Intrinsics.checkExpressionValueIsNotNull(sharedPreferences, "context.getSharedPrefere…ticsSP = it\n            }");
                        }
                        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
                        String str2 = strLIZ;
                        if (str2 == null || str2.length() == 0) {
                            z = true;
                        }
                        if (z) {
                            editorEdit.putString("analytics_content_store", "");
                            SharedPrefsEditorCompat.apply(editorEdit);
                            return;
                        }
                        C1561650qdE c1561650qdE = new C1561650qdE(strLIZ);
                        c1561650qdE.LIZJ = true;
                        AbstractC1518490pVc abstractC1518490pVcLIZ = c1561650qdE.LIZ();
                        if (abstractC1518490pVcLIZ != null) {
                            String strLJ = abstractC1518490pVcLIZ.LJ();
                            if (!TextUtils.isEmpty(strLJ)) {
                                C1544650qBo.LIZIZ = strLJ;
                                editorEdit.putString("analytics_content_store", strLJ);
                            }
                        }
                    }
                });
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.RifleAdWebViewClientDelegate", "opagsta7", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00d9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean LJIILL(java.lang.String r9, java.lang.String r10, X.C1548480qHz r11) {
        /*
            Method dump skipped, instructions count: 267
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1544590qBi.LJIILL(java.lang.String, java.lang.String, X.0qHz):boolean");
    }

    public final boolean LJIIJ(String str, boolean z, String str2, SSWebView sSWebView) throws URISyntaxException {
        String stringExtra;
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && Intrinsics.areEqual("intent", str) && !z) {
            try {
                Intent uri = Intent.parseUri(str2, 1);
                if (uri != null && (stringExtra = uri.getStringExtra("browser_fallback_url")) != null && C1531970prM.LIZLLL(stringExtra)) {
                    if (sSWebView != null) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView, stringExtra);
                    }
                    return true;
                }
                return false;
            } catch (URISyntaxException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.RifleAdWebViewClientDelegate", "honejuwint2", "java/net/URISyntaxException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return false;
            }
        }
        return false;
    }

    public static boolean LJIILIIL(Context context, String str, String str2, C01I5 c01i5) throws JSONException {
        String packageName;
        String shortClassName;
        String strLIZLLL;
        String strLIZLLL2;
        String className;
        String className2;
        String string;
        String packageName2;
        String strLIZLLL3;
        if (str2 != null && !StringsKt__StringsKt.isBlank(str2) && str != null && !StringsKt__StringsKt.isBlank(str)) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", str);
            jSONObject.put("scheme", str2);
            jSONObject.put("from", d);
            if (c01i5 != null) {
                jSONObject.put("pattern", c01i5.LIZIZ());
                jSONObject.put("config_type", c01i5.LIZJ());
            }
            try {
                if (Intrinsics.areEqual("intent", str2)) {
                    try {
                        Intent uri = Intent.parseUri(str, 1);
                        if (uri != null) {
                            String shortClassName2 = null;
                            if (context == null) {
                                packageName = null;
                            } else {
                                packageName = context.getPackageName();
                            }
                            if (!TextUtils.isEmpty(packageName)) {
                                if (context == null) {
                                    packageName2 = null;
                                } else {
                                    packageName2 = context.getPackageName();
                                }
                                ComponentName component = uri.getComponent();
                                if (component != null) {
                                    strLIZLLL3 = LIZLLL(component);
                                } else {
                                    strLIZLLL3 = null;
                                }
                                if (Intrinsics.areEqual(packageName2, strLIZLLL3)) {
                                    throw new IllegalStateException("cannot open self page");
                                }
                            }
                            String str3 = uri.getPackage();
                            if (str3 != null && !StringsKt__StringsKt.isBlank(str3)) {
                                jSONObject.put("package", uri.getPackage());
                            }
                            if (uri.getExtras() != null) {
                                Bundle extras = uri.getExtras();
                                if (extras != null) {
                                    string = extras.toString();
                                } else {
                                    string = null;
                                }
                                jSONObject.put(MiPushMessage.KEY_EXTRA, string);
                            }
                            ComponentName component2 = uri.getComponent();
                            if (component2 != null && (className = component2.getClassName()) != null && (!StringsKt__StringsKt.isBlank(className))) {
                                ComponentName component3 = uri.getComponent();
                                if (component3 != null) {
                                    className2 = component3.getClassName();
                                } else {
                                    className2 = null;
                                }
                                jSONObject.put("className", className2);
                            }
                            ComponentName component4 = uri.getComponent();
                            if (component4 != null && (strLIZLLL = LIZLLL(component4)) != null && (!StringsKt__StringsKt.isBlank(strLIZLLL))) {
                                ComponentName component5 = uri.getComponent();
                                if (component5 != null) {
                                    strLIZLLL2 = LIZLLL(component5);
                                } else {
                                    strLIZLLL2 = null;
                                }
                                jSONObject.put("packageName", strLIZLLL2);
                            }
                            ComponentName component6 = uri.getComponent();
                            if (component6 != null && (shortClassName = component6.getShortClassName()) != null && (!StringsKt__StringsKt.isBlank(shortClassName))) {
                                ComponentName component7 = uri.getComponent();
                                if (component7 != null) {
                                    shortClassName2 = component7.getShortClassName();
                                }
                                jSONObject.put("shortClassName", shortClassName2);
                            }
                            String action = uri.getAction();
                            if (action != null && !StringsKt__StringsKt.isBlank(action)) {
                                jSONObject.put("action", uri.getAction());
                            }
                            Set<String> categories = uri.getCategories();
                            if (categories != null && !categories.isEmpty()) {
                                jSONObject.put("categories", uri.getCategories().toString());
                            }
                            String dataString = uri.getDataString();
                            if (dataString != null && !StringsKt__StringsKt.isBlank(dataString)) {
                                jSONObject.put("data", uri.getDataString());
                            }
                            String type = uri.getType();
                            if (type != null && !StringsKt__StringsKt.isBlank(type)) {
                                jSONObject.put("type", uri.getType());
                            }
                            jSONObject.put("flag", uri.getFlags());
                        }
                        IMonitorDepend iMonitorDepend = C1544500qBZ.LIZJ;
                        if (iMonitorDepend != null) {
                            iMonitorDepend.monitorCommonLog("webview_intent_scheme_log", jSONObject);
                        }
                        return false;
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.a.rif.ini2.ad.RifleAdWebViewClientDelegate", "rint2schmo", "java/lang/Exception", ProfileManager.VERSION);
                        jSONObject.put("exception_name", e.getClass().getSimpleName());
                        String message = e.getMessage();
                        if (message == null) {
                            message = "unknown";
                        }
                        jSONObject.put("exception_message", message);
                        IMonitorDepend iMonitorDepend2 = C1544500qBZ.LIZJ;
                        if (iMonitorDepend2 != null) {
                            iMonitorDepend2.monitorCommonLog("webview_intent_scheme_log", jSONObject);
                        }
                        return true;
                    }
                }
            } catch (Throwable th) {
                IMonitorDepend iMonitorDepend3 = C1544500qBZ.LIZJ;
                if (iMonitorDepend3 != null) {
                    iMonitorDepend3.monitorCommonLog("webview_intent_scheme_log", jSONObject);
                }
                throw th;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00b9 A[PHI: r14
      0x00b9: PHI (r14v1 long) = (r14v0 long), (r14v6 long), (r14v6 long) binds: [B:45:0x00b6, B:24:0x004c, B:26:0x0054] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0141  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIIJJI(java.lang.String r23, android.net.Uri r24, java.lang.String r25, boolean r26, java.lang.String r27, com.bytedance.ies.bullet.kit.web.SSWebView r28, com.bytedance.ies.bullet.core.container.IBulletContainer r29) throws java.net.URISyntaxException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 345
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1544590qBi.LJIIJJI(java.lang.String, android.net.Uri, java.lang.String, boolean, java.lang.String, com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.ies.bullet.core.container.IBulletContainer):boolean");
    }
}
