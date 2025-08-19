package X;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.webkit.ValueCallback;
import android.webkit.WebMessagePort;
import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.render.renderer.webview.TTWebViewConfig;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebNativeComponentPluginManager;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebBlankDetectListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebComponentPluginManager;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPerformanceTimingListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebPlatformViewLayersScrollListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.webview.TTWebSdk;
import com.bytedance.lynx.webview.extension.TTWebViewExtension;
import com.bytedance.lynx.webview.glue.IWebViewExtension;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;
import com.bytedance.lynx.webview.internal.HotReloadManager;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapp.event.Event;
import com.tt.miniapp.event.InnerEventHelper;
import com.tt.miniapp.util.ProcessUtils;
import com.tt.miniapphost.util.JsonBuilder;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.19qw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21709119qw implements BdpTTWebSupportService {
    public BdpTTWebSupportService.TTWebSdkState a = BdpTTWebSupportService.TTWebSdkState.NORMAL;
    public boolean b;

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final BdpTTWebSupportService.TTWebSdkState getWebSdkState() {
        return this.a;
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final long[] getV8pipeInterfaces() {
        return TTWebSdk.getV8PipeInterfaces();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean hasExecuteHotReload() {
        return HotReloadManager.hasExecuteHotReload();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebSdkInit() {
        return TTWebSdk.isWebSdkInit();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebView() {
        return TTWebSdk.isTTWebView();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final String getFailInfo() throws JSONException {
        String failInfo = TTWebSdk.getFailInfo();
        Intrinsics.checkNotNullExpressionValue(failInfo, "getFailInfo()");
        return failInfo;
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final String getLoadSoVersionCode() {
        String loadSoVersionCode;
        if (!TTWebSdk.isTTWebView() || (loadSoVersionCode = TTWebSdk.getLoadSoVersionCode()) == null) {
            return "";
        }
        return loadSoVersionCode;
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebSdkSharedPrefEnable() {
        return TTWebContext.getInstance().getSdkSharedPrefs().getEnableStatus();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void executeHotReload() {
        if (!TTWebViewConfig.LIZ() && ProcessUtils.isMainProcess()) {
            return;
        }
        try {
            TTWebSdk.executeHotReload();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ttw.bdp71", "executeHotReload", "java/lang/Exception", ProfileManager.VERSION);
            if (!this.b) {
                this.b = true;
                InnerEventHelper.mpHotReloadEscape(null, "", "execute_exception", e.toString());
            }
            BdpLogger.e("TTWebShortCut", e);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final String getLastDeleteReason() {
        try {
            String lastDeleteReason = TTWebSdk.getLastDeleteReason();
            Intrinsics.checkNotNullExpressionValue(lastDeleteReason, "getLastDeleteReason()");
            return lastDeleteReason;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ttw.bdp71", "glasdelrea3", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("TTWebShortCut", e);
            return "";
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void registerSpecificEventListener() {
        try {
            TTWebSdk.registerSpecificEventListener("TTWebViewEvent", new TTWebSdk.SpecificEventListener() { // from class: X.11Hq
                @Override // com.bytedance.lynx.webview.TTWebSdk.SpecificEventListener
                public final void onEvent(JSONObject it) {
                    C21709119qw c21709119qw = this.LIZ;
                    Intrinsics.checkNotNullExpressionValue(it, "it");
                    c21709119qw.onTTWebSdkEvent(it);
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bd.ap.m.ttw.bdp71", "regspe3elis", "java/lang/Exception", ProfileManager.VERSION);
            BdpLogger.e("TTWebShortCut", e);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void setTTWebDebuggingEnabled(boolean z) {
        HotReloadManager.setTTWebDebuggingEnabled(z);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final IBdpTTWebViewExtension createTTWebViewExtension(final WebView webview) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        return new IBdpTTWebViewExtension(webview) { // from class: X.19r6
            public final TTWebViewExtension LIZ;

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final long getLoadingStatusCode() {
                return this.LIZ.getLoadingStatusCode();
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final WebMessagePort[] LIZJ() {
                WebMessagePort[] webMessagePortArrCreateWebMessageChannel = this.LIZ.createWebMessageChannel();
                Intrinsics.checkNotNullExpressionValue(webMessagePortArrCreateWebMessageChannel, "realExt.createWebMessageChannel()");
                return webMessagePortArrCreateWebMessageChannel;
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final String LIZLLL() {
                String performanceMetrics = this.LIZ.getPerformanceMetrics("{\"loading\":{}}");
                Intrinsics.checkNotNullExpressionValue(performanceMetrics, "realExt.getPerformanceMetrics(item)");
                return performanceMetrics;
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final C1782700wNl LIZ() {
                BdpLogger.d("BdpTTWebViewExtensionImpl", "setupPlatformViewFactory");
                C1782700wNl c1782700wNl = new C1782700wNl();
                this.LIZ.addPluginFactory(c1782700wNl);
                return c1782700wNl;
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final IBdpTTWebComponentPluginManager setupComponentPluginManager() {
                BdpLogger.d("BdpTTWebViewExtensionImpl", "plugin factory added");
                BdpTTWebNativeComponentPluginManager bdpTTWebNativeComponentPluginManager = new BdpTTWebNativeComponentPluginManager(this.LIZ);
                this.LIZ.addPluginFactory(bdpTTWebNativeComponentPluginManager);
                return bdpTTWebNativeComponentPluginManager;
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final long LIZIZ(WebMessagePort port) {
                Intrinsics.checkNotNullParameter(port, "port");
                return this.LIZ.GetNativeMessagePort(port);
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final void setPerformanceTimingListener(final IBdpTTWebPerformanceTimingListener timingListener) {
                Intrinsics.checkNotNullParameter(timingListener, "timingListener");
                this.LIZ.setPerformanceTimingListener(new IWebViewExtension.PerformanceTimingListener(timingListener) { // from class: X.1JEQ
                    public final IBdpTTWebPerformanceTimingListener LIZ;

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onGetJavaScriptStackTrace(String str) {
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onBodyParsing() {
                        this.LIZ.onBodyParsing();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                    public final void onDOMContentLoaded() {
                        this.LIZ.onDOMContentLoaded();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                    public final void onFirstContentfulPaint() {
                        this.LIZ.onFirstContentfulPaint();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onFirstImagePaint() {
                        this.LIZ.onFirstImagePaint();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk111.IPerformanceTimingListenersdk111
                    public final void onFirstMeaningfulPaint() {
                        this.LIZ.onFirstMeaningfulPaint();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112
                    public final void onFirstScreenPaint() {
                        this.LIZ.onFirstScreenPaint();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onNetFinish() {
                        this.LIZ.onNetFinish();
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112
                    public final void onCustomTagNotify(String str) {
                        this.LIZ.onCustomTagNotify(str);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onIframeLoaded(String str) {
                        this.LIZ.onIframeLoaded(str);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onImageTimelineInfo(String str) {
                        if (str != null) {
                            this.LIZ.onImageTimelineInfo(str);
                        }
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onJSError(String str) {
                        this.LIZ.onJSError(str);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112
                    public final void onReceivedResponse(String str) {
                        this.LIZ.onReceivedResponse(str);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk112.IPerformanceTimingListenersdk112, com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public void onReceivedSpecialEvent(String str) {
                        this.LIZ.onReceivedSpecialEvent(str);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk113.IPerformanceTimingListenersdk113
                    public final void onScrollingSmoothnessInfo(String str) {
                        if (str != null) {
                            this.LIZ.onScrollingSmoothnessInfo(str);
                        }
                    }

                    {
                        Intrinsics.checkNotNullParameter(timingListener, "bdpListener");
                        this.LIZ = timingListener;
                    }
                });
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final void setPlatformViewLayersScrollListener(final IBdpTTWebPlatformViewLayersScrollListener scrollListener) {
                Intrinsics.checkNotNullParameter(scrollListener, "scrollListener");
                this.LIZ.setPlatformViewLayersScrollListener(new IWebViewExtension.PlatformViewLayersScrollListener(scrollListener) { // from class: X.19rA
                    public final IBdpTTWebPlatformViewLayersScrollListener LIZ;

                    {
                        Intrinsics.checkNotNullParameter(scrollListener, "bdpListener");
                        this.LIZ = scrollListener;
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk111.IPlatformViewLayersScrollListenersdk111
                    public final void onScrollChanged(int i, int i2, int i3) {
                        this.LIZ.onScrollChanged(i, i2, i3);
                    }

                    @Override // com.bytedance.lynx.webview.glue.sdk111.IPlatformViewLayersScrollListenersdk111
                    public final void onBoundsChanged(int i, int i2, int i3, int i4, int i5) {
                        this.LIZ.onBoundsChanged(i, i2, i3, i4, i5);
                    }
                });
            }

            {
                Intrinsics.checkNotNullParameter(webview, "webView");
                if (((BdpTTWebSupportService) BdpManager.getInst().getService(BdpTTWebSupportService.class)).isTTWebView(webview)) {
                    this.LIZ = new TTWebViewExtension(webview);
                    return;
                }
                throw new IllegalStateException("TTWebViewExtension can only be created for TTWebView");
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final boolean isFeatureSupport(int i) {
                if (i != 1) {
                    if (i != 5) {
                        if (i != 6) {
                            return false;
                        }
                        return this.LIZ.isFeatureSupport("native_message_port");
                    }
                    return this.LIZ.isFeatureSupport("injectjs_codecache", 0);
                }
                return this.LIZ.isTTRenderEnabled("1110018");
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final boolean enableFeature(int i) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i != 7) {
                                if (i != 8) {
                                    return false;
                                }
                                BdpLogger.i("BdpTTWebViewExtensionImpl", "enable mixrender_sandwich_mode");
                                return this.LIZ.enableFeature("mixrender_sandwich_mode", false);
                            }
                            BdpLogger.i("BdpTTWebViewExtensionImpl", "enable mixrender_embed_mode");
                            return this.LIZ.enableFeature("mixrender_embed_mode", true);
                        }
                        BdpLogger.i("BdpTTWebViewExtensionImpl", "enable ignore_timing_allow_origin");
                        return this.LIZ.enableFeature("ignore_timing_allow_origin", true);
                    }
                    BdpLogger.i("BdpTTWebViewExtensionImpl", "try enable dispatch sanitize script errors feature");
                    return this.LIZ.enableFeature("disable_sanitize_script_errors", true);
                }
                BdpLogger.i("BdpTTWebViewExtensionImpl", "try enable surface feature");
                return this.LIZ.enableFeature("mixrender_embed_mode", true);
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final void registerPlatformView(View view, int i) {
                this.LIZ.registerPlatformView(view, i);
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final void setPerformanceTimingFeatureEnable(String feature, JSONObject config) {
                Intrinsics.checkNotNullParameter(feature, "feature");
                Intrinsics.checkNotNullParameter(config, "config");
                this.LIZ.setPerformanceTimingFeatureEnable(feature, config);
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final void blankDetectAsync(Integer num, final IBdpTTWebBlankDetectListener listener) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                final long jElapsedRealtime = SystemClock.elapsedRealtime();
                this.LIZ.blankDetectAsync(new TTWebViewExtension.BlankDetectAsyncCallback() { // from class: X.19r8
                    @Override // com.bytedance.lynx.webview.extension.TTWebViewExtension.BlankDetectAsyncCallback
                    public final void onResult(TTWebViewExtension.BlankDetectAsyncCallback.BlankDetectResult blankDetectResult) {
                        if (blankDetectResult == null) {
                            IBdpTTWebBlankDetectListener.TTWebViewBlankDetectResult tTWebViewBlankDetectResult = new IBdpTTWebBlankDetectListener.TTWebViewBlankDetectResult(false, false, false);
                            long j = jElapsedRealtime;
                            tTWebViewBlankDetectResult.setErrMsg("TTWebView blank detect error");
                            tTWebViewBlankDetectResult.setDuration(SystemClock.elapsedRealtime() - j);
                            listener.onDetectResult(tTWebViewBlankDetectResult);
                            return;
                        }
                        IBdpTTWebBlankDetectListener.TTWebViewBlankDetectResult tTWebViewBlankDetectResult2 = new IBdpTTWebBlankDetectListener.TTWebViewBlankDetectResult(blankDetectResult.is_success, blankDetectResult.is_blank, blankDetectResult.is_pure_color);
                        long j2 = jElapsedRealtime;
                        if (blankDetectResult.is_pure_color) {
                            tTWebViewBlankDetectResult2.setPureColorArgb(Integer.valueOf(blankDetectResult.pure_color_argb));
                        }
                        String str = blankDetectResult.color_counts;
                        Intrinsics.checkNotNullExpressionValue(str, "result.color_counts");
                        tTWebViewBlankDetectResult2.setColorCounts(str);
                        tTWebViewBlankDetectResult2.setDuration(SystemClock.elapsedRealtime() - j2);
                        listener.onDetectResult(tTWebViewBlankDetectResult2);
                    }
                }, num);
            }

            @Override // com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension
            public final void setWebTouchHitCallback(String[] attributes, ValueCallback<JSONObject> valueCallback) {
                Intrinsics.checkNotNullParameter(attributes, "attributes");
                if (((BdpTTWebSupportService) BdpManager.getInst().getService(BdpTTWebSupportService.class)).isFeatureSupport(6)) {
                    if (valueCallback == null) {
                        this.LIZ.removePluginFactory("touch_hit_listener");
                        return;
                    } else {
                        this.LIZ.addPluginFactory(new TTWebViewPluginFactory(attributes, valueCallback) { // from class: X.0wNp
                            public final String[] LIZ;
                            public final ValueCallback<JSONObject> LIZIZ;

                            @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
                            public final String name() {
                                return "touch_hit_listener";
                            }

                            @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
                            public final TTWebViewPlugin create(Object obj) {
                                BdpLogger.d("TTWebTouchHitListenerFactory", "create TTWebTouchHitListener with: ", this.LIZ, this.LIZIZ);
                                return new TTWebViewPlugin(obj, this.LIZ, this.LIZIZ) { // from class: X.0wNo
                                    public final String[] LIZIZ;
                                    public final ValueCallback<JSONObject> LIZJ;

                                    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
                                    public final Object get(String str) {
                                        if (Intrinsics.areEqual("attributes", str)) {
                                            return this.LIZIZ;
                                        }
                                        BdpLogger.e("TTWebTouchHitListenerFactory", "unaccepted get name: ", str);
                                        return "";
                                    }

                                    @Override // com.bytedance.lynx.webview.glue.TTWebViewPlugin
                                    public final boolean execute(String str, Bundle bundle) {
                                        String string;
                                        if (Intrinsics.areEqual("onTouchHit", str)) {
                                            if (bundle != null) {
                                                string = bundle.getString("attributesJson");
                                            } else {
                                                string = null;
                                            }
                                            if (TextUtils.isEmpty(string)) {
                                                BdpLogger.e("TTWebTouchHitListenerFactory", "execute onTouchHit but bundle is empty");
                                                return false;
                                            }
                                            this.LIZJ.onReceiveValue(new JsonBuilder(string).build());
                                            return true;
                                        }
                                        BdpLogger.e("TTWebTouchHitListenerFactory", "unaccepted execute name: ", str);
                                        return false;
                                    }

                                    {
                                        Intrinsics.checkNotNullParameter(attributes, "attributes");
                                        Intrinsics.checkNotNullParameter(listener, "listener");
                                        this.LIZIZ = attributes;
                                        this.LIZJ = listener;
                                    }
                                };
                            }

                            {
                                Intrinsics.checkNotNullParameter(attributes, "attributes");
                                Intrinsics.checkNotNullParameter(valueCallback, "listener");
                                this.LIZ = attributes;
                                this.LIZIZ = valueCallback;
                            }
                        });
                        return;
                    }
                }
                if (valueCallback == null) {
                    this.LIZ.setTouchHitTestListener(null, null);
                } else {
                    this.LIZ.setTouchHitTestListener(attributes, valueCallback);
                }
            }
        };
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebView(WebView webview) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        return TTWebSdk.isTTWebView(webview);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean pullSettings(long j) {
        return TTWebSdk.pullSettings(true, null, null, true, j);
    }

    public final void onTTWebSdkEvent(JSONObject jSONObject) {
        String strOptString = jSONObject.optString(MiPushMessage.KEY_DESC);
        int iOptInt = jSONObject.optInt("event");
        if (strOptString.equals("gl_context_create_error") && iOptInt == 5221) {
            BdpLogger.e("TTWebShortCut", "gl_context_create_error");
            this.a = BdpTTWebSupportService.TTWebSdkState.GL_ERROR;
            Event.builder("mp_ttwebview_gl_error", null, null, null).flush();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0007 A[RETURN] */
    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean isFeatureSupport(int r5) {
        /*
            r4 = this;
            r3 = 0
            java.lang.String r2 = "mixrender_plugin"
            r1 = 1
            switch(r5) {
                case 1: goto L8;
                case 2: goto L2a;
                case 3: goto L53;
                case 4: goto L4e;
                case 5: goto L48;
                case 6: goto L41;
                case 7: goto L3a;
                case 8: goto L33;
                case 9: goto L2c;
                default: goto L7;
            }
        L7:
            return r3
        L8:
            com.bytedance.bdp.bdpbase.manager.BdpManager r1 = com.bytedance.bdp.bdpbase.manager.BdpManager.getInst()
            java.lang.Class<com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService> r0 = com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService.class
            com.bytedance.bdp.bdpbase.service.IBdpService r0 = r1.getService(r0)
            com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService r0 = (com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService) r0
            android.app.Application r0 = r0.getHostApplication()
            if (r0 == 0) goto L7
            boolean r0 = com.bytedance.bdp.bdpbase.util.ProcessUtil.isMiniAppProcess(r0)
            if (r0 != 0) goto L2a
            java.lang.String r1 = "v8pipe-multiprocess"
            r0 = 101(0x65, float:1.42E-43)
            boolean r0 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r1, r0)
            if (r0 == 0) goto L7
        L2a:
            r3 = 1
            return r3
        L2c:
            r0 = 13
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r2, r0)
            return r3
        L33:
            java.lang.String r0 = "image/heif"
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r0, r1)
            return r3
        L3a:
            r0 = 9
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r2, r0)
            return r3
        L41:
            r0 = 8
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r2, r0)
            return r3
        L48:
            r0 = 6
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r2, r0)
            return r3
        L4e:
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isSettingSupportHotReload()
            return r3
        L53:
            r0 = 5
            boolean r3 = com.bytedance.lynx.webview.TTWebSdk.isFeatureSupport(r2, r0)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21709119qw.isFeatureSupport(int):boolean");
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isFeatureSupport(int i, int i2) {
        if (i == 10) {
            return TTWebSdk.isFeatureSupport("mixrender_plugin", i2);
        }
        return false;
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void preConnectHost(String url, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        if (!TextUtils.isEmpty(url) && i > 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#preConnectHost url=");
            sb.append(url);
            BdpLogger.i("BdpTTWebSupportServiceImpl", StringBuilderCache.release(sb));
            TTWebSdk.preconnectUrl(url, i);
        }
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void tryDownloadKernel(boolean z, final IBdpTTWebLoadListener listener, String processName) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(processName, "processName");
        TTWebSdk.tryDownloadKernel(z, new TTWebSdk.LoadListener(listener) { // from class: X.19qx
            public final IBdpTTWebLoadListener LIZ;

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onDecompress() {
                this.LIZ.onDecompress();
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onDex2Oat() {
                this.LIZ.onDex2Oat();
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onSuccess() {
                this.LIZ.onSuccess();
            }

            {
                Intrinsics.checkNotNullParameter(listener, "listener");
                this.LIZ = listener;
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onDownloadProgress(long j, long j2) {
                this.LIZ.onDownloadProgress(j, j2);
            }

            @Override // com.bytedance.lynx.webview.TTWebSdk.LoadListener
            public final void onFail(int i, String str) {
                this.LIZ.onFail(i, str);
            }
        }, processName);
    }
}
