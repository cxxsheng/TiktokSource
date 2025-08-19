package com.bytedance.android.annie.business.web;

import X.C1423610n2a;
import X.C1486200ofX;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.card.base.HybridDomainUtils;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.HoneyCombV11Compat;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.core.model.context.IContextProvider;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig;
import com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXContainerModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes26.dex */
public final class AnnieXLiveWebGlobalConfigService extends BaseWebGlobalConfigService {
    public final Context a;

    public AnnieXLiveWebGlobalConfigService(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebChromeClient createWebChromeClientDelegate(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new AnnieXLiveWebChromeClient(this.a, providerFactory);
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final BulletWebViewClient createWebViewClientDelegate(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new BulletWebViewClient(providerFactory) { // from class: X.0W9j
            public final ContextProviderFactory b;

            {
                Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
                this.b = providerFactory;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final WebResourceResponse shouldInterceptRequest(WebView webView, IWebResourceRequest iWebResourceRequest) {
                Uri url;
                if (IConditionCallKt.fixAnnieResourceLoad()) {
                    if (iWebResourceRequest != null && (url = iWebResourceRequest.getUrl()) != null) {
                        C1537540q0L c1537540q0L = C1537540q0L.LIZ;
                        String string = url.toString();
                        Intrinsics.checkNotNullExpressionValue(string, "it.toString()");
                        WebResourceResponse webResourceResponseLoadResource = c1537540q0L.loadResource(string);
                        if (webResourceResponseLoadResource != null) {
                            return webResourceResponseLoadResource;
                        }
                    }
                    return super.shouldInterceptRequest(webView, iWebResourceRequest);
                }
                return super.shouldInterceptRequest(webView, iWebResourceRequest);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                    return LIZLLL(this, webView, str);
                }
                if (LIZLLL(this, webView, str)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.web.AnnieXLiveWebViewClient", "com_bytedance_android_annie_business_web_AnnieXLiveWebViewClient_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            public final boolean LIZJ(WebView webView, String str) {
                Context context;
                if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                    try {
                        Uri uri = Uri.parse(str);
                        String scheme = uri.getScheme();
                        if (scheme != null && !StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null) && (context = (Context) this.b.provideInstance(Context.class)) != null) {
                            return C839040Wp1.LIZ.LJLJL(context, uri, null, null);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.ann.bu.web.AnnieXLiveWebViewClient", "com_bytedance_android_annie_business_web_AnnieXLiveWebViewClient__shouldOverrideUrlLoading$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                        HybridLogger.INSTANCE.e("AnnieXLiveWebViewClient", String.valueOf(e.getMessage()), null, null);
                    }
                    return super.shouldOverrideUrlLoading(webView, str);
                }
                return super.shouldOverrideUrlLoading(webView, str);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
                WebResourceResponse webResourceResponseLoadResource;
                WebResourceResponse webResourceResponseLoadResource2;
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    if (IConditionCallKt.fixAnnieResourceLoad()) {
                        if (str == null || (webResourceResponseLoadResource2 = C1537540q0L.LIZ.loadResource(str)) == null) {
                            return super.shouldInterceptRequest(webView, str);
                        }
                        return webResourceResponseLoadResource2;
                    }
                    return super.shouldInterceptRequest(webView, str);
                }
                InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequestUrl.getResponse();
                }
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                    throw interceptContextOnShouldInterceptRequestUrl.getException();
                }
                WebView webView2 = interceptContextOnShouldInterceptRequestUrl.getWebView();
                String request = interceptContextOnShouldInterceptRequestUrl.getRequest();
                if (IConditionCallKt.fixAnnieResourceLoad()) {
                    if (request != null && (webResourceResponseLoadResource = C1537540q0L.LIZ.loadResource(request)) != null) {
                        return webResourceResponseLoadResource;
                    }
                    return super.shouldInterceptRequest(webView2, request);
                }
                return super.shouldInterceptRequest(webView2, request);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageStarted(webView, str, bitmap);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
                    super.onPageStarted(webView, str, bitmap);
                }
                if ((webView instanceof InterfaceC822820W9l) && str != null) {
                    ((InterfaceC822820W9l) webView).setSafeUrl(str);
                }
            }

            public static boolean LIZLLL(C822800W9j c822800W9j, WebView webView, String str) {
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    return c822800W9j.LIZJ(webView, str);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c822800W9j.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c822800W9j.hashCode());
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
                return c822800W9j.LIZJ(webView, str);
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebViewLoadUrlInterceptorDelegate createWebViewLoadUrlInterceptorDelegate(final ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new IWebViewLoadUrlInterceptorDelegate() { // from class: com.bytedance.android.annie.business.web.AnnieXLiveWebGlobalConfigService.createWebViewLoadUrlInterceptorDelegate.1
            @Override // com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate
            public final Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, Unit>, Unit> provideWebViewLoadUrlInterceptor() {
                final ContextProviderFactory contextProviderFactory = providerFactory;
                return new Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, ? extends Unit>, Unit>() { // from class: com.bytedance.android.annie.business.web.AnnieXLiveWebGlobalConfigService$createWebViewLoadUrlInterceptorDelegate$1$provideWebViewLoadUrlInterceptor$1
                    {
                        super(4);
                    }

                    @Override // kotlin.jvm.functions.Function4
                    public /* bridge */ /* synthetic */ Unit invoke(WebView webView, String str, Map<String, String> map, Function2<? super String, ? super Map<String, String>, ? extends Unit> function2) {
                        String value;
                        ISchemaData schemaData;
                        String strLIZLLL = str;
                        Map<String, String> map2 = map;
                        Function2<? super String, ? super Map<String, String>, ? extends Unit> resolve = function2;
                        Intrinsics.checkNotNullParameter(webView, "$this$null");
                        Intrinsics.checkNotNullParameter(resolve, "resolve");
                        String str2 = null;
                        if (strLIZLLL != null) {
                            ContextProviderFactory contextProviderFactory2 = contextProviderFactory;
                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                            BulletContext bulletContext = (BulletContext) contextProviderFactory2.provideInstance(BulletContext.class);
                            String str3 = "";
                            if (bulletContext == null || (schemaData = bulletContext.getSchemaData()) == null) {
                                value = "";
                            } else {
                                String value2 = new StringParam(schemaData, "referer", null).getValue();
                                if (value2 == null) {
                                    value2 = "";
                                }
                                value = new StringParam(schemaData, "loader_name", null).getValue();
                                if (value == null) {
                                    value = "";
                                }
                                String value3 = new StringParam(schemaData, "wap_headers", "").getValue();
                                if (value3 != null) {
                                    linkedHashMap.putAll(C1423610n2a.LIZ(strLIZLLL, value3));
                                }
                                str3 = value2;
                            }
                            WebView webView2 = (WebView) contextProviderFactory2.provideInstance(WebView.class);
                            if (webView2 != null) {
                                strLIZLLL = C1486200ofX.LIZLLL(strLIZLLL, webView2, linkedHashMap, str3, value);
                            }
                            str2 = strLIZLLL;
                        }
                        resolve.invoke(str2, map2);
                        return Unit.INSTANCE;
                    }
                };
            }
        };
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final IWebJsBridgeConfig provideWebJsBridgeConfig(ContextProviderFactory providerFactory) {
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        return new BaseWebJsBridgeConfig() { // from class: X.0paX
            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final String bridgeScheme() {
                return "bytedance";
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getIgnoreGeckoSafeHost() {
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getProtectedFunc() {
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getPublicFunc() {
                return null;
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final String jsObjectName() {
                return "ToutiaoJSBridge";
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final List<String> getSafeHost() {
                return (List) HybridDomainUtils.LIZ.getValue();
            }

            @Override // com.bytedance.ies.bullet.kit.web.export.BaseWebJsBridgeConfig, com.bytedance.ies.bullet.kit.web.jsbridge.IWebJsBridgeConfig
            public final Boolean jsBridgeDebug() {
                return Boolean.valueOf(AnnieX.LJII());
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00d3  */
    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.service.base.ICommonConfigService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.Object> getConstants(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r18) {
        /*
            r17 = this;
            java.lang.String r0 = "providerFactory"
            r1 = r18
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r0)
            java.lang.Class<com.bytedance.android.annie.param.AnnieXLiveContext> r0 = com.bytedance.android.annie.param.AnnieXLiveContext.class
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
            r14 = 0
            if (r0 == 0) goto L36
            java.lang.Object r2 = r0.provideInstance()
            com.bytedance.android.annie.param.AnnieXLiveContext r2 = (com.bytedance.android.annie.param.AnnieXLiveContext) r2
        L16:
            X.0qFp<java.lang.Boolean> r8 = com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys.ENABLE_ANNIEX_WEBCAST_GLOBALPROPS_REUSE
            java.lang.Object r0 = r8.LIZ()
            java.lang.String r3 = "ENABLE_ANNIEX_WEBCAST_GLOBALPROPS_REUSE.value"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L38
            if (r2 == 0) goto L38
            java.util.Map r0 = r2.getGlobalProps()
            if (r0 == 0) goto L38
            java.util.Map r0 = r2.getGlobalProps()
            return r0
        L36:
            r2 = r14
            goto L16
        L38:
            java.lang.Class<android.content.Context> r0 = android.content.Context.class
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
            if (r0 == 0) goto Lda
            java.lang.Object r11 = r0.provideInstance()
            android.content.Context r11 = (android.content.Context) r11
        L46:
            java.lang.Class<com.bytedance.ies.bullet.core.BulletContext> r0 = com.bytedance.ies.bullet.core.BulletContext.class
            com.bytedance.ies.bullet.core.model.context.IContextProvider r0 = r1.getProvider(r0)
            if (r0 == 0) goto Ld7
            java.lang.Object r5 = r0.provideInstance()
            com.bytedance.ies.bullet.core.BulletContext r5 = (com.bytedance.ies.bullet.core.BulletContext) r5
        L54:
            if (r2 == 0) goto Ld5
            android.net.Uri r4 = r2.getUri()
            java.lang.String r15 = r2.getBizKey()
            if (r15 != 0) goto L62
        L60:
            java.lang.String r15 = "host"
        L62:
            java.util.List<X.18N8> r0 = X.C18N3.LIZ
            X.18N5 r7 = new X.18N5
            com.bytedance.android.annie.log.LogLevel r6 = com.bytedance.android.annie.log.LogLevel.ERROR
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "url: "
            r1.append(r0)
            r1.append(r4)
            r0 = 46
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "AnnieXLiveWebGlobalConfigService"
            r7.<init>(r0, r6, r14, r1)
            r0 = 1
            X.C18N3.LIZ(r7, r0)
            java.util.LinkedHashMap r9 = new java.util.LinkedHashMap
            r9.<init>()
            java.lang.String r0 = "lynxVersion"
            java.lang.String r1 = ""
            r9.put(r0, r1)
            java.lang.String r0 = "lynx_version"
            r9.put(r0, r1)
            if (r5 == 0) goto Ld3
            java.lang.String r10 = r5.getBid()
        L9d:
            if (r4 == 0) goto Ld1
            java.lang.String r12 = r4.toString()
        La3:
            boolean r0 = X.C1429970nCq.LIZ()
            r13 = r0 ^ 1
            if (r4 == 0) goto Lb7
            java.lang.String r0 = "url"
            java.lang.String r14 = r4.getQueryParameter(r0)
            if (r14 != 0) goto Lb7
            java.lang.String r14 = r4.toString()
        Lb7:
            java.lang.Boolean r16 = java.lang.Boolean.FALSE
            X.C2399221IpJ.LIZ(r9, r10, r11, r12, r13, r14, r15, r16)
            java.lang.Object r0 = r8.LIZ()
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto Ld0
            if (r2 == 0) goto Ld0
            r2.setGlobalProps(r9)
        Ld0:
            return r9
        Ld1:
            r12 = r14
            goto La3
        Ld3:
            r10 = r14
            goto L9d
        Ld5:
            r4 = r14
            goto L60
        Ld7:
            r5 = r14
            goto L54
        Lda:
            r11 = r14
            goto L46
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.business.web.AnnieXLiveWebGlobalConfigService.getConstants(com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):java.util.Map");
    }

    @Override // com.bytedance.ies.bullet.kit.web.service.BaseWebGlobalConfigService, com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService
    public final void applySettings(WebSettings settings, WebView webView, ContextProviderFactory providerFactory) {
        Object objCreateFailure;
        ISchemaModel iSchemaModel;
        BDXContainerModel bDXContainerModel;
        BulletContext bulletContext;
        SchemaModelUnion schemaModelUnion;
        Intrinsics.checkNotNullParameter(settings, "settings");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        super.applySettings(settings, webView, providerFactory);
        try {
            HoneyCombV11Compat.setDisplayZoomControl(webView.getSettings(), false);
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.bu.web.ann48", "app1set1", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1869exceptionOrNullimpl(objCreateFailure);
        settings.setMixedContentMode(2);
        IContextProvider provider = providerFactory.getProvider(BulletContext.class);
        Boolean value = null;
        if (provider != null && (bulletContext = (BulletContext) provider.provideInstance()) != null && (schemaModelUnion = bulletContext.getSchemaModelUnion()) != null) {
            iSchemaModel = schemaModelUnion.LIZIZ;
        } else {
            iSchemaModel = null;
        }
        if ((iSchemaModel instanceof BDXContainerModel) && (bDXContainerModel = (BDXContainerModel) iSchemaModel) != null) {
            BooleanParam booleanParam = bDXContainerModel.LJIIIZ;
            if (booleanParam != null) {
                value = booleanParam.getValue();
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("enableFontScale");
            }
        }
        if (Intrinsics.areEqual(value, Boolean.FALSE)) {
            settings.setTextZoom(100);
        }
        String strLJ = C1486200ofX.LJ(this.a, webView);
        if (strLJ.length() != 0) {
            strLJ = C1486200ofX.LIZIZ(new StringBuilder(strLJ));
        }
        GlobalProxyLancet.com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setUserAgentString(settings, strLJ);
    }
}
