package com.bytedance.android.anniex.web;

import X.C0W9F;
import X.C1512050pLE;
import X.C1514790pPe;
import X.C1517240pTb;
import X.C1520690pZA;
import X.C1520770pZI;
import X.C1521790paw;
import X.C1523140pd7;
import X.C1523160pd9;
import X.C1525470pgs;
import X.C1525590ph4;
import X.C1525620ph7;
import X.C1525850phU;
import X.C1526030phm;
import X.C1526560pid;
import X.C1526940pjF;
import X.C1527120pjX;
import X.C1529640pnb;
import X.C1533150ptG;
import X.C822830W9m;
import X.InterfaceC1498490ozM;
import X.InterfaceC1526260pi9;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.MutableContextWrapper;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Build;
import android.view.View;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.GlobalProxyLancet;
import com.bytedance.android.anniex.ability.GlobalPropsHelper;
import com.bytedance.android.anniex.ability.service.IAnnieXBizPropsProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXContextProvider;
import com.bytedance.android.anniex.ability.service.IAnnieXPropsProvider;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.AnnieXServiceCenter;
import com.bytedance.android.anniex.lite.utils.AnnieXSettings;
import com.bytedance.android.anniex.monitor.AnnieXCardScene;
import com.bytedance.android.anniex.monitor.MonitorManager;
import com.bytedance.android.anniex.monitor.salamander.SLMonitorCompat;
import com.bytedance.android.anniex.web.AnnieXWebKit;
import com.bytedance.android.anniex.web.api.IAnnieXWebLifecycle;
import com.bytedance.android.anniex.web.model.AnnieXWebModel;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.base.IWebBlankCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.util.LollipopV21Compat;
import com.bytedance.forest.model.Response;
import com.bytedance.forest.model.Scene;
import com.bytedance.ies.bullet.base.depend.INetworkDepend;
import com.bytedance.ies.bullet.base.utils.logger.HybridLogger;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.core.BulletEnv;
import com.bytedance.ies.bullet.core.IBulletLifeCycleV2;
import com.bytedance.ies.bullet.core.common.Scenes;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.deprecate.fake.ContainerBidParam;
import com.bytedance.ies.bullet.forest.ForestLoader;
import com.bytedance.ies.bullet.forest.ForestWebInfoHelper;
import com.bytedance.ies.bullet.kit.resourceloader.loader.LoaderUtil;
import com.bytedance.ies.bullet.kit.web.IWebViewLoadUrlInterceptorDelegate;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebEngineGlobalConfig;
import com.bytedance.ies.bullet.kit.web.WebLoadError;
import com.bytedance.ies.bullet.kit.web.export.BulletWebChromeClient;
import com.bytedance.ies.bullet.kit.web.export.BulletWebViewClient;
import com.bytedance.ies.bullet.kit.web.impl.DefaultWebKitDelegate;
import com.bytedance.ies.bullet.kit.web.service.IWebGlobalConfigService;
import com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter;
import com.bytedance.ies.bullet.secure.HybridSecureConfig;
import com.bytedance.ies.bullet.secure.HybridSecureManager;
import com.bytedance.ies.bullet.secure.SccConfig;
import com.bytedance.ies.bullet.service.base.BulletLogger;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.bullet.service.base.IMonitorReportService;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.MonitorConfig;
import com.bytedance.ies.bullet.service.base.api.IServiceToken;
import com.bytedance.ies.bullet.service.base.api.LogLevel;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.settings.IBulletSettingsService;
import com.bytedance.ies.bullet.service.base.settings.MonitorSettingsConfig;
import com.bytedance.ies.bullet.service.base.standard.StandardServiceManager;
import com.bytedance.ies.bullet.service.base.utils.KitType;
import com.bytedance.ies.bullet.service.base.web.IWebKitService;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import com.bytedance.ies.bullet.service.base.web.IWebViewDelegate;
import com.bytedance.ies.bullet.service.monitor.AbsBulletMonitorCallback;
import com.bytedance.ies.bullet.service.monitor.MonitorReportService;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.schema.SchemaModelUnion;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.bytedance.ies.bullet.service.webkit.WebKitService;
import com.bytedance.ies.bullet.web.scc.SccDelegate;
import com.bytedance.ies.security.SecurityServiceImpl;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.sdk.xbridge.cn.platform.web.WebBDXBridge;
import com.bytedance.sdk.xbridge.cn.service.IContainerInstance;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.bytedance.webx.precreate.util.PreCreateUtil;
import com.example.webviewclient_hook_library.WebViewClientUtils;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import com.lynx.tasm.TemplateBundle;
import com.lynx.tasm.base.TraceEvent;
import com.lynx.tasm.resourceprovider.LynxResourceRequest;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.ByteArrayInputStream;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.ALambdaS347S0300000_31;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieXWebKit implements ForestWebInfoHelper {
    public ArgusWebDelegateAdapter A;
    public final ContextProviderFactory B;
    public Long C;
    public Long D;
    public IAnnieXWebLifecycle E;
    public final boolean F;
    public final String a;
    public final WebKitService b;
    public AnnieXWebModel c;
    public C822830W9m d;
    public volatile SSWebView e;
    public final C1525470pgs f;
    public boolean g;
    public final AtomicBoolean h;
    public boolean i;
    public Scenes j;
    public volatile boolean k;
    public WebBDXBridge l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5280m;
    public C1521790paw n;
    public C1514790pPe o;
    public final boolean p;
    public final C1525590ph4 q;
    public Uri r;
    public int s;

    /* renamed from: t, reason: collision with root package name */
    public volatile int f5281t;
    public boolean u;
    public INetworkDepend v;
    public SccConfig w;
    public SccDelegate x;
    public SccConfig.SccLevel y;
    public WebEngineGlobalConfig z;

    public final boolean isCachedView() {
        return false;
    }

    public final ArgusWebDelegateAdapter getArgusAdapter$anniex_release() {
        return this.A;
    }

    public final ContextProviderFactory getContextProviderFactory() {
        return this.B;
    }

    public final AnnieXWebModel getCurrentModel() {
        return this.c;
    }

    public final Uri getCurrentUri() {
        return this.r;
    }

    public final IAnnieXWebLifecycle getPreloadStickLifeCycle() {
        return this.E;
    }

    public final WebBDXBridge getWebBdxBridge() {
        return this.l;
    }

    public final SSWebView getWebView() {
        return this.e;
    }

    public final boolean isFromPreload() {
        return this.f5280m;
    }

    public final Function0<WeakReference<AnnieXWebModel>> getWeakReference() {
        return new ALambdaS862S0100000_31(this, 48);
    }

    public final void goBack() {
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(sSWebView);
        }
    }

    public final boolean canGoBack() {
        if (this.y != SccConfig.SccLevel.SAFE || this.f5281t <= 0) {
            return false;
        }
        return true;
    }

    public final boolean createByPreCreate() {
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            this.f.getClass();
            return PreCreateUtil.isPreCreate(sSWebView);
        }
        return false;
    }

    public final String getSessionId() {
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel != null) {
            return annieXWebModel.d;
        }
        return null;
    }

    public final void flushStatus$anniex_release() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "AnnieXWebKit_flushStatus$anniex_release");
        transmitHandler.post(new Runnable() { // from class: X.0ph8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                AnnieXWebKit annieXWebKit = this.a;
                annieXWebKit.addTagView(annieXWebKit.a);
            }
        });
    }

    public final void reload() {
        Uri uri = this.r;
        if (uri != null) {
            ContextProviderFactory contextProviderFactory = this.B;
            Intrinsics.checkNotNull(contextProviderFactory, "null cannot be cast to non-null type com.bytedance.ies.bullet.core.model.context.ContextProviderFactory");
            loadInner(uri, true, null, contextProviderFactory);
        }
    }

    public final void injectGlobalProps() {
        Map<String, Object> injectData;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("window.injectInitData=");
        Gson gson = new Gson();
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel != null) {
            injectData = annieXWebModel.getInjectData();
        } else {
            injectData = null;
        }
        sb.append(GsonProtectorUtils.toJson(gson, injectData));
        sb.append(';');
        String strRelease = StringBuilderCache.release(sb);
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            sSWebView.evaluateJavascript(strRelease, null);
        }
    }

    public final WebResourceResponse onAdFilter() {
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
        HashMap map = new HashMap();
        map.put("ttweb_adblock", "");
        webResourceResponse.setResponseHeaders(map);
        return webResourceResponse;
    }

    public final void setWebChromeClientDelegate() {
        this.f.b.getWebChromeClientDispatcher().addWebChromeClient(0, new BulletWebChromeClient() { // from class: X.0phD
            @Override // com.bytedance.ies.bullet.service.base.web.WebChromeClientDelegate, android.webkit.WebChromeClient
            public final Bitmap getDefaultVideoPoster() {
                BDXWebKitModel bDXWebKitModel;
                BooleanParam hideSystemVideoPoster;
                SchemaModelUnion schemaModelUnion;
                AnnieXWebModel annieXWebModel = this.a.c;
                ISchemaModel kitModel = null;
                if (annieXWebModel != null && (schemaModelUnion = annieXWebModel.h) != null) {
                    kitModel = schemaModelUnion.getKitModel();
                }
                if ((kitModel instanceof BDXWebKitModel) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null && (hideSystemVideoPoster = bDXWebKitModel.getHideSystemVideoPoster()) != null && Intrinsics.areEqual(hideSystemVideoPoster.getValue(), Boolean.TRUE)) {
                    return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(1, 1, Bitmap.Config.ARGB_8888);
                }
                return super.getDefaultVideoPoster();
            }

            @Override // android.webkit.WebChromeClient
            public final void onProgressChanged(WebView webView, int i) {
                super.onProgressChanged(webView, i);
            }

            @Override // android.webkit.WebChromeClient
            public final void onReceivedTitle(WebView webView, String str) {
                boolean zEnableThirdPartyWebLogic4AnnieX;
                String value;
                InterfaceC1498490ozM interfaceC1498490ozM;
                BDXWebKitModel bDXWebKitModel;
                BooleanParam useWebviewTitle;
                SchemaModelUnion schemaModelUnion;
                SchemaModelUnion schemaModelUnion2;
                ISchemaData iSchemaData;
                if (str != null) {
                    AnnieXWebKit annieXWebKit = this.a;
                    AnnieXWebModel annieXWebModel = annieXWebKit.c;
                    boolean zAreEqual = false;
                    ISchemaModel kitModel = null;
                    if (annieXWebModel != null && (schemaModelUnion2 = annieXWebModel.h) != null && (iSchemaData = schemaModelUnion2.LIZ) != null) {
                        zEnableThirdPartyWebLogic4AnnieX = IConditionCallKt.enableThirdPartyWebLogic4AnnieX(iSchemaData);
                        value = new StringParam(iSchemaData, MiPushMessage.KEY_TITLE, null).getValue();
                    } else {
                        zEnableThirdPartyWebLogic4AnnieX = false;
                        value = null;
                    }
                    AnnieXWebModel annieXWebModel2 = annieXWebKit.c;
                    if (annieXWebModel2 != null && (schemaModelUnion = annieXWebModel2.h) != null) {
                        kitModel = schemaModelUnion.getKitModel();
                    }
                    if ((kitModel instanceof BDXWebKitModel) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null && (useWebviewTitle = bDXWebKitModel.getUseWebviewTitle()) != null) {
                        zAreEqual = Intrinsics.areEqual(useWebviewTitle.getValue(), Boolean.TRUE);
                    }
                    if (zEnableThirdPartyWebLogic4AnnieX || (value == null && zAreEqual)) {
                        ContextProviderFactory contextProviderFactory = annieXWebKit.getContextProviderFactory();
                        if ((contextProviderFactory instanceof ContextProviderFactory) && contextProviderFactory != null && (interfaceC1498490ozM = (InterfaceC1498490ozM) contextProviderFactory.provideInstance(InterfaceC1498490ozM.class)) != null) {
                            interfaceC1498490ozM.setTitle(str);
                        }
                    }
                }
                super.onReceivedTitle(webView, str);
            }
        });
        this.f.b.getWebChromeClientDispatcher().addWebChromeClient(new C1525620ph7());
    }

    public final void buildWebView() {
        INetworkDepend iNetworkDepend;
        Lazy<HybridSecureManager> lazy = HybridSecureManager.LIZJ;
        HybridSecureConfig hybridSecureConfigLIZ = C1517240pTb.LIZ().LIZ(this.a);
        SccConfig sccConfig = null;
        if (hybridSecureConfigLIZ != null) {
            iNetworkDepend = hybridSecureConfigLIZ.LIZJ;
        } else {
            iNetworkDepend = null;
        }
        this.v = iNetworkDepend;
        HybridSecureConfig hybridSecureConfigLIZ2 = C1517240pTb.LIZ().LIZ(this.a);
        if (hybridSecureConfigLIZ2 != null) {
            sccConfig = hybridSecureConfigLIZ2.LIZLLL;
        }
        this.w = sccConfig;
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            String str = this.a;
            String userAgentString = sSWebView.getSettings().getUserAgentString();
            Intrinsics.checkNotNullExpressionValue(userAgentString, "it.settings.userAgentString");
            C1526030phm.LJFF(str, userAgentString);
        }
        WebEngineGlobalConfig webEngineGlobalConfig = new WebEngineGlobalConfig();
        BulletContext bulletContext = new BulletContext();
        bulletContext.setSimpleCard(true);
        bulletContext.setBid(this.a);
        webEngineGlobalConfig.config(bulletContext, CollectionsKt__CollectionsKt.emptyList());
        this.z = webEngineGlobalConfig;
        this.k = true;
    }

    public final void destroy() {
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel != null) {
            annieXWebModel.l.release();
            MonitorManager.LJJJLL(MonitorManager.LIZ, annieXWebModel.d, true, null, KitType.WEB, false, 20);
            MonitorManager.LJJJJZ(annieXWebModel.d);
            ForestLoader.INSTANCE.release(annieXWebModel.d);
            C1527120pjX.LIZ.LIZ(annieXWebModel.d);
        }
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            sSWebView.setWebChromeClient(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_bullet_lancet_SSWebViewLancet_setNoNullWebViewClient_com_bytedance_ies_security_lancet_web_WebViewCSRFLancet_setWebViewClient(sSWebView, new WebViewClient());
            try {
                sSWebView.destroy();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.web.ann19", "des", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        clearContextProvider(this.B, this.a);
        this.f.getClass();
        WebBDXBridge webBDXBridge = this.l;
        if (webBDXBridge != null) {
            webBDXBridge.release();
        }
        WebViewMonitorHelper.getInstance().removeConfig(SSWebView.class.getName());
        this.B.removeAll();
        this.A = null;
    }

    public final void onHide() {
        IBulletLifeCycleV2 iBulletLifeCycleV2;
        C1520690pZA runtimeConfig;
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            sSWebView.onPause();
        }
        IKitViewService iKitViewService = null;
        sendEvent("viewDisappeared", null);
        WebBDXBridge webBDXBridge = this.l;
        if (webBDXBridge != null && (runtimeConfig = webBDXBridge.getRuntimeConfig()) != null) {
            runtimeConfig.LIZ = false;
        }
        BulletLogger.INSTANCE.printCoreLog(getSessionId(), "kitView status:on hide", "XWebKit", LogLevel.I);
        C1514790pPe c1514790pPe = this.o;
        if (c1514790pPe != null && (iBulletLifeCycleV2 = c1514790pPe.LIZ) != null) {
            iBulletLifeCycleV2.onClose();
        }
        C1514790pPe c1514790pPe2 = this.o;
        if (c1514790pPe2 != null) {
            Uri uri = this.r;
            IKitService iKitService = this.b;
            if (iKitService instanceof IKitViewService) {
                iKitViewService = (IKitViewService) iKitService;
            }
            IBulletLifeCycleV2 iBulletLifeCycleV22 = c1514790pPe2.LIZ;
            if (iBulletLifeCycleV22 != null) {
                iBulletLifeCycleV22.onEnterBackground(uri, iKitViewService);
            }
        }
    }

    public final void setAdBlock() {
        ISchemaModel kitModel;
        boolean zAreEqual;
        BulletSettings bulletSettingsProvideBulletSettings;
        List<String> webViewAdBlockList;
        String host;
        Uri uri;
        BDXWebKitModel bDXWebKitModel;
        BooleanParam adBlock;
        SchemaModelUnion schemaModelUnion;
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel != null && (schemaModelUnion = annieXWebModel.h) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if ((kitModel instanceof BDXWebKitModel) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null && (adBlock = bDXWebKitModel.getAdBlock()) != null) {
            zAreEqual = Intrinsics.areEqual(adBlock.getValue(), Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            this.u = true;
            return;
        }
        ISettingService iSettingService = (ISettingService) this.b.getService(ISettingService.class);
        if (iSettingService != null && (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) != null && (webViewAdBlockList = bulletSettingsProvideBulletSettings.getWebViewAdBlockList()) != null) {
            for (Object obj : webViewAdBlockList) {
                AnnieXWebModel annieXWebModel2 = this.c;
                if (annieXWebModel2 != null && (uri = annieXWebModel2.c) != null) {
                    host = uri.getHost();
                } else {
                    host = null;
                }
                if (Intrinsics.areEqual(host, obj)) {
                    this.u = true;
                }
            }
        }
    }

    public final void onShow() {
        IKitViewService iKitViewService;
        IBulletLifeCycleV2 iBulletLifeCycleV2;
        Uri uri;
        if (isCachedView() && this.h.compareAndSet(false, true)) {
            BulletLogger.INSTANCE.printLog("send pageReused event for reused view", LogLevel.I, "XWebKit");
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            AnnieXWebModel annieXWebModel = this.c;
            if (annieXWebModel != null && (uri = annieXWebModel.c) != null) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "uri.queryParameterNames");
                for (String str : queryParameterNames) {
                    jSONObject2.put(str, uri.getQueryParameter(str));
                }
            }
            jSONObject.put("queryItems", jSONObject2);
            sendEvent("pageReused", jSONObject);
        }
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            sSWebView.onResume();
        }
        JSONObject jSONObject3 = new JSONObject();
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("isViewFirstAppeared", this.g);
        jSONObject3.put("data", jSONObject4);
        sendEvent("viewAppeared", jSONObject3);
        this.g = false;
        C1514790pPe c1514790pPe = this.o;
        if (c1514790pPe != null && (iBulletLifeCycleV2 = c1514790pPe.LIZ) != null) {
            iBulletLifeCycleV2.onOpen();
        }
        C1514790pPe c1514790pPe2 = this.o;
        if (c1514790pPe2 != null) {
            Uri uri2 = this.r;
            IKitService iKitService = this.b;
            if (iKitService instanceof IKitViewService) {
                iKitViewService = (IKitViewService) iKitService;
            } else {
                iKitViewService = null;
            }
            IBulletLifeCycleV2 iBulletLifeCycleV22 = c1514790pPe2.LIZ;
            if (iBulletLifeCycleV22 != null) {
                iBulletLifeCycleV22.onEnterForeground(uri2, iKitViewService);
            }
        }
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean delayPreload(BulletContext bulletContext) {
        return C1526560pid.LIZIZ(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIIIZZ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String getResTag(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIIZ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public Scene getSceneType(LynxResourceRequest.LynxResourceType lynxResourceType) {
        return C1526560pid.LJIIJ(lynxResourceType);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean hasGeckoModelInfo(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIILJJIL(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String preloadScope(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJIIZILJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String sessionID(BulletContext bulletContext) {
        return C1526560pid.LJIJI(bulletContext);
    }

    public final void setViewScene$anniex_release(Scenes scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.j = scene;
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(BulletContext bulletContext) {
        return C1526560pid.LJIL(bulletContext);
    }

    public final void dealWithPreload(IAnnieXWebLifecycle iAnnieXWebLifecycle) {
        if (iAnnieXWebLifecycle instanceof InterfaceC1526260pi9) {
            this.E = iAnnieXWebLifecycle;
            this.f5280m = true;
        }
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean delayPreload(Uri uri) {
        return C1526560pid.LIZ(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(Uri uri) {
        return C1526560pid.LJFF(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public C1529640pnb<TemplateBundle> getTemplateBundleResponse(Response response) {
        Intrinsics.checkNotNullParameter(response, "response");
        return C1526560pid.LJIIJJI(response);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean hasGeckoModelInfo(BulletContext bulletContext) {
        return C1526560pid.LJIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String preloadScope(BulletContext bulletContext) {
        return C1526560pid.LJIILLIIL(bulletContext);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String sessionID(IServiceToken iServiceToken) {
        return C1526560pid.LJIJJ(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(Uri uri) {
        return C1526560pid.LJIJJLI(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean delayPreload(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LIZJ(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(BulletContext bulletContext) {
        return C1526560pid.LJI(bulletContext);
    }

    public final SSWebView getPreCreateWebView(Context context) {
        if (this.e != null) {
            SSWebView sSWebView = this.e;
            Intrinsics.checkNotNull(sSWebView, "null cannot be cast to non-null type com.bytedance.ies.bullet.kit.web.SSWebView");
            return sSWebView;
        }
        this.e = this.f.LIZ(context);
        return this.e;
    }

    public final IWebViewLoadUrlInterceptorDelegate getUrlInterceptorDelegate(ContextProviderFactory contextProviderFactory) {
        String str;
        IWebGlobalConfigService iWebGlobalConfigService;
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel == null || (str = annieXWebModel.a) == null || (iWebGlobalConfigService = (IWebGlobalConfigService) ServiceCenter.Companion.instance().get(str, IWebGlobalConfigService.class)) == null) {
            return null;
        }
        return iWebGlobalConfigService.createWebViewLoadUrlInterceptorDelegate(contextProviderFactory);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean hasGeckoModelInfo(IServiceToken iServiceToken) {
        return C1526560pid.LJIILIIL(this, iServiceToken);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String preloadScope(Uri uri) {
        return C1526560pid.LJIILL(uri);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(SchemaModelUnion schemaModelUnion) {
        return C1526560pid.LJJI(schemaModelUnion);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public String forestDownloadEngine(IServiceToken iServiceToken) {
        return C1526560pid.LJII(this, iServiceToken);
    }

    public final IAnnieXContextProvider getContextProvider(String str) {
        Lazy lazy = AnnieXSettings.LIZ;
        if (AnnieXSettings.LIZIZ()) {
            AnnieXServiceCenter.LIZ.getClass();
            return (IAnnieXContextProvider) AnnieXServiceCenter.LIZLLL(IAnnieXContextProvider.class, str);
        }
        AnnieX.INSTANCE.getClass();
        IAnnieXContextProvider iAnnieXContextProvider = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, str);
        if (iAnnieXContextProvider != null) {
            return iAnnieXContextProvider;
        }
        return (IAnnieXContextProvider) ServiceCenter.Companion.instance().get(str, IAnnieXContextProvider.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0029 A[PHI: r1 r3
      0x0029: PHI (r1v1 com.bytedance.ies.bullet.service.schema.SchemaModelUnion) = 
      (r1v3 com.bytedance.ies.bullet.service.schema.SchemaModelUnion)
      (r1v4 com.bytedance.ies.bullet.service.schema.SchemaModelUnion)
     binds: [B:10:0x0011, B:8:0x000d] A[DONT_GENERATE, DONT_INLINE]
      0x0029: PHI (r3v0 java.lang.String) = (r3v2 java.lang.String), (r3v3 java.lang.String) binds: [B:10:0x0011, B:8:0x000d] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void performForestDelayPreload(android.net.Uri r9) {
        /*
            r8 = this;
            r2 = r9
            if (r2 != 0) goto L4
            return
        L4:
            com.bytedance.android.anniex.web.model.AnnieXWebModel r0 = r8.c
            r6 = 0
            if (r0 == 0) goto L2c
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r1 = r0.h
            java.lang.String r3 = r0.d
            if (r3 != 0) goto L29
        Lf:
            java.lang.String r3 = ""
            if (r0 != 0) goto L29
            r4 = r6
        L14:
            com.bytedance.forest.model.PreloadType r5 = com.bytedance.forest.model.PreloadType.WEB
            com.bytedance.ies.bullet.kit.web.SSWebView r0 = r8.e
            if (r0 == 0) goto L24
            android.webkit.WebSettings r0 = r0.getSettings()
            if (r0 == 0) goto L24
            java.lang.String r6 = r0.getUserAgentString()
        L24:
            r7 = 1
            X.C1525550ph0.LIZIZ(r1, r2, r3, r4, r5, r6, r7)
            return
        L29:
            java.lang.String r4 = r0.a
            goto L14
        L2c:
            r1 = r6
            goto Lf
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.web.AnnieXWebKit.performForestDelayPreload(android.net.Uri):void");
    }

    public final void setLongClickable(WebView webView) {
        ISchemaModel kitModel;
        BDXWebKitModel bDXWebKitModel;
        boolean zBooleanValue;
        SchemaModelUnion schemaModelUnion;
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel != null && (schemaModelUnion = annieXWebModel.h) != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        if ((kitModel instanceof BDXWebKitModel) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null) {
            Boolean value = bDXWebKitModel.getDisableSaveImage().getValue();
            if (value != null) {
                zBooleanValue = value.booleanValue();
            } else {
                zBooleanValue = false;
            }
            webView.setLongClickable(!zBooleanValue);
            if (zBooleanValue) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnLongClickListener(webView, null);
            }
        }
    }

    public final void setSccDelegate(SSWebView sSWebView) {
        SccConfig sccConfig;
        JsonObject jsonObjectLJII;
        INetworkDepend iNetworkDepend;
        if (!this.b.isTTWeb() && (sccConfig = this.w) != null && (jsonObjectLJII = sccConfig.LJII()) != null && (iNetworkDepend = this.v) != null) {
            SccDelegate sccDelegate = new SccDelegate(jsonObjectLJII, iNetworkDepend);
            this.x = sccDelegate;
            sSWebView.setSccDelegate$anniex_release(sccDelegate);
        }
    }

    public final void setWebParams(WebView webView) {
        BDXWebKitModel bDXWebKitModel;
        SchemaModelUnion schemaModelUnion;
        AnnieXWebModel annieXWebModel = this.c;
        ISchemaModel kitModel = null;
        if (annieXWebModel != null && (schemaModelUnion = annieXWebModel.h) != null) {
            kitModel = schemaModelUnion.getKitModel();
        }
        if ((kitModel instanceof BDXWebKitModel) && (bDXWebKitModel = (BDXWebKitModel) kitModel) != null) {
            StringParam stringParam = bDXWebKitModel.LJIIZILJ;
            if (stringParam != null) {
                if (stringParam.getValue() != null) {
                    return;
                }
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("webBgColor");
            }
        }
        webView.setBackgroundColor(0);
    }

    public final void updateGlobalProps(Map<String, ? extends Object> map) {
        Map<String, ? extends Object> globalProps;
        Map<String, Object> globalProps2;
        Map<String, Object> injectData;
        if (map != null) {
            AnnieXWebModel annieXWebModel = this.c;
            if (annieXWebModel != null && (injectData = annieXWebModel.getInjectData()) != null) {
                injectData.putAll(map);
            }
            AnnieXWebModel annieXWebModel2 = this.c;
            if (annieXWebModel2 != null && (globalProps2 = annieXWebModel2.getGlobalProps()) != null) {
                globalProps2.putAll(map);
            }
        }
        AnnieXWebModel annieXWebModel3 = this.c;
        if (annieXWebModel3 != null && (globalProps = annieXWebModel3.getGlobalProps()) != null) {
            this.q.updateGlobalProps(globalProps);
        }
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            this.q.injectGlobalProps(sSWebView);
        }
    }

    @Override // com.bytedance.ies.bullet.forest.ForestInfoHelper
    public boolean useForest(IServiceToken iServiceToken) {
        return C1526560pid.LJJ(this, iServiceToken);
    }

    public final void createWebView(Context context) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(context, "context");
        this.C = Long.valueOf(System.currentTimeMillis());
        if (this.k) {
            return;
        }
        SSWebView preCreateWebView = getPreCreateWebView(context);
        if (preCreateWebView != null) {
            if (IConditionCallKt.enableAnnieXWebKitKeyboardFix()) {
                try {
                    preCreateWebView.setFocusable(true);
                    preCreateWebView.setFocusableInTouchMode(true);
                    objCreateFailure = Unit.INSTANCE;
                    Result.m1866constructorimpl(objCreateFailure);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.web.ann19", "cwev", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
                Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
                if (thM1869exceptionOrNullimpl != null) {
                    HybridLogger hybridLogger = HybridLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("setFocusable error...message is ");
                    sb.append(thM1869exceptionOrNullimpl.getMessage());
                    hybridLogger.e("XWebKit", StringBuilderCache.release(sb), null, null);
                }
            }
            LollipopV21Compat.setAcceptThirdPartyCookies(preCreateWebView, true);
        }
        buildWebView();
        this.D = Long.valueOf(System.currentTimeMillis());
    }

    public final WebResourceResponse onAdFilter(WebResourceRequest webResourceRequest) {
        Map<String, String> requestHeaders;
        if (webResourceRequest == null || (requestHeaders = webResourceRequest.getRequestHeaders()) == null || !requestHeaders.containsKey("ttweb_adblock") || !Intrinsics.areEqual(requestHeaders.get("ttweb_adblock"), "true")) {
            return null;
        }
        WebResourceResponse webResourceResponse = new WebResourceResponse("text/plain", "UTF-8", new ByteArrayInputStream(new byte[0]));
        HashMap map = new HashMap();
        map.put("ttweb_adblock", "");
        webResourceResponse.setResponseHeaders(map);
        return webResourceResponse;
    }

    public final void setClientListbyGlobalConfig(Context context) {
        ISchemaData iSchemaData;
        SchemaModelUnion schemaModelUnion;
        BulletContext bulletContext = new BulletContext();
        bulletContext.setSimpleCard(false);
        bulletContext.setBid(this.a);
        AnnieXWebModel annieXWebModel = this.c;
        String str = null;
        if (annieXWebModel != null && (schemaModelUnion = annieXWebModel.h) != null) {
            iSchemaData = schemaModelUnion.LIZ;
        } else {
            iSchemaData = null;
        }
        bulletContext.setSchemaData(iSchemaData);
        AnnieXWebModel annieXWebModel2 = this.c;
        if (annieXWebModel2 != null) {
            str = annieXWebModel2.d;
        }
        bulletContext.setSessionId(String.valueOf(str));
        bulletContext.setContext(context);
        this.B.registerHolder(BulletContext.class, bulletContext);
        IWebGlobalConfigService iWebGlobalConfigService = (IWebGlobalConfigService) ServiceCenter.Companion.instance().get(this.a, IWebGlobalConfigService.class);
        if (iWebGlobalConfigService != null) {
            IWebViewDelegate iWebViewDelegate = this.f.b;
            BulletWebViewClient bulletWebViewClientCreateWebViewClientDelegate = iWebGlobalConfigService.createWebViewClientDelegate(this.B);
            if (bulletWebViewClientCreateWebViewClientDelegate != null) {
                iWebViewDelegate.getWebViewClientDispatcher().addWebViewClient(bulletWebViewClientCreateWebViewClientDelegate);
            }
            BulletWebChromeClient bulletWebChromeClientCreateWebChromeClientDelegate = iWebGlobalConfigService.createWebChromeClientDelegate(this.B);
            if (bulletWebChromeClientCreateWebChromeClientDelegate != null) {
                iWebViewDelegate.getWebChromeClientDispatcher().addWebChromeClient(bulletWebChromeClientCreateWebChromeClientDelegate);
            }
        }
    }

    public final void startNavigation(WebView webView) {
        SchemaModelUnion schemaModelUnion;
        ISchemaData iSchemaData;
        InterfaceC1498490ozM interfaceC1498490ozM;
        boolean z = true;
        if (webView != null) {
            int currentIndex = webView.copyBackForwardList().getCurrentIndex();
            if (currentIndex > this.s) {
                this.f5281t++;
            } else {
                this.f5281t--;
            }
            this.s = currentIndex;
        }
        AnnieXWebModel annieXWebModel = this.c;
        if (annieXWebModel != null && (schemaModelUnion = annieXWebModel.h) != null && (iSchemaData = schemaModelUnion.LIZ) != null && Intrinsics.areEqual(new BooleanParam(iSchemaData, "show_closeall", Boolean.valueOf(IConditionCallKt.enableThirdPartyWebLogic4AnnieX(iSchemaData))).getValue(), Boolean.TRUE)) {
            ContextProviderFactory contextProviderFactory = this.B;
            if ((contextProviderFactory instanceof ContextProviderFactory) && contextProviderFactory != null && (interfaceC1498490ozM = (InterfaceC1498490ozM) contextProviderFactory.provideInstance(InterfaceC1498490ozM.class)) != null) {
                if (this.f5281t == 0) {
                    z = false;
                }
                interfaceC1498490ozM.LIZJ(z);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x0046, code lost:
    
        if (X.C1157600g7X.LIZ[r7.j.ordinal()] != 1) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0048, code lost:
    
        r5 = "annieX_card";
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x004c, code lost:
    
        if (r7.f5280m == false) goto L40;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x004e, code lost:
    
        r2 = "engine";
     */
    /* JADX WARN: Code restructure failed: missing block: B:27:0x0050, code lost:
    
        r0 = r7.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x0052, code lost:
    
        if (r0 == null) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0054, code lost:
    
        r1 = r0.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x005e, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r1, "AnnieXCard") == false) goto L35;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0060, code lost:
    
        new java.lang.StringBuilder();
        r3.setText(O.O.C(r5, "_web_", r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x006c, code lost:
    
        com.bytedance.ies.bullet.core.BulletEnv.Companion.getInstance();
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0071, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0072, code lost:
    
        new java.lang.StringBuilder();
        r0 = r7.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0079, code lost:
    
        if (r0 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x007b, code lost:
    
        r4 = r0.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x007d, code lost:
    
        r3.setText(O.O.C(r5, "_web_", r4, '_', r2));
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x008b, code lost:
    
        r1 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x008d, code lost:
    
        r2 = "";
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0090, code lost:
    
        r5 = O.O.C("annieX_card_", r7.j.getTag());
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void addTagView(java.lang.String r8) throws android.content.res.Resources.NotFoundException {
        /*
            r7 = this;
            com.bytedance.ies.bullet.kit.web.SSWebView r6 = r7.e
            if (r6 == 0) goto L71
            com.bytedance.ies.bullet.core.common.DebugInfo r2 = com.bytedance.ies.bullet.core.common.DebugConfig.LIZ(r8)
            com.bytedance.ies.bullet.core.BulletEnv$Companion r1 = com.bytedance.ies.bullet.core.BulletEnv.Companion
            com.bytedance.ies.bullet.core.BulletEnv r0 = r1.getInstance()
            boolean r0 = r0.LIZ
            r5 = 1
            if (r0 == 0) goto Lde
            com.bytedance.ies.bullet.core.BulletEnv r0 = r1.getInstance()
            boolean r0 = r0.LIZIZ
            if (r0 == 0) goto Lde
            boolean r0 = r2.getShowDebugTagView()
            if (r0 == 0) goto Lde
            r0 = 1
            r4 = 0
            if (r0 == 0) goto Lde
            if (r2 == 0) goto Lde
            int r2 = r6.getChildCount()
            r1 = 1
        L2c:
            if (r1 >= r2) goto La2
            android.view.View r3 = r6.getChildAt(r1)
            if (r3 == 0) goto L9f
            boolean r0 = r3 instanceof com.bytedance.ies.bullet.ui.common.DebugTagTextView
            if (r0 == 0) goto L9d
            android.widget.TextView r3 = (android.widget.TextView) r3
        L3a:
            if (r3 == 0) goto L9f
        L3c:
            com.bytedance.ies.bullet.core.common.Scenes r0 = r7.j
            int[] r1 = X.C1157600g7X.LIZ
            int r0 = r0.ordinal()
            r0 = r1[r0]
            if (r0 != r5) goto L90
            java.lang.String r5 = "annieX_card"
        L4a:
            boolean r0 = r7.f5280m
            if (r0 == 0) goto L8d
            java.lang.String r2 = "engine"
        L50:
            com.bytedance.android.anniex.web.model.AnnieXWebModel r0 = r7.c
            if (r0 == 0) goto L8b
            java.lang.String r1 = r0.i
        L56:
            java.lang.String r0 = "AnnieXCard"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r1 = "_web_"
            if (r0 == 0) goto L72
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r0 = O.O.C(r5, r1, r2)
            r3.setText(r0)
        L6c:
            com.bytedance.ies.bullet.core.BulletEnv$Companion r0 = com.bytedance.ies.bullet.core.BulletEnv.Companion
            r0.getInstance()
        L71:
            return
        L72:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            com.bytedance.android.anniex.web.model.AnnieXWebModel r0 = r7.c
            if (r0 == 0) goto L7d
            java.lang.String r4 = r0.i
        L7d:
            r0 = 95
            java.lang.Character r0 = java.lang.Character.valueOf(r0)
            java.lang.String r0 = O.O.C(r5, r1, r4, r0, r2)
            r3.setText(r0)
            goto L6c
        L8b:
            r1 = r4
            goto L56
        L8d:
            java.lang.String r2 = ""
            goto L50
        L90:
            java.lang.String r1 = "annieX_card_"
            com.bytedance.ies.bullet.core.common.Scenes r0 = r7.j
            java.lang.String r0 = r0.getTag()
            java.lang.String r5 = O.O.C(r1, r0)
            goto L4a
        L9d:
            r3 = r4
            goto L3a
        L9f:
            int r1 = r1 + 1
            goto L2c
        La2:
            android.content.Context r0 = r6.getContext()
            android.view.LayoutInflater r1 = android.view.LayoutInflater.from(r0)
            r0 = 2131559870(0x7f0d05be, float:1.8745096E38)
            android.view.View r3 = r1.inflate(r0, r4)
            boolean r0 = r3 instanceof com.bytedance.ies.bullet.ui.common.DebugTagTextView
            if (r0 == 0) goto Ldc
            android.widget.TextView r3 = (android.widget.TextView) r3
        Lb7:
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r0 = -2
            r2.<init>(r0, r0)
            r0 = 8388691(0x800053, float:1.175506E-38)
            r2.gravity = r0
            android.content.Context r0 = r6.getContext()
            android.content.res.Resources r1 = r0.getResources()
            r0 = 2131165762(0x7f070242, float:1.794575E38)
            int r0 = r1.getDimensionPixelSize(r0)
            r2.leftMargin = r0
            r2.bottomMargin = r0
            r6.addView(r3, r2)
            if (r3 == 0) goto L71
            goto L3c
        Ldc:
            r3 = r4
            goto Lb7
        Lde:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.web.AnnieXWebKit.addTagView(java.lang.String):void");
    }

    public final void clearContextProvider(ContextProviderFactory contextProviderFactory, String str) {
        IAnnieXContextProvider iAnnieXContextProvider;
        AnnieX.INSTANCE.getClass();
        IAnnieXContextProvider iAnnieXContextProvider2 = (IAnnieXContextProvider) AnnieX.LJI(IAnnieXContextProvider.class, str);
        if (iAnnieXContextProvider2 != null) {
            iAnnieXContextProvider2.LJIIIIZZ(contextProviderFactory, str);
        }
        Lazy lazy = AnnieXSettings.LIZ;
        if (!AnnieXSettings.LIZIZ() && (iAnnieXContextProvider = (IAnnieXContextProvider) ServiceCenter.Companion.instance().get(str, IAnnieXContextProvider.class)) != null) {
            iAnnieXContextProvider.LJIIIIZZ(contextProviderFactory, str);
        }
    }

    public final boolean isJsSdkEnable(MonitorConfig monitorConfig, AnnieXWebModel annieXWebModel) {
        MonitorSettingsConfig monitorSettingsConfig;
        String[] strArrLJ;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        if (iBulletSettingsService != null && (monitorSettingsConfig = (MonitorSettingsConfig) iBulletSettingsService.obtainSettings(MonitorSettingsConfig.class)) != null && (strArrLJ = monitorSettingsConfig.LJ()) != null) {
            for (String str : strArrLJ) {
                if (StringsKt__StringsKt.contains$default((CharSequence) annieXWebModel.b, (CharSequence) str, false, 2, (Object) null)) {
                    return false;
                }
            }
        }
        return monitorConfig.getInjectBrowser();
    }

    public final void onViewCreate(WebView webView, AnnieXWebModel annieXWebModel) {
        SchemaModelUnion schemaModelUnion = annieXWebModel.h;
        if (schemaModelUnion != null) {
            Integer value = new UIColorParam(schemaModelUnion.LIZ, "content_bg_color", null).getValue();
            Integer value2 = new UIColorParam(schemaModelUnion.LIZ, "web_bg_color", null).getValue();
            if (value != null) {
                webView.setBackgroundColor(value.intValue());
            }
            if (value2 != null) {
                webView.setBackgroundColor(value2.intValue());
            }
        }
    }

    public final void setWebViewClient(final String str, final IAnnieXWebLifecycle iAnnieXWebLifecycle) {
        this.f.b.getWebViewClientDispatcher().addWebViewClient(0, new BulletWebViewClient() { // from class: X.0phF
            public boolean b;

            @Override // android.webkit.WebViewClient
            public final void onPageCommitVisible(WebView webView, String str2) {
                super.onPageCommitVisible(webView, str2);
                SSWebView sSWebView = this.c.e;
                if (sSWebView != null) {
                    sSWebView.setPageCommitVisibleUrl(str2);
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onLoadResource(WebView webView, String str2) {
                WebBDXBridge webBdxBridge;
                super.onLoadResource(webView, str2);
                if (str2 != null && (webBdxBridge = this.c.getWebBdxBridge()) != null) {
                    webBdxBridge.onLoadResource(str2);
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
                BulletLogger.INSTANCE.printLog("onRenderProcessGone: detail=" + renderProcessGoneDetail, LogLevel.I, "XWebKit");
                super.onRenderProcessGone(webView, renderProcessGoneDetail);
                return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
            }

            public final boolean LJ(WebView webView, String str2) {
                ArgusWebDelegateAdapter argusAdapter$anniex_release;
                SccDelegate sccDelegate;
                if (str2 != null && (sccDelegate = this.c.x) != null) {
                    sccDelegate.LIZ(str2);
                }
                WebBDXBridge webBdxBridge = this.c.getWebBdxBridge();
                if (webBdxBridge != null) {
                    webBdxBridge.shouldOverrideUrlLoading(str2);
                }
                if (webView != null && (argusAdapter$anniex_release = this.c.getArgusAdapter$anniex_release()) != null && argusAdapter$anniex_release.LJ(webView, str2)) {
                    return true;
                }
                return super.shouldOverrideUrlLoading(webView, str2);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final boolean shouldOverrideUrlLoading(WebView webView, String str2) {
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewLancet)) {
                    return LJFF(this, webView, str2);
                }
                if (LJFF(this, webView, str2)) {
                    return true;
                }
                try {
                    return SecurityServiceImpl.LJIIIIZZ().businessLegacyMonitorProcessor().shouldOverrideUrlLoading(webView, str2);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ann1.web.AnnieXWebKit$setWebViewClient$webViewClient$1", "com_bytedance_android_anniex_web_AnnieXWebKit$setWebViewClient$webViewClient$1_com_ss_android_ugc_aweme_security_web_WebviewLancet_shouldOverrideUrlLoading", "java/lang/Throwable", ProfileManager.VERSION);
                    return false;
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageFinished(WebView webView, String str2) throws Resources.NotFoundException {
                C822830W9m c822830W9m;
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageFinished(webView, str2);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                    super.onPageFinished(webView, str2);
                }
                AnnieXWebModel annieXWebModel = this.c.c;
                if (annieXWebModel != null) {
                    MonitorManager monitorManager = MonitorManager.LIZ;
                    String str3 = annieXWebModel.d;
                    monitorManager.getClass();
                    MonitorManager.LJJJJIZL(str3);
                }
                if (Build.VERSION.SDK_INT <= 28) {
                    this.c.injectGlobalProps();
                }
                if (str2 != null && (c822830W9m = this.c.d) != null) {
                    c822830W9m.LIZ.onLoadFinish();
                }
                if (!this.b && !this.c.i) {
                    IAnnieXWebLifecycle iAnnieXWebLifecycle2 = iAnnieXWebLifecycle;
                    if (iAnnieXWebLifecycle2 != null) {
                        iAnnieXWebLifecycle2.onLoadUriSuccess(str2, webView);
                    }
                    if (!this.c.isFromPreload()) {
                        AnnieXWebKit annieXWebKit = this.c;
                        annieXWebKit.addTagView(annieXWebKit.a);
                    }
                    this.c.i = true;
                }
                this.b = false;
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, String str2) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    return LIZLLL(webView, str2);
                }
                InterceptContext<String, WebResourceResponse> interceptContextOnShouldInterceptRequestUrl = NetWorkMonitorManager.instance.onShouldInterceptRequestUrl(new InterceptContext<>(str2, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequestUrl.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequestUrl.getResponse();
                }
                if (interceptContextOnShouldInterceptRequestUrl.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequestUrl.getException() != null) {
                    throw interceptContextOnShouldInterceptRequestUrl.getException();
                }
                return LIZLLL(interceptContextOnShouldInterceptRequestUrl.getWebView(), interceptContextOnShouldInterceptRequestUrl.getRequest());
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate
            public final boolean shouldOverrideUrlLoading(WebView webView, IWebResourceRequest iWebResourceRequest) {
                Boolean boolValueOf;
                String string;
                SccDelegate sccDelegate;
                C822830W9m c822830W9m;
                if (iWebResourceRequest != null) {
                    Uri url = iWebResourceRequest.getUrl();
                    if (url != null && (c822830W9m = this.c.d) != null) {
                        String string2 = url.toString();
                        Intrinsics.checkNotNullExpressionValue(string2, "it.toString()");
                        c822830W9m.LIZ.LIZLLL(string2);
                    }
                    Uri url2 = iWebResourceRequest.getUrl();
                    if (url2 != null && (string = url2.toString()) != null && (sccDelegate = this.c.x) != null) {
                        sccDelegate.LIZ(string);
                    }
                }
                if (webView != null) {
                    ArgusWebDelegateAdapter argusAdapter$anniex_release = this.c.getArgusAdapter$anniex_release();
                    if (argusAdapter$anniex_release != null) {
                        boolValueOf = Boolean.valueOf(argusAdapter$anniex_release.LIZLLL(webView, iWebResourceRequest));
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        return true;
                    }
                }
                return super.shouldOverrideUrlLoading(webView, iWebResourceRequest);
            }

            /* JADX WARN: Removed duplicated region for block: B:44:0x0077  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.webkit.WebResourceResponse LIZLLL(android.webkit.WebView r10, java.lang.String r11) throws java.lang.Throwable {
                /*
                    r9 = this;
                    r2 = 1
                    r5 = 0
                    r4 = r11
                    if (r4 == 0) goto Lbf
                    int r0 = r4.length()
                    if (r0 == 0) goto Lbf
                    r1 = 0
                    if (r4 == 0) goto L49
                    com.bytedance.android.anniex.web.AnnieXWebKit r0 = r9.c
                    com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter r0 = r0.getArgusAdapter$anniex_release()
                    if (r0 == 0) goto L49
                    X.0peb r2 = r0.LJII(r4, r1, r5, r2)
                    if (r2 == 0) goto L49
                    com.bytedance.android.anniex.web.AnnieXWebKit r3 = r9.c
                    android.webkit.WebResourceResponse r0 = r2.LIZIZ
                    if (r0 != 0) goto L38
                    java.lang.Boolean r2 = r2.LJI()
                    java.lang.Boolean r0 = java.lang.Boolean.TRUE
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r2, r0)
                    if (r0 == 0) goto L49
                    com.bytedance.ies.bullet.web.scc.SccDelegate r0 = r3.x
                    if (r0 == 0) goto L39
                    android.webkit.WebResourceResponse r0 = r0.LIZIZ(r4)
                    if (r0 == 0) goto L39
                L38:
                    return r0
                L39:
                    boolean r0 = r3.u
                    if (r0 == 0) goto L44
                    android.webkit.WebResourceResponse r0 = r3.onAdFilter()
                L41:
                    if (r0 == 0) goto L49
                    return r0
                L44:
                    android.webkit.WebResourceResponse r0 = super.shouldInterceptRequest(r10, r4)
                    goto L41
                L49:
                    com.bytedance.android.anniex.web.AnnieXWebKit r0 = r9.c
                    com.bytedance.android.anniex.web.model.AnnieXWebModel r0 = r0.c
                    if (r0 == 0) goto L57
                    com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r0.h
                    if (r0 == 0) goto L57
                    com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r0.getKitModel()
                L57:
                    boolean r0 = r1 instanceof com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel
                    if (r0 == 0) goto L71
                    com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel r1 = (com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel) r1
                    if (r1 == 0) goto L71
                    com.bytedance.ies.bullet.service.sdk.param.BooleanParam r0 = r1.LJIL
                    if (r0 == 0) goto Lac
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    if (r0 == 0) goto L71
                    boolean r0 = r0.booleanValue()
                    if (r0 != 0) goto Lbf
                L71:
                    com.bytedance.android.anniex.web.AnnieXWebKit r0 = r9.c
                    com.bytedance.android.anniex.web.model.AnnieXWebModel r2 = r0.c
                    if (r2 == 0) goto Lb2
                    X.0pgs r3 = r0.f
                    r3.getClass()
                    java.lang.String r0 = "url"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
                    android.net.Uri r0 = android.net.Uri.parse(r4)
                    boolean r0 = r0.isHierarchical()
                    if (r0 == 0) goto Lb2
                    com.bytedance.ies.bullet.service.schema.SchemaModelUnion r8 = r2.h
                    r6 = 0
                    r7 = r6
                    kotlin.Pair r1 = r3.canInterceptByForest(r4, r5, r6, r7, r8)
                    java.lang.Object r0 = r1.getFirst()
                    java.lang.Boolean r0 = (java.lang.Boolean) r0
                    r0.booleanValue()
                    java.lang.Object r0 = r1.getSecond()
                    com.bytedance.forest.model.Scene r0 = (com.bytedance.forest.model.Scene) r0
                    X.C1526560pid.LJJI(r8)
                    android.webkit.WebResourceResponse r0 = X.C1525470pgs.LIZIZ(r3, r4, r0, r5, r2)
                    if (r0 == 0) goto Lb2
                    return r0
                Lac:
                    java.lang.String r0 = "skipIntercept"
                    kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
                    goto L71
                Lb2:
                    com.bytedance.android.anniex.web.AnnieXWebKit r0 = r9.c
                    com.bytedance.ies.bullet.web.scc.SccDelegate r0 = r0.x
                    if (r0 == 0) goto Lbf
                    android.webkit.WebResourceResponse r0 = r0.LIZIZ(r4)
                    if (r0 == 0) goto Lbf
                    return r0
                Lbf:
                    com.bytedance.android.anniex.web.AnnieXWebKit r1 = r9.c
                    boolean r0 = r1.u
                    if (r0 == 0) goto Lca
                    android.webkit.WebResourceResponse r0 = r1.onAdFilter()
                    return r0
                Lca:
                    android.webkit.WebResourceResponse r0 = super.shouldInterceptRequest(r10, r4)
                    return r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1525700phF.LIZLLL(android.webkit.WebView, java.lang.String):android.webkit.WebResourceResponse");
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
                if (!NetWorkMonitorGlobalConfig.isReady()) {
                    return LIZJ(webView, webResourceRequest);
                }
                InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
                    return interceptContextOnShouldInterceptRequest.getResponse();
                }
                if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
                    throw interceptContextOnShouldInterceptRequest.getException();
                }
                return LIZJ(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
            }

            /* JADX WARN: Removed duplicated region for block: B:117:0x0197  */
            /* JADX WARN: Removed duplicated region for block: B:136:0x01dd  */
            /* JADX WARN: Removed duplicated region for block: B:56:0x00aa  */
            /* JADX WARN: Removed duplicated region for block: B:76:0x00f8  */
            /* JADX WARN: Removed duplicated region for block: B:92:0x0124  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final android.webkit.WebResourceResponse LIZJ(android.webkit.WebView r12, android.webkit.WebResourceRequest r13) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 513
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C1525700phF.LIZJ(android.webkit.WebView, android.webkit.WebResourceRequest):android.webkit.WebResourceResponse");
            }

            public static boolean LJFF(C1525700phF c1525700phF, WebView webView, String str2) {
                if (C0WN4.LIZIZ(webView, HostLancetType.MultiPlatformLancet)) {
                    return c1525700phF.LJ(webView, str2);
                }
                boolean zShouldOverrideUrlLoading = SecurityServiceImpl.LJIIIIZZ().businessMutiPlatformSafeCall().shouldOverrideUrlLoading(webView, str2);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(c1525700phF.getClass().getCanonicalName());
                sb.append("@");
                sb.append(c1525700phF.hashCode());
                StringBuilderCache.release(sb);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("MultiPlatformSecurityLancet.shouldOverrideUrlLoading: permit=");
                sb2.append(!zShouldOverrideUrlLoading);
                sb2.append(" url: ");
                sb2.append(str2);
                StringBuilderCache.release(sb2);
                if (zShouldOverrideUrlLoading || TeenInnerServiceProxy.INSTANCE.shouldOverrideUrlLoading(webView, str2)) {
                    return true;
                }
                return c1525700phF.LJ(webView, str2);
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
                CharSequence description;
                CharSequence description2;
                SSWebView sSWebView;
                int errorCode = 0;
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    AnnieXWebKit annieXWebKit = this.c;
                    if (annieXWebKit.F && (sSWebView = annieXWebKit.e) != null) {
                        sSWebView.setPageStartUrl("about:blank");
                    }
                    this.b = true;
                }
                super.onReceivedError(webView, webResourceRequest, webResourceError);
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    AnnieXWebKit annieXWebKit2 = this.c;
                    AnnieXWebModel annieXWebModel = annieXWebKit2.c;
                    String string = null;
                    if (annieXWebModel != null) {
                        MonitorManager monitorManager = MonitorManager.LIZ;
                        String str2 = annieXWebModel.a;
                        String str3 = annieXWebModel.d;
                        AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Engine;
                        if (webResourceError != null) {
                            description2 = webResourceError.getDescription();
                        } else {
                            description2 = null;
                        }
                        String strValueOf = String.valueOf(description2);
                        SSWebView sSWebView2 = annieXWebKit2.e;
                        monitorManager.getClass();
                        MonitorManager.LJIILL(str2, errStage, str3, strValueOf, sSWebView2);
                    }
                    IAnnieXWebLifecycle iAnnieXWebLifecycle2 = iAnnieXWebLifecycle;
                    if (iAnnieXWebLifecycle2 != null) {
                        String str4 = str;
                        SSWebView sSWebView3 = this.c.e;
                        if (webResourceError != null) {
                            errorCode = webResourceError.getErrorCode();
                            description = webResourceError.getDescription();
                        } else {
                            description = null;
                        }
                        Uri url = webResourceRequest.getUrl();
                        if (url != null) {
                            string = url.toString();
                        }
                        iAnnieXWebLifecycle2.onLoadFail(str4, sSWebView3, new WebLoadError(errorCode, description, string));
                    }
                }
            }

            @Override // com.bytedance.ies.bullet.service.base.web.WebViewClientDelegate, android.webkit.WebViewClient
            public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
                Integer numValueOf;
                String url;
                String string;
                int statusCode;
                super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
                if (webResourceRequest != null && webResourceRequest.isForMainFrame()) {
                    String reasonPhrase = null;
                    if (webResourceResponse != null) {
                        numValueOf = Integer.valueOf(webResourceResponse.getStatusCode());
                    } else {
                        numValueOf = null;
                    }
                    if (!IConditionCallKt.shouldIgnoreHttpStatusCode(numValueOf)) {
                        this.b = true;
                        if (webView != null && (url = webView.getUrl()) != null) {
                            Uri url2 = webResourceRequest.getUrl();
                            if (url2 != null) {
                                string = url2.toString();
                            } else {
                                string = null;
                            }
                            if (Intrinsics.areEqual(url, string)) {
                                AnnieXWebKit annieXWebKit = this.c;
                                IAnnieXWebLifecycle iAnnieXWebLifecycle2 = iAnnieXWebLifecycle;
                                String str2 = str;
                                if (webResourceResponse != null) {
                                    statusCode = webResourceResponse.getStatusCode();
                                    reasonPhrase = webResourceResponse.getReasonPhrase();
                                } else {
                                    statusCode = 404;
                                }
                                WebLoadError webLoadError = new WebLoadError(statusCode, reasonPhrase, url);
                                AnnieXWebModel annieXWebModel = annieXWebKit.c;
                                if (annieXWebModel != null) {
                                    MonitorManager monitorManager = MonitorManager.LIZ;
                                    String str3 = annieXWebModel.a;
                                    String str4 = annieXWebModel.d;
                                    AbsBulletMonitorCallback.ErrStage errStage = AbsBulletMonitorCallback.ErrStage.Engine;
                                    String string2 = webLoadError.toString();
                                    SSWebView sSWebView = annieXWebKit.e;
                                    monitorManager.getClass();
                                    MonitorManager.LJIILL(str3, errStage, str4, string2, sSWebView);
                                }
                                if (iAnnieXWebLifecycle2 != null) {
                                    iAnnieXWebLifecycle2.onLoadFail(str2, annieXWebKit.e, webLoadError);
                                }
                            }
                        }
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedSslError(WebView webView, SslErrorHandler sslErrorHandler, SslError sslError) {
                String url;
                String url2;
                String path;
                this.b = true;
                super.onReceivedSslError(webView, sslErrorHandler, sslError);
                String string = null;
                if (sslError == null || (url = sslError.getUrl()) == null) {
                    url = "";
                }
                Uri uri = Uri.parse(url);
                if ((uri == null || (path = uri.getPath()) == null || StringsKt__StringsKt.contains$default((CharSequence) path, (CharSequence) ".html", false, 2, (Object) null)) && webView != null && (url2 = webView.getUrl()) != null) {
                    IAnnieXWebLifecycle iAnnieXWebLifecycle2 = iAnnieXWebLifecycle;
                    String str2 = str;
                    AnnieXWebKit annieXWebKit = this.c;
                    if (iAnnieXWebLifecycle2 != null) {
                        SSWebView sSWebView = annieXWebKit.e;
                        if (sslError != null) {
                            string = sslError.toString();
                        }
                        iAnnieXWebLifecycle2.onLoadFail(str2, sSWebView, new WebLoadError(-100, string, url2));
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onPageStarted(WebView webView, String str2, Bitmap bitmap) {
                Map<String, Object> globalProps;
                SccConfig.SccLevel sccLevelLIZJ;
                String str3;
                if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
                    super.onPageStarted(webView, str2, bitmap);
                } else {
                    WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str2);
                    super.onPageStarted(webView, str2, bitmap);
                }
                AnnieXWebModel annieXWebModel = this.c.c;
                if (annieXWebModel != null) {
                    MonitorManager monitorManager = MonitorManager.LIZ;
                    String str4 = annieXWebModel.d;
                    monitorManager.getClass();
                    MonitorManager.LJJJJJ(str4);
                    SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
                    String str5 = annieXWebModel.d;
                    if (str2 == null) {
                        str3 = "";
                    } else {
                        str3 = str2;
                    }
                    SLMonitorCompat.LJIIJJI(sLMonitorCompat, str5, null, str3, 2);
                }
                this.c.startNavigation(webView);
                SSWebView sSWebView = this.c.e;
                if (sSWebView != null) {
                    sSWebView.setPageStartUrl(str2);
                }
                this.c.injectGlobalProps();
                if (str2 != null) {
                    C822830W9m c822830W9m = this.c.d;
                    if (c822830W9m != null) {
                        c822830W9m.LIZ.onLoadStart();
                    }
                    AnnieXWebKit annieXWebKit = this.c;
                    IAnnieXWebLifecycle iAnnieXWebLifecycle2 = iAnnieXWebLifecycle;
                    SccDelegate sccDelegate = annieXWebKit.x;
                    if (sccDelegate != null && (sccLevelLIZJ = sccDelegate.LIZJ(str2)) != null) {
                        annieXWebKit.y = sccLevelLIZJ;
                        if (sccLevelLIZJ != SccConfig.SccLevel.SAFE && iAnnieXWebLifecycle2 != null) {
                            iAnnieXWebLifecycle2.onLoadFail(str2, annieXWebKit.e, new WebLoadError(403, "scc check failed", str2));
                        }
                    }
                }
                if (Intrinsics.areEqual(this.c.a, "webcast")) {
                    Gson gson = new Gson();
                    AnnieXWebModel annieXWebModel2 = this.c.c;
                    if (annieXWebModel2 != null) {
                        globalProps = annieXWebModel2.getGlobalProps();
                    } else {
                        globalProps = null;
                    }
                    String json = GsonProtectorUtils.toJson(gson, globalProps);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("window.__globalProps=");
                    sb.append(json);
                    sb.append(';');
                    String strRelease = StringBuilderCache.release(sb);
                    if (webView != null) {
                        webView.evaluateJavascript(strRelease, null);
                    }
                }
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str2, String str3) {
                super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str2, str3);
            }

            @Override // android.webkit.WebViewClient
            public final void onReceivedError(WebView webView, int i, String str2, String str3) {
                this.b = true;
                super.onReceivedError(webView, i, str2, str3);
            }
        });
        this.f.b.getWebViewClientDispatcher().addWebViewClient(new C0W9F());
    }

    public AnnieXWebKit(WebKitService kitService, String bid) {
        C1523160pd9 c1523160pd9;
        C1523140pd7 c1523140pd7LIZIZ;
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(kitService, "kitService");
        this.a = bid;
        this.b = kitService;
        this.f = new C1525470pgs(kitService);
        this.g = true;
        this.h = new AtomicBoolean(false);
        this.j = Scenes.Card;
        IBulletSettingsService iBulletSettingsService = (IBulletSettingsService) StandardServiceManager.INSTANCE.get(IBulletSettingsService.class);
        this.p = ((iBulletSettingsService == null || (c1523160pd9 = (C1523160pd9) iBulletSettingsService.obtainSettings(C1523160pd9.class)) == null || (c1523140pd7LIZIZ = c1523160pd9.LIZIZ()) == null) ? new C1523140pd7() : c1523140pd7LIZIZ).LIZLLL();
        this.q = new C1525590ph4(kitService);
        this.s = -1;
        this.f5281t = -1;
        this.y = SccConfig.SccLevel.SAFE;
        this.B = new ContextProviderFactory();
        ISettingService iSettingService = (ISettingService) kitService.getService(ISettingService.class);
        this.F = iSettingService != null ? iSettingService.provideBulletSettings().getShouldResetPageStartUrlWhenReceivedError() : false;
    }

    public final void sendEvent(String eventName, Object obj) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        if (BulletEnv.Companion.getInstance().LIZ) {
            try {
                BulletLogger bulletLogger = BulletLogger.INSTANCE;
                String sessionId = getSessionId();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("send event: ");
                sb.append(eventName);
                sb.append(" with ");
                sb.append(new Gson().toJson(obj));
                bulletLogger.printCoreLog(sessionId, StringBuilderCache.release(sb), "XWebKit", LogLevel.I);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann1.web.ann19", "sene", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        } else {
            BulletLogger.INSTANCE.printCoreLog(getSessionId(), "send event.", "XWebKit", LogLevel.I);
        }
        Object jSONObject = new JSONObject();
        if (obj != null) {
            if (!(obj instanceof JSONObject)) {
                obj = jSONObject;
            }
            jSONObject = obj;
        }
        WebBDXBridge webBDXBridge = this.l;
        if (webBDXBridge != null) {
            webBDXBridge.LIZLLL(eventName, (JSONObject) jSONObject);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0043  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void setWebSecureDelegate(com.bytedance.ies.bullet.kit.web.SSWebView r4, final com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r5) {
        /*
            r3 = this;
            com.bytedance.android.anniex.web.model.AnnieXWebModel r0 = r3.c
            r2 = 0
            if (r0 == 0) goto L48
            com.bytedance.ies.bullet.service.schema.SchemaModelUnion r0 = r0.h
            if (r0 == 0) goto L48
            com.bytedance.ies.bullet.service.schema.ISchemaModel r1 = r0.getKitModel()
        Ld:
            boolean r0 = r1 instanceof com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel
            if (r0 == 0) goto L21
            com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel r1 = (com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel) r1
            if (r1 == 0) goto L21
            com.bytedance.ies.bullet.service.sdk.param.StringParam r0 = r1.getSecureLinkScene()
            if (r0 == 0) goto L21
            java.lang.Object r2 = r0.getValue()
            java.lang.String r2 = (java.lang.String) r2
        L21:
            com.bytedance.android.anniex.web.model.AnnieXWebModel r0 = r3.c
            if (r0 == 0) goto L43
            boolean r0 = r0.e
            r1 = 1
            if (r0 != r1) goto L43
        L2a:
            X.0pam r0 = new X.0pam
            r0.<init>()
            com.bytedance.ies.bullet.secure.ArgusWebDelegateAdapter r1 = X.C1523940peP.LIZ(r0, r4)
            r3.A = r1
            r4.setArgusAdapter$anniex_release(r1)
            X.0pgs r0 = r3.f
            com.bytedance.ies.bullet.service.base.web.IWebViewDelegate r0 = r0.b
            com.bytedance.ies.bullet.service.base.web.WebViewClientDispatcher r0 = r0.getWebViewClientDispatcher()
            r0.LIZIZ = r1
            return
        L43:
            r1 = 0
            r4.setSecureLinkScene(r2)
            goto L2a
        L48:
            r1 = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.web.AnnieXWebKit.setWebSecureDelegate(com.bytedance.ies.bullet.kit.web.SSWebView, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }

    public final void initMonitorConfig(WebView webView, AnnieXWebModel annieXWebModel) {
        Iterator<String> itKeys;
        IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
        IMonitorReportService iMonitorReportServiceLIZ = (IMonitorReportService) ServiceCenter.Companion.instance().get(this.a, IMonitorReportService.class);
        if (iMonitorReportServiceLIZ == null) {
            MonitorReportService.Companion.getClass();
            iMonitorReportServiceLIZ = C1526940pjF.LIZ();
        }
        MonitorConfig monitorConfig = iMonitorReportServiceLIZ.getMonitorConfig();
        IWebViewMonitorHelper.Config configBuildConfig = webViewMonitorHelper.buildConfig();
        configBuildConfig.setVirtualAID(monitorConfig.getVirtualAID());
        configBuildConfig.setBid(monitorConfig.getBizTag());
        configBuildConfig.setIsNeedMonitor(monitorConfig.getLogSwitch());
        configBuildConfig.LJ = Boolean.valueOf(isJsSdkEnable(monitorConfig, annieXWebModel)).booleanValue();
        configBuildConfig.setWebViewObjKeys(webView);
        configBuildConfig.setPerformanceReportAfterDetach();
        final Function0<WeakReference<AnnieXWebModel>> weakReference = getWeakReference();
        configBuildConfig.setBlankDetectCallback(new IWebBlankCallback(weakReference) { // from class: X.0phC
            public final Function0<WeakReference<AnnieXWebModel>> LIZ;

            @Override // com.bytedance.android.monitorV2.webview.base.IWebBlankCallback
            public final void onDetectCost(View view, long j) {
            }

            /* JADX WARN: Multi-variable type inference failed */
            {
                Intrinsics.checkNotNullParameter(weakReference, "contextRefProvider");
                this.LIZ = weakReference;
            }

            @Override // com.bytedance.android.monitorV2.webview.base.IWebBlankCallback
            public final void onDetectResult(View view, int i) throws JSONException {
                AnnieXWebModel annieXWebModel2 = this.LIZ.invoke().get();
                if (annieXWebModel2 != null) {
                    BulletContext bulletContext = annieXWebModel2.l;
                    Regex regex = C1546710qF8.LIZ;
                    C1546710qF8.LIZIZ(bulletContext, Integer.valueOf(2 - i), null);
                }
            }
        });
        configBuildConfig.LJIIIIZZ = "AnnieXWeb";
        configBuildConfig.LJIILIIL = annieXWebModel.d;
        webViewMonitorHelper.addConfig(configBuildConfig);
        JSONObject category = monitorConfig.getCategory();
        if (category != null && (itKeys = category.keys()) != null) {
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                JSONObject category2 = monitorConfig.getCategory();
                Intrinsics.checkNotNull(category2);
                webViewMonitorHelper.addContext(webView, next, category2.get(next).toString());
            }
        }
    }

    public final Uri getInjectUri(Uri uri, SchemaModelUnion schemaModelUnion, Map<String, ? extends Object> map) {
        ISchemaModel kitModel;
        Object obj;
        ISchemaModel kitModel2;
        Object obj2;
        if (LoaderUtil.INSTANCE.isNotNullOrEmpty(uri.getQueryParameter("appended_global_props"))) {
            return uri;
        }
        C1512050pLE c1512050pLE = null;
        if (IConditionCallKt.enableCardAppendPropsFix()) {
            if (schemaModelUnion != null) {
                kitModel2 = schemaModelUnion.getKitModel();
            } else {
                kitModel2 = null;
            }
            Intrinsics.checkNotNull(kitModel2, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel");
            C1512050pLE c1512050pLE2 = ((BDXWebKitModel) kitModel2).LJIJ;
            if (c1512050pLE2 != null) {
                c1512050pLE = c1512050pLE2;
            } else {
                Intrinsics.throwUninitializedPropertyAccessException("appendGlobalProps");
            }
            List<? extends String> value = c1512050pLE.getValue();
            if (value != null) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Object obj3 : value) {
                    if (map != null && (obj2 = map.get(obj3)) != null) {
                        linkedHashMap.put(obj3, obj2);
                    }
                }
                Uri uriBuild = uri.buildUpon().appendQueryParameter("appended_global_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap))).build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "uri.buildUpon().appendQu…     .toString()).build()");
                return uriBuild;
            }
            return uri;
        }
        if (schemaModelUnion != null) {
            kitModel = schemaModelUnion.getKitModel();
        } else {
            kitModel = null;
        }
        Intrinsics.checkNotNull(kitModel, "null cannot be cast to non-null type com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel");
        C1512050pLE c1512050pLE3 = ((BDXWebKitModel) kitModel).LJIJ;
        if (c1512050pLE3 != null) {
            c1512050pLE = c1512050pLE3;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("appendGlobalProps");
        }
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        List<? extends String> value2 = c1512050pLE.getValue();
        if (value2 != null) {
            for (Object obj4 : value2) {
                if (map != null && (obj = map.get(obj4)) != null) {
                    linkedHashMap2.put(obj4, obj);
                }
            }
        }
        Uri uriBuild2 = uri.buildUpon().appendQueryParameter("appended_global_props", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(linkedHashMap2))).build();
        Intrinsics.checkNotNullExpressionValue(uriBuild2, "uri.buildUpon().appendQu…     .toString()).build()");
        return uriBuild2;
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0264  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0283  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void buildWebViewByModel(final com.bytedance.android.anniex.web.model.AnnieXWebModel r18, android.content.Context r19, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory r20) {
        /*
            Method dump skipped, instructions count: 912
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.anniex.web.AnnieXWebKit.buildWebViewByModel(com.bytedance.android.anniex.web.model.AnnieXWebModel, android.content.Context, com.bytedance.ies.bullet.core.model.context.ContextProviderFactory):void");
    }

    @Override // com.bytedance.ies.bullet.forest.ForestWebInfoHelper
    public Pair<Boolean, Scene> canInterceptByForest(WebResourceRequest webResourceRequest, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
        return ForestWebInfoHelper.DefaultImpls.LIZ(this, webResourceRequest, iServiceToken, bulletContext, schemaModelUnion);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [T, java.lang.Object, java.lang.String] */
    public final void loadInner(Uri uri, boolean z, IAnnieXWebLifecycle iAnnieXWebLifecycle, ContextProviderFactory contextProviderFactory) {
        Function4<WebView, String, Map<String, String>, Function2<? super String, ? super Map<String, String>, Unit>, Unit> function4ProvideWebViewLoadUrlInterceptor;
        SSWebView sSWebView = this.e;
        if (sSWebView != null) {
            Ref.ObjectRef objectRef = new Ref.ObjectRef();
            ?? string = uri.toString();
            Intrinsics.checkNotNullExpressionValue(string, "uri.toString()");
            objectRef.element = string;
            this.i = false;
            if (!z) {
                setWebViewClient(string, iAnnieXWebLifecycle);
                setWebChromeClientDelegate();
                setAdBlock();
                if (IConditionCallKt.enableLitePageBidExpand()) {
                    Context context = sSWebView.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "context");
                    setClientListbyGlobalConfig(context);
                }
                AnnieXWebModel annieXWebModel = this.c;
                if (annieXWebModel != null && annieXWebModel.j) {
                    setSccDelegate(sSWebView);
                }
                setWebParams(sSWebView);
                setLongClickable(sSWebView);
                sSWebView.setEnableSafeWebJSBAuth(Boolean.valueOf(this.p));
            }
            IWebViewLoadUrlInterceptorDelegate urlInterceptorDelegate = getUrlInterceptorDelegate(contextProviderFactory);
            if (urlInterceptorDelegate != null && (function4ProvideWebViewLoadUrlInterceptor = urlInterceptorDelegate.provideWebViewLoadUrlInterceptor()) != null) {
                function4ProvideWebViewLoadUrlInterceptor.invoke(sSWebView, sSWebView.getUrl(), null, new ALambdaS347S0300000_31(objectRef, (Ref.ObjectRef<String>) this, (AnnieXWebKit) sSWebView, (SSWebView) 2));
                return;
            }
            performForestDelayPreload(Uri.parse((String) objectRef.element));
            C1521790paw c1521790paw = this.n;
            if (c1521790paw != null) {
                if (c1521790paw.LIZ.isDelegateLoadUrl((String) objectRef.element)) {
                    C1521790paw c1521790paw2 = this.n;
                    if (c1521790paw2 == null) {
                        return;
                    }
                    c1521790paw2.LIZ.delegateLoadUrl(sSWebView, (String) objectRef.element, null);
                    return;
                }
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_loadUrl_com_bytedance_ies_security_lancet_web_SecLinkLancet_loadUrl(sSWebView, (String) objectRef.element);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v59, types: [X.0ph4] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v19, types: [java.util.HashMap, java.util.LinkedHashMap] */
    public final void loadUri(final Context context, IAnnieXWebLifecycle iAnnieXWebLifecycle, final AnnieXWebModel webViewModel, ContextProviderFactory providerFactory) {
        Uri uri;
        WebBDXBridge webBDXBridge;
        C1520770pZI c1520770pZI;
        Uri originUrl;
        ISchemaData iSchemaData;
        C1520770pZI c1520770pZI2;
        ContextProviderFactory contextProviderFactory;
        Map<String, Object> propsByActivity;
        Map<String, Object> mapLIZLLL;
        ?? LJII;
        BulletContext bulletContext;
        C1520770pZI c1520770pZI3;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(webViewModel, "webViewModel");
        Intrinsics.checkNotNullParameter(providerFactory, "providerFactory");
        MonitorManager monitorManager = MonitorManager.LIZ;
        String str = webViewModel.d;
        AnnieXCardScene annieXCardScene = AnnieXCardScene.NEW;
        monitorManager.getClass();
        MonitorManager.LJJJIL(annieXCardScene, str);
        if (DefaultWebKitDelegate.s) {
            HybridLogger.INSTANCE.i("XWebKit", "cold start this time", null, null);
            DefaultWebKitDelegate.s = false;
        }
        dealWithPreload(iAnnieXWebLifecycle);
        Long l = this.C;
        if (l != null) {
            MonitorManager.LJJJJL(l.longValue(), webViewModel.d);
        }
        Long l2 = this.D;
        if (l2 != null) {
            long jLongValue = l2.longValue();
            SSWebView sSWebView = this.e;
            if (sSWebView != null) {
                MonitorManager.LJJJJLI(webViewModel.d, jLongValue, sSWebView);
            }
        }
        MonitorManager.LJJJJLL(webViewModel.d);
        buildWebViewByModel(webViewModel, context, providerFactory);
        this.B.merge(providerFactory);
        this.c = webViewModel;
        if (IConditionCallKt.enableLitePageBidExpand()) {
            ServiceCenter.Companion companion = ServiceCenter.Companion;
            if (companion.instance().get(this.a, IWebKitService.class) != null) {
                this.n = new C1521790paw(webViewModel, this.b);
            }
            if (companion.instance().get(this.a, IWebGlobalConfigService.class) != null) {
                this.o = new C1514790pPe(this.B, this.a);
            }
        }
        if (!webViewModel.LIZ().isEmpty()) {
            Uri.Builder builderBuildUpon = webViewModel.c.buildUpon();
            for (Map.Entry<String, String> entry : webViewModel.LIZ().entrySet()) {
                builderBuildUpon.appendQueryParameter(entry.getKey(), entry.getValue());
            }
            this.r = builderBuildUpon.build();
        } else {
            AnnieXWebModel annieXWebModel = this.c;
            if (annieXWebModel != null) {
                uri = annieXWebModel.c;
            } else {
                uri = null;
            }
            this.r = uri;
        }
        WebBDXBridge webBDXBridge2 = this.l;
        if ((webBDXBridge2 == null || (c1520770pZI3 = webBDXBridge2.LJIILLIIL) == null || c1520770pZI3.getService(ContextProviderFactory.class) == null) && (webBDXBridge = this.l) != null && (c1520770pZI = webBDXBridge.LJIILLIIL) != null) {
            c1520770pZI.registerService(ContextProviderFactory.class, this.B);
        }
        AnnieXWebModel annieXWebModel2 = this.c;
        if (annieXWebModel2 != null && (bulletContext = annieXWebModel2.l) != null) {
            bulletContext.setContext(context);
        }
        WebBDXBridge webBDXBridge3 = this.l;
        if (webBDXBridge3 != null && (c1520770pZI2 = webBDXBridge3.LJIILLIIL) != null && (contextProviderFactory = (ContextProviderFactory) c1520770pZI2.getService(ContextProviderFactory.class)) != null) {
            C1525590ph4 c1525590ph4 = this.q;
            c1525590ph4.getClass();
            c1525590ph4.LIZIZ = contextProviderFactory;
            Map globalProps = webViewModel.getGlobalProps();
            if (globalProps != null) {
                globalProps.put("containerID", webViewModel.d);
                globalProps.put("forestSessionId", webViewModel.d);
                Uri uri2 = this.r;
                if (uri2 != null) {
                    String string = uri2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "it1.toString()");
                    globalProps.put("location", string);
                }
                if (context instanceof Application) {
                    GlobalPropsHelper globalPropsHelper = GlobalPropsHelper.INSTANCE;
                    String bid = webViewModel.a;
                    Application application = (Application) context;
                    globalPropsHelper.getClass();
                    Intrinsics.checkNotNullParameter(bid, "bid");
                    Intrinsics.checkNotNullParameter(application, "application");
                    TraceEvent.beginSection("GlobalPropsHelper:getPageGlobalPropsByActivity");
                    try {
                        if (Intrinsics.areEqual(bid, "webcast")) {
                            Map mapLJII = GlobalPropsHelper.LJII(application);
                            if (mapLJII != null) {
                                Object obj = mapLJII.get("statusBarHeight");
                                Object obj2 = mapLJII.get("screenWidth");
                                Object obj3 = mapLJII.get("screenHeight");
                                Object obj4 = mapLJII.get("safeAreaHeight");
                                LJII = new LinkedHashMap();
                                LJII.putAll(mapLJII);
                                if (obj != null) {
                                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.Int");
                                    LJII.put("statusBarHeight", Float.valueOf(((Integer) obj).intValue()));
                                    LJII.put("status_bar_height", Float.valueOf(((Integer) obj).intValue()));
                                }
                                if (obj2 != null) {
                                    Intrinsics.checkNotNull(obj2, "null cannot be cast to non-null type kotlin.Int");
                                    LJII.put("screenWidth", Float.valueOf(((Integer) obj2).intValue()));
                                }
                                if (obj3 != null) {
                                    Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type kotlin.Int");
                                    LJII.put("screenHeight", Float.valueOf(((Integer) obj3).intValue()));
                                }
                                if (obj4 != null) {
                                    Intrinsics.checkNotNull(obj4, "null cannot be cast to non-null type kotlin.Int");
                                    LJII.put("safeAreaHeight", Float.valueOf(((Integer) obj4).intValue()));
                                }
                            } else {
                                LJII = 0;
                            }
                        } else {
                            LJII = GlobalPropsHelper.LJII(application);
                        }
                        TraceEvent.endSection("GlobalPropsHelper:getPageGlobalPropsByActivity");
                        if (LJII != 0) {
                            globalProps.putAll(LJII);
                        }
                    } finally {
                    }
                }
                GlobalPropsHelper globalPropsHelper2 = GlobalPropsHelper.INSTANCE;
                String bid2 = webViewModel.a;
                KitType kitType = KitType.WEB;
                globalPropsHelper2.getClass();
                Intrinsics.checkNotNullParameter(bid2, "bid");
                Intrinsics.checkNotNullParameter(kitType, "kitType");
                TraceEvent.beginSection("GlobalPropsHelper:getPageGlobalPropsByActivity");
                try {
                    IAnnieXPropsProvider iAnnieXPropsProviderLJIIIIZZ = GlobalPropsHelper.LJIIIIZZ(bid2);
                    if (iAnnieXPropsProviderLJIIIIZZ != null) {
                        propsByActivity = iAnnieXPropsProviderLJIIIIZZ.getPropsByActivity(bid2, kitType, context);
                    } else {
                        propsByActivity = null;
                    }
                    if (propsByActivity != null) {
                        globalProps.putAll(propsByActivity);
                    }
                    if (C1525850phU.LIZJ(webViewModel.h) && IConditionCallKt.enableAnnieXLiveCompactMode()) {
                        AnnieX annieX = AnnieX.INSTANCE;
                        String str2 = this.a;
                        annieX.getClass();
                        IAnnieXBizPropsProvider iAnnieXBizPropsProvider = (IAnnieXBizPropsProvider) AnnieX.LJI(IAnnieXBizPropsProvider.class, str2);
                        if (iAnnieXBizPropsProvider != null && (mapLIZLLL = iAnnieXBizPropsProvider.LIZLLL(this.a, kitType, context)) != null) {
                            webViewModel.getGlobalProps().putAll(mapLIZLLL);
                        }
                    }
                    Uri uri3 = this.r;
                    if (uri3 == null) {
                        uri3 = webViewModel.c;
                    }
                    globalProps.putAll(GlobalPropsHelper.LJIILIIL(kitType, uri3, webViewModel.a, webViewModel.d, false));
                    this.q.updateGlobalProps(globalProps);
                } finally {
                }
            }
            SSWebView sSWebView2 = this.e;
            if (sSWebView2 != null) {
                this.q.injectGlobalProps(sSWebView2);
            }
        }
        Uri uri4 = this.r;
        if (uri4 == null) {
            uri4 = webViewModel.c;
        }
        this.r = getInjectUri(uri4, webViewModel.h, webViewModel.getGlobalProps());
        final SSWebView sSWebView3 = this.e;
        if (sSWebView3 != null) {
            IContainerInstance iContainerInstance = new IContainerInstance() { // from class: X.0pUZ
                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final View view() {
                    return sSWebView3;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final String bid() {
                    return webViewModel.a;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final String sessionId() {
                    return webViewModel.d;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final Uri uri() {
                    return webViewModel.c;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final Context context() {
                    Context context2 = context;
                    if (context2 instanceof MutableContextWrapper) {
                        Context baseContext = ((ContextWrapper) context2).getBaseContext();
                        Intrinsics.checkNotNullExpressionValue(baseContext, "{\n                      …ext\n                    }");
                        return baseContext;
                    }
                    return context2;
                }

                @Override // com.bytedance.sdk.xbridge.cn.service.IContainerInstance
                public final void sendEvent(String eventName, Object obj5) {
                    Intrinsics.checkNotNullParameter(eventName, "eventName");
                    this.sendEvent(eventName, obj5);
                }
            };
            String sessionId = webViewModel.d;
            Intrinsics.checkNotNullParameter(sessionId, "sessionId");
            sSWebView3.j = sessionId;
            C1533150ptG c1533150ptG = sSWebView3.n;
            c1533150ptG.getClass();
            c1533150ptG.LIZ = sessionId;
            this.B.registerWeakHolder(IContainerInstance.class, iContainerInstance);
            if (IConditionCallKt.enableCardBidParamRegister()) {
                this.B.registerHolder(ContainerBidParam.class, new ContainerBidParam(this.a));
            }
            IAnnieXContextProvider contextProvider = getContextProvider(webViewModel.a);
            if (contextProvider != null) {
                ContextProviderFactory contextProviderFactory2 = this.B;
                if (contextProviderFactory2 == null) {
                    contextProviderFactory2 = new ContextProviderFactory();
                }
                contextProvider.LJJIL(iContainerInstance, context, contextProviderFactory2);
            }
        }
        if (iAnnieXWebLifecycle != null) {
            iAnnieXWebLifecycle.onLoadStart(String.valueOf(this.r), this.e);
        }
        Uri uri5 = this.r;
        if (uri5 == null) {
            uri5 = webViewModel.c;
        }
        loadInner(uri5, false, iAnnieXWebLifecycle, this.B);
        MonitorManager monitorManager2 = MonitorManager.LIZ;
        String str3 = webViewModel.d;
        monitorManager2.getClass();
        MonitorManager.LJJJI(str3);
        SLMonitorCompat sLMonitorCompat = SLMonitorCompat.LIZ;
        String str4 = webViewModel.d;
        SchemaModelUnion schemaModelUnion = webViewModel.h;
        if (schemaModelUnion == null || (iSchemaData = schemaModelUnion.LIZ) == null || (originUrl = iSchemaData.getOriginUrl()) == null) {
            originUrl = webViewModel.c;
        }
        String value = SLMonitorCompat.ContainerType.Web.getValue();
        sLMonitorCompat.getClass();
        SLMonitorCompat.LJIIJ(originUrl, str4, value, null);
    }

    @Override // com.bytedance.ies.bullet.forest.ForestWebInfoHelper
    public Pair<Boolean, Scene> canInterceptByForest(String str, boolean z, IServiceToken iServiceToken, BulletContext bulletContext, SchemaModelUnion schemaModelUnion) {
        return ForestWebInfoHelper.DefaultImpls.LIZIZ(this, str, z, iServiceToken, bulletContext, schemaModelUnion);
    }
}
