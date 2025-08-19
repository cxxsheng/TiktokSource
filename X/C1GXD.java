package X;

import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitorV2.HybridMultiMonitor;
import com.bytedance.android.monitorV2.InternalWatcher;
import com.bytedance.android.monitorV2.entity.CustomInfo;
import com.bytedance.android.monitorV2.event.CustomEvent;
import com.bytedance.android.monitorV2.event.HybridEvent;
import com.bytedance.android.monitorV2.hybridSetting.IHybridSettingManager;
import com.bytedance.android.monitorV2.hybridSetting.Switches;
import com.bytedance.android.monitorV2.hybridSetting.entity.HybridSettingInitConfig;
import com.bytedance.android.monitorV2.logger.MonitorLog;
import com.bytedance.android.monitorV2.standard.ContainerDataCache;
import com.bytedance.android.monitorV2.util.ExceptionUtil;
import com.bytedance.android.monitorV2.util.JsonUtils;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.NavigationDataManager;
import com.bytedance.android.monitorV2.webview.WebViewDataManager;
import com.bytedance.android.monitorV2.webview.WebViewLifeState;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.service.IWebNavigationInfoCollector;
import com.bytedance.android.monitorV2.webview.ttweb.TTUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXD, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXD {
    public final HashMap<String, IWebViewMonitorHelper.Config> LIZ = new HashMap<>();
    public final HashMap<String, IWebViewMonitorHelper.Config> LIZIZ = new HashMap<>();
    public final HashSet<String> LIZJ = new HashSet<>();
    public final ConcurrentHashMap<String, WebViewDataManager> LIZLLL;
    public final ConcurrentHashMap<String, Boolean> LJ;
    public boolean LJFF;

    public C1GXD() {
        QmiHandler.setName2(new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()), "WebViewMonitorHelperImpl_<init>_mainHandler");
        this.LIZLLL = new ConcurrentHashMap<>(new HashMap());
        this.LJ = new ConcurrentHashMap<>(new WeakHashMap());
    }

    public static String LIZIZ(WebView webView) {
        if (webView == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webView.hashCode());
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public final WebViewDataManager LJ(WebView webView) {
        WebViewDataManager webViewDataManagerPutIfAbsent;
        String strLIZIZ = LIZIZ(webView);
        WebViewDataManager webViewDataManager = this.LIZLLL.get(strLIZIZ);
        if (webViewDataManager == null && (webViewDataManagerPutIfAbsent = this.LIZLLL.putIfAbsent(strLIZIZ, (webViewDataManager = new WebViewDataManager(new WeakReference(webView), this)))) != null) {
            return webViewDataManagerPutIfAbsent;
        }
        return webViewDataManager;
    }

    public final boolean LJI(WebView webView) {
        boolean z;
        try {
            IWebViewMonitorHelper.Config config = LIZLLL(webView).LIZIZ;
            if (config != null) {
                z = config.LJFF;
            } else {
                z = true;
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.web19", "isneemo", "java/lang/Exception", ProfileManager.VERSION);
            ExceptionUtil.handleException(e);
            z = false;
        }
        if (this.LJFF != z) {
            MonitorLog.i("WebViewMonitorHelperImp", "isNeedMonitor: " + z);
            this.LJFF = z;
        }
        return z;
    }

    public final boolean LJII(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        String strLIZIZ = LIZIZ(webView);
        if (!this.LJ.containsKey(strLIZIZ)) {
            this.LJ.put(strLIZIZ, Boolean.valueOf(TTUtils.LIZ(webView)));
        }
        Boolean bool = this.LJ.get(strLIZIZ);
        if (bool == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final void LJIIIIZZ(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        final WebViewDataManager webViewDataManagerLJ = LJ(webView);
        if (webViewDataManagerLJ.LJIIIIZZ == null) {
            MonitorLog.e(webViewDataManagerLJ.LIZJ, "handleViewCreated not work, onAttachedToWindow invoked");
            webViewDataManagerLJ.LJIIIZ();
            webViewDataManagerLJ.LJI(WebViewLifeState.ATTACHED);
        }
        WebView webViewLIZLLL = webViewDataManagerLJ.LIZLLL();
        if (webViewLIZLLL != null) {
            ContainerDataCache.INSTANCE.getAttachedMonitorIdAsync(webViewLIZLLL, new InterfaceC1563840qgl() { // from class: X.1GYf
                @Override // X.InterfaceC1563840qgl
                public final void LIZ(String monitorId) {
                    Intrinsics.checkNotNullParameter(monitorId, "monitorId");
                    WebViewDataManager webViewDataManager = webViewDataManagerLJ;
                    webViewDataManager.getClass();
                    webViewDataManager.LIZLLL = monitorId;
                }
            });
        }
    }

    public final void LJIILJJIL(WebView webView) {
        C1GXL c1gxl;
        Intrinsics.checkNotNullParameter(webView, "webView");
        WebViewDataManager webViewDataManagerLJ = LJ(webView);
        webViewDataManagerLJ.LIZ(true);
        webViewDataManagerLJ.LJI(WebViewLifeState.DESTROYED);
        WebView webViewLIZLLL = webViewDataManagerLJ.LIZLLL();
        if (webViewLIZLLL != null && (c1gxl = webViewDataManagerLJ.LJIIIIZZ) != null) {
            webViewLIZLLL.removeOnAttachStateChangeListener(c1gxl);
        }
        String strLIZIZ = LIZIZ(webView);
        this.LIZLLL.remove(strLIZIZ);
        this.LJ.remove(strLIZIZ);
        this.LIZIZ.remove(strLIZIZ);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1GYi] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1GXL] */
    public final void LJIILIIL(WebView webView) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        final WebViewDataManager webViewDataManagerLJ = LJ(webView);
        webViewDataManagerLJ.LJI = new NavigationDataManager(webViewDataManagerLJ);
        webViewDataManagerLJ.LJI(WebViewLifeState.CREATED);
        WebView webViewLIZLLL = webViewDataManagerLJ.LIZLLL();
        if (webViewLIZLLL != null) {
            if (webViewDataManagerLJ.LJIIIIZZ == null) {
                webViewDataManagerLJ.LJIIIIZZ = new View.OnAttachStateChangeListener() { // from class: X.1GXL
                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewAttachedToWindow(View v) {
                        Intrinsics.checkNotNullParameter(v, "v");
                        String str = webViewDataManagerLJ.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onViewAttachedToWindow() called with: v = ");
                        sb.append(v);
                        MonitorLog.d(str, StringBuilderCache.release(sb));
                        if (v instanceof WebView) {
                            WebViewDataManager webViewDataManager = webViewDataManagerLJ;
                            webViewDataManager.getClass();
                            webViewDataManager.LJI(WebViewLifeState.ATTACHED);
                        }
                    }

                    @Override // android.view.View.OnAttachStateChangeListener
                    public final void onViewDetachedFromWindow(View v) {
                        Object objCreateFailure;
                        String url;
                        Intrinsics.checkNotNullParameter(v, "v");
                        String str = webViewDataManagerLJ.LIZJ;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("onViewDetachedFromWindow() called with: v = ");
                        sb.append(v);
                        MonitorLog.d(str, StringBuilderCache.release(sb));
                        if (v instanceof WebView) {
                            WebViewDataManager webViewDataManager = webViewDataManagerLJ;
                            webViewDataManager.getClass();
                            webViewDataManager.LJI(WebViewLifeState.DETACHED);
                            try {
                                WebView webView2 = webViewDataManager.LIZ.get();
                                if (webView2 != null) {
                                    url = webView2.getUrl();
                                } else {
                                    url = null;
                                }
                                objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(Uri.parse(url).getQueryParameter("disable_final_detect_when_detached"), ProfileManager.VERSION));
                                Result.m1866constructorimpl(objCreateFailure);
                            } catch (Throwable th) {
                                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web18", "dis4fin3det1whdet2", "java/lang/Throwable", ProfileManager.VERSION);
                                objCreateFailure = ResultKt.createFailure(th);
                                Result.m1866constructorimpl(objCreateFailure);
                            }
                            Boolean bool = Boolean.FALSE;
                            if (Result.m1872isFailureimpl(objCreateFailure)) {
                                objCreateFailure = bool;
                            }
                            if (!((Boolean) objCreateFailure).booleanValue()) {
                                webViewDataManager.LIZ(webViewDataManager.LJIJ);
                            }
                        }
                    }
                };
            }
            C1GXL c1gxl = webViewDataManagerLJ.LJIIIIZZ;
            if (c1gxl != null) {
                webViewLIZLLL.removeOnAttachStateChangeListener(c1gxl);
                webViewLIZLLL.addOnAttachStateChangeListener(c1gxl);
            }
        }
        webViewDataManagerLJ.LJIIIZ();
        WebView webViewLIZLLL2 = webViewDataManagerLJ.LIZLLL();
        if (webViewLIZLLL2 != null) {
            TTWebViewExtension tTWebViewExtension = new TTWebViewExtension(webViewLIZLLL2);
            final ?? r0 = new InterfaceC2338441GYt() { // from class: X.1GYi
                @Override // X.InterfaceC2338441GYt
                public final void LIZ() {
                    webViewDataManagerLJ.LJIIZILJ = false;
                }
            };
            tTWebViewExtension.setPerformanceTimingListener(new IWebViewExtension.PerformanceTimingListener(r0) { // from class: X.1GYZ
                public final InterfaceC2338441GYt LIZ;
                public final String LIZIZ;

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final void onBodyParsing() {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112
                public final void onCustomTagNotify(String str) {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                public final void onDOMContentLoaded() {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final void onFirstImagePaint() {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                public final void onFirstMeaningfulPaint() {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112
                public final void onFirstScreenPaint() {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final /* synthetic */ void onGetJavaScriptStackTrace(String str) {
                    IPerformanceTimingListenersdk113.CC.$default$onGetJavaScriptStackTrace(this, str);
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final void onIframeLoaded(String str) {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final /* synthetic */ void onImageTimelineInfo(String str) {
                    IPerformanceTimingListenersdk113.CC.$default$onImageTimelineInfo(this, str);
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final void onJSError(String str) {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final void onNetFinish() {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112
                public final void onReceivedResponse(String str) {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112, com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public void onReceivedSpecialEvent(String str) {
                }

                @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                public final /* synthetic */ void onScrollingSmoothnessInfo(String str) {
                    IPerformanceTimingListenersdk113.CC.$default$onScrollingSmoothnessInfo(this, str);
                }

                @Override // com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                public final void onFirstContentfulPaint() {
                    MonitorLog.d(this.LIZIZ, "onFirstContentfulPaint");
                    this.LIZ.LIZ();
                }

                {
                    Intrinsics.checkNotNullParameter(r0, "callback");
                    this.LIZ = r0;
                    this.LIZIZ = "TTWebViewTimingImpl";
                }
            });
        }
    }

    public final C2269781Dm1 LIZLLL(WebView webView) {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2;
        IWebViewMonitorHelper.Config config;
        if (webView == null) {
            return new C2269781Dm1("view is null", null);
        }
        String strLIZIZ = LIZIZ(webView);
        String webViewClazz = webView.getClass().getName();
        IWebViewMonitorHelper.Config config2 = this.LIZIZ.get(strLIZIZ);
        if (config2 != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("mWebViewObjs:");
            sb.append(strLIZIZ);
            sb.append(" viewClass:");
            sb.append(webViewClazz);
            return new C2269781Dm1(StringBuilderCache.release(sb), config2);
        }
        IWebViewMonitorHelper.Config config3 = this.LIZ.get(webViewClazz);
        if (config3 != null) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("mWebViewClasses:");
            sb2.append(webViewClazz);
            return new C2269781Dm1(StringBuilderCache.release(sb2), config3);
        }
        if (this.LIZJ.contains(webViewClazz)) {
            return new C2269781Dm1("webViewClazz in mWebViewMissClasses", null);
        }
        Iterator it = new HashSet(this.LIZ.keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            Intrinsics.checkNotNullExpressionValue(webViewClazz, "webViewClazz");
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(webViewClazz);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon1.we.web19", "locla", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th);
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
            }
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon1.we.web19", "locla", "java/lang/Throwable", ProfileManager.VERSION);
                ExceptionUtil.handleException(th2);
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = null;
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null && clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName) && (config = this.LIZ.get(str)) != null) {
                this.LIZ.put(webViewClazz, config);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(webViewClazz);
                sb3.append(" isAssignedFrom:");
                sb3.append(str);
                return new C2269781Dm1(StringBuilderCache.release(sb3), config);
            }
        }
        this.LIZJ.add(webViewClazz);
        return new C2269781Dm1("objects classes superclass all miss", null);
    }

    public static IWebViewMonitorHelper.Config LIZ(IWebViewMonitorHelper.Config config) {
        String str;
        String[] strArr;
        JSONArray jSONArraySafeOptJsonArray;
        boolean zSafeOptBool;
        String strRelease;
        IWebViewMonitorHelper.Config config2 = new IWebViewMonitorHelper.Config();
        config.setBid(config.LJI);
        config2.LJII = config.LJII;
        config2.LJIIL = null;
        config2.LJFF = config.LJFF;
        config2.LIZJ = config.LIZJ;
        config2.LIZIZ = config.LIZIZ;
        config2.LIZ = config.LIZ;
        config2.LJI = config.LJI;
        config2.LJIIIZ = config.LJIIIZ;
        if (TextUtils.isEmpty(config.LJIIJJI)) {
            str = "SlardarHybrid('config',{sendCommonParams:{},monitors:{StaticErrorMonitor:{ignore:[]},StaticPerformanceMonitor:{slowSession:8000,sampleRate:0.1},FPSMonitor:{interval:3000},MemoryMonitor:{interval:3000},PerformanceMonitor:{interval:100,checkPoint:['DOMContentLoaded','load']}}});";
        } else {
            str = config.LJIIJJI;
        }
        config2.LJIIJJI = str;
        config2.LJIIJ = config.LJIIJ;
        config2.LJIIIIZZ = config.LJIIIIZZ;
        config2.LJ = config.LJ;
        config2.LJIILIIL = config.LJIILIIL;
        if (!TextUtils.isEmpty(config.LIZLLL)) {
            JSONObject jSONObjectSafeToJsonOb = JsonUtils.safeToJsonOb(config.LIZLLL);
            if (JsonUtils.safeOptObj(jSONObjectSafeToJsonOb, "webview_classes") == null) {
                strArr = config2.LIZ;
            } else {
                String str2 = config.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(str2, "config.mSettingConfig");
                strArr = new String[0];
                if (!TextUtils.isEmpty(str2) && (jSONArraySafeOptJsonArray = JsonUtils.safeOptJsonArray(JsonUtils.safeToJsonOb(str2), "webview_classes")) != null) {
                    strArr = new String[jSONArraySafeOptJsonArray.length()];
                    int length = jSONArraySafeOptJsonArray.length();
                    for (int i = 0; i < length; i++) {
                        try {
                            strArr[i] = JSONArrayProtectorUtils.getString(jSONArraySafeOptJsonArray, i);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.web19", "gwevcla", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            config2.LIZ = strArr;
            if (JsonUtils.safeOptObj(jSONObjectSafeToJsonOb, "webview_is_need_monitor") == null) {
                zSafeOptBool = config2.LJFF;
            } else {
                String str3 = config.LIZLLL;
                Intrinsics.checkNotNullExpressionValue(str3, "config.mSettingConfig");
                zSafeOptBool = JsonUtils.safeOptBool(JsonUtils.safeToJsonOb(str3), "webview_is_need_monitor", Boolean.FALSE);
            }
            config2.LJFF = zSafeOptBool;
            if (TextUtils.isEmpty(config.LIZLLL)) {
                strRelease = config2.LJIIJJI;
            } else {
                C2338181GXt c2338181GXt = new C2338181GXt(config.LIZLLL);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                JsonUtils.safePut(jSONObject, "monitors", jSONObject2);
                JsonUtils.safePut(jSONObject, "sendCommonParams", c2338181GXt.LJ);
                C2338181GXt.LIZ(jSONObject2, c2338181GXt.LIZ);
                C2338181GXt.LIZ(jSONObject2, c2338181GXt.LIZIZ);
                C2338181GXt.LIZ(jSONObject2, c2338181GXt.LIZJ);
                C2338181GXt.LIZ(jSONObject2, c2338181GXt.LIZLLL);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SlardarHybrid('config', ");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                sb.append(")");
                strRelease = StringBuilderCache.release(sb);
            }
            config2.LJIIJJI = strRelease;
        }
        return config2;
    }

    public final void LIZJ(WebView webView, CustomEvent customEvent) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(customEvent, "customEvent");
        NavigationDataManager navigationDataManager = LJ(webView).LJI;
        if (navigationDataManager != null) {
            navigationDataManager.LJFF(customEvent);
            if (Unit.INSTANCE != null) {
                return;
            }
        }
        customEvent.onEventTerminated(HybridEvent.TerminateType.INVALID_CASE);
    }

    public final void LJFF(WebView webView, RenderProcessGoneDetail detail) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(detail, "detail");
        WebViewDataManager webViewDataManagerLJ = LJ(webView);
        WebView webViewLIZLLL = webViewDataManagerLJ.LIZLLL();
        if (webViewLIZLLL != null) {
            String url = webViewLIZLLL.getUrl();
            if (!TextUtils.isEmpty(url) && url != null) {
                if (webViewDataManagerLJ.LJI == null) {
                    webViewDataManagerLJ.LJI = new NavigationDataManager(webViewDataManagerLJ, url);
                }
                MonitorLog.d(webViewDataManagerLJ.LIZJ, "handleRenderProcessGone: ");
            }
        }
        this.LIZLLL.remove(LIZIZ(webView));
        this.LJ.remove(LIZIZ(webView));
    }

    public final void LJIIIZ(WebView webView, String url) {
        String str;
        ContainerDataCache containerDataCache;
        List<String> attachedMonitorId;
        Object obj;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        WebViewDataManager webViewDataManagerLJ = LJ(webView);
        webViewDataManagerLJ.LJIIJJI++;
        webViewDataManagerLJ.LJIIL.put(url, Long.valueOf(System.currentTimeMillis()));
        if (TextUtils.isEmpty(url) || Intrinsics.areEqual("about:blank", url)) {
            NavigationDataManager navigationDataManager = webViewDataManagerLJ.LJI;
            if (navigationDataManager != null) {
                str = navigationDataManager.LIZIZ;
            } else {
                str = null;
            }
            if (!TextUtils.isEmpty(str) && !Intrinsics.areEqual(str, "about:blank")) {
                webViewDataManagerLJ.LJII(false);
                webViewDataManagerLJ.LJ();
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("engine_type", "web");
        linkedHashMap.put("url", url);
        WebView webView2 = webViewDataManagerLJ.LIZ.get();
        if (webView2 != null && (attachedMonitorId = (containerDataCache = ContainerDataCache.INSTANCE).getAttachedMonitorId(webView2)) != null && !attachedMonitorId.isEmpty() && (obj = containerDataCache.getContainerBase(attachedMonitorId.get(0)).get("container_name")) != null) {
            linkedHashMap.put("container_name", obj);
        }
        InternalWatcher.LIZ(null, "url_load", linkedHashMap, null);
    }

    public final void LJIIJ(WebView webView, String url) throws JSONException {
        String channel;
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(url, "url");
        NavigationDataManager navigationDataManager = LJ(webView).LJI;
        if (navigationDataManager != null) {
            C2337701GVx c2337701GVx = navigationDataManager.LJJ;
            if (c2337701GVx.LJII == 0) {
                c2337701GVx.LJII = System.currentTimeMillis();
            }
            WebView webViewLIZLLL = navigationDataManager.LIZ.LIZLLL();
            if (webViewLIZLLL != null) {
                Lazy lazy = TTUtils.LIZ;
                JSONObject metrics = TTUtils.LIZIZ(webViewLIZLLL, TTUtils.MetricsArgs.Metrics);
                HybridSettingInitConfig initConfig = HybridMultiMonitor.getInstance().getHybridSettingManager().getInitConfig();
                if (initConfig != null && (channel = initConfig.getChannel()) != null && Intrinsics.areEqual(channel, "local_test")) {
                    navigationDataManager.LJJ.LJIIZILJ = metrics;
                }
                Intrinsics.checkNotNullParameter(metrics, "metrics");
                JSONObject jSONObjectSafeOptJsonObj = JsonUtils.safeOptJsonObj(metrics, "loading");
                if (jSONObjectSafeOptJsonObj == null) {
                    jSONObjectSafeOptJsonObj = new JSONObject();
                }
                JSONObject jSONObjectSafeOptJsonObj2 = JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "top_level_timing");
                if (jSONObjectSafeOptJsonObj2 == null) {
                    jSONObjectSafeOptJsonObj2 = new JSONObject();
                }
                JSONObject jSONObjectSafeOptJsonObj3 = JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "create_webview_timing");
                if (jSONObjectSafeOptJsonObj3 == null) {
                    jSONObjectSafeOptJsonObj3 = new JSONObject();
                }
                JSONObject jSONObjectSafeOptJsonObj4 = JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "main_resource_timing");
                if (jSONObjectSafeOptJsonObj4 == null) {
                    jSONObjectSafeOptJsonObj4 = new JSONObject();
                }
                JSONObject jSONObjectSafeOptJsonObj5 = JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "render_timing");
                if (jSONObjectSafeOptJsonObj5 == null) {
                    jSONObjectSafeOptJsonObj5 = new JSONObject();
                }
                JSONObject jSONObjectSafeOptJsonObj6 = JsonUtils.safeOptJsonObj(jSONObjectSafeOptJsonObj, "ttwebview_info");
                if (jSONObjectSafeOptJsonObj6 == null) {
                    jSONObjectSafeOptJsonObj6 = new JSONObject();
                }
                JSONObject jSONObject = new JSONObject();
                C2338351GYk.LIZ(jSONObject, "fcp", jSONObjectSafeOptJsonObj5.optLong("tick_fcp") - jSONObjectSafeOptJsonObj4.optLong("tick_navigation_start"));
                C2338351GYk.LIZ(jSONObject, "lcp", jSONObjectSafeOptJsonObj2.optLong("tick_lcp") - jSONObjectSafeOptJsonObj4.optLong("tick_navigation_start"));
                C2338351GYk.LIZ(jSONObject, "fmp", jSONObjectSafeOptJsonObj5.optLong("tick_fmp") - jSONObjectSafeOptJsonObj4.optLong("tick_navigation_start"));
                C2338351GYk.LIZ(jSONObject, "tti", jSONObjectSafeOptJsonObj5.optLong("tick_tti") - jSONObjectSafeOptJsonObj4.optLong("tick_navigation_start"));
                C2338351GYk.LIZ(jSONObject, "dur_main_resource_load", jSONObjectSafeOptJsonObj4.optLong("tick_response_end") - jSONObjectSafeOptJsonObj4.optLong("tick_navigation_start"));
                C2338351GYk.LIZ(jSONObject, "dur_resource_load", jSONObjectSafeOptJsonObj2.optLong("tick_page_finished") - jSONObjectSafeOptJsonObj2.optLong("tick_page_started"));
                C2338351GYk.LIZ(jSONObject, "dur_javascript_execute", jSONObjectSafeOptJsonObj5.optLong("dur_js_execution_before_lcp"));
                C2338351GYk.LIZ(jSONObject, "dur_layout", jSONObjectSafeOptJsonObj2.optLong("dur_layout_before_lcp"));
                C2338351GYk.LIZ(jSONObject, "dur_paint", jSONObjectSafeOptJsonObj2.optLong("dur_paint_before_lcp"));
                C2338351GYk.LIZ(jSONObject, "dur_webview_create_time", jSONObjectSafeOptJsonObj2.optLong("tick_create_webview_end") - jSONObjectSafeOptJsonObj2.optLong("tick_create_webview_start"));
                C2338351GYk.LIZ(jSONObject, "dur_init_ttwebview_provider", jSONObjectSafeOptJsonObj3.optLong("tick_init_ttwebview_provider_end") - jSONObjectSafeOptJsonObj3.optLong("tick_init_ttwebview_provider_start"));
                C2338351GYk.LIZ(jSONObject, "dur_create_factory_provider", jSONObjectSafeOptJsonObj3.optLong("tick_create_factory_provider_end") - jSONObjectSafeOptJsonObj3.optLong("tick_create_factory_provider_start"));
                C2338351GYk.LIZ(jSONObject, "dur_webview_chromium_construct", jSONObjectSafeOptJsonObj3.optLong("tick_webview_chromium_construct_end") - jSONObjectSafeOptJsonObj3.optLong("tick_webview_chromium_construct_start"));
                C2338351GYk.LIZ(jSONObject, "dur_webview_chromium_init", jSONObjectSafeOptJsonObj3.optLong("tick_webview_chromium_init_end") - jSONObjectSafeOptJsonObj3.optLong("tick_webview_chromium_init_start"));
                C2338351GYk.LIZ(jSONObject, "dur_load_library", jSONObjectSafeOptJsonObj3.optLong("tick_load_library_end") - jSONObjectSafeOptJsonObj3.optLong("tick_load_library_start"));
                C2338351GYk.LIZ(jSONObject, "dur_start_engines", jSONObjectSafeOptJsonObj3.optLong("tick_start_engines_end") - jSONObjectSafeOptJsonObj3.optLong("tick_start_engines_start"));
                C2338351GYk.LIZ(jSONObject, "dur_wait_render_process_ready_time", jSONObjectSafeOptJsonObj2.optLong("tick_render_process_ready") - jSONObjectSafeOptJsonObj2.optLong("tick_loadurl"));
                IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                CustomInfo.Builder builder = new CustomInfo.Builder("ttwebview_metrics_from_monitor");
                builder.setMetric(jSONObject);
                builder.setCategory(jSONObjectSafeOptJsonObj6);
                builder.setSample(2);
                webViewMonitorHelper.customReport(webViewLIZLLL, builder.build());
            }
            navigationDataManager.LJIIIZ();
            Lazy<IWebNavigationInfoCollector> lazy2 = NavigationDataManager.LJJIIZI;
            IWebNavigationInfoCollector iWebNavigationInfoCollectorLIZ = C1GYT.LIZ();
            if (iWebNavigationInfoCollectorLIZ != null) {
                String navigationId = navigationDataManager.LJIJJLI;
                Intrinsics.checkNotNullExpressionValue(navigationId, "navigationId");
                iWebNavigationInfoCollectorLIZ.onPageFinished(navigationId);
            }
            navigationDataManager.LJIIIZ.LIZ(3);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.webkit.WebView r12, com.bytedance.android.monitorV2.event.CommonEvent r13) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 366
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1GXD.LJIIJJI(android.webkit.WebView, com.bytedance.android.monitorV2.event.CommonEvent):void");
    }

    public final void LJIIL(WebView webView, int i) {
        IWebViewMonitorHelper.Config configLIZJ;
        IHybridSettingManager hybridSettingManager;
        String str;
        String str2;
        HybridSettingInitConfig initConfig;
        HybridSettingInitConfig.IThirdConfig iThirdConfig;
        Intrinsics.checkNotNullParameter(webView, "webView");
        WebViewDataManager webViewDataManagerLJ = LJ(webView);
        WebView webViewLIZLLL = webViewDataManagerLJ.LIZLLL();
        if (webViewLIZLLL != null && !webViewLIZLLL.getSettings().getJavaScriptEnabled()) {
            webViewLIZLLL.getSettings().setJavaScriptEnabled(true);
        }
        NavigationDataManager navigationDataManager = webViewDataManagerLJ.LJI;
        if (navigationDataManager != null) {
            WebView webViewLIZLLL2 = navigationDataManager.LIZ.LIZLLL();
            if (webViewLIZLLL2 != null && i >= navigationDataManager.LJIL) {
                if (!webViewLIZLLL2.getSettings().getJavaScriptEnabled()) {
                    webViewLIZLLL2.getSettings().setJavaScriptEnabled(true);
                }
                try {
                    Intrinsics.checkNotNull(webViewLIZLLL2);
                    String url = webViewLIZLLL2.getUrl();
                    if (url != null && !Intrinsics.areEqual(url, "about:blank") && !navigationDataManager.LJFF && (((configLIZJ = navigationDataManager.LIZ.LIZJ()) == null || configLIZJ.LJ) && ((!navigationDataManager.LIZ.LJ.isWebEnableInject() || !Switches.webDomainWhiteList.isEnabled() || C1GWI.LIZLLL || navigationDataManager.LJ(url)) && (((hybridSettingManager = HybridMultiMonitor.getInstance().getHybridSettingManager()) == null || (initConfig = hybridSettingManager.getInitConfig()) == null || (iThirdConfig = initConfig.LJIIJJI) == null || !iThirdConfig.isThirdPartyUrl(webViewLIZLLL2.getUrl())) && !TextUtils.isEmpty(url) && !navigationDataManager.LJFF)))) {
                        IWebViewMonitorHelper.Config configLIZJ2 = navigationDataManager.LIZ.LIZJ();
                        if (configLIZJ2 == null) {
                            str = "SlardarHybrid('config',{sendCommonParams:{},monitors:{StaticErrorMonitor:{ignore:[]},StaticPerformanceMonitor:{slowSession:8000,sampleRate:0.1},FPSMonitor:{interval:3000},MemoryMonitor:{interval:3000},PerformanceMonitor:{interval:100,checkPoint:['DOMContentLoaded','load']}}});";
                            str2 = "";
                        } else {
                            str = configLIZJ2.LJIIJJI;
                            str2 = configLIZJ2.LJIIL;
                        }
                        webViewLIZLLL2.evaluateJavascript(C1901310zT4.LIZ(webViewLIZLLL2.getContext(), str2, str, navigationDataManager.LIZ.LJ.isWebEnableInject()), null);
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        navigationDataManager.LJFF = true;
                        navigationDataManager.LJJ.LJIIIZ = jCurrentTimeMillis;
                        navigationDataManager.LJIIIZ();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("injectJsScript : ");
                        sb.append(url);
                        MonitorLog.d("NavigationDataManager", StringBuilderCache.release(sb));
                        InternalWatcher.LIZ(navigationDataManager.LJI.navigationId, "jssdk_load", null, null);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon1.we.nav4", "injjsscr2", "java/lang/Exception", ProfileManager.VERSION);
                    ExceptionUtil.handleException(e);
                }
            }
            C2337701GVx c2337701GVx = navigationDataManager.LJJ;
            if (i == 100) {
                if (c2337701GVx.LJIIIIZZ == 0) {
                    c2337701GVx.LJIIIIZZ = System.currentTimeMillis();
                    return;
                }
                return;
            }
            c2337701GVx.getClass();
        }
    }
}
