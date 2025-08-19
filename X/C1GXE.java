package X;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.android.monitor.HybridMonitor;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitor;
import com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper;
import com.bytedance.android.monitor.webview.WebViewMonitorJsBridge;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GXE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GXE implements ITTLiveWebViewMonitorHelper {
    public static final C1GXE LJII;
    public static final C1GXE LJIIIIZZ;
    public static final Map<String, String> LJIIIZ = new HashMap();
    public final Map<String, C1GXN> LIZ = new HashMap();
    public final Map<String, C1GXN> LIZIZ = new HashMap();
    public final Set<String> LIZJ = new HashSet();
    public final ViewOnAttachStateChangeListenerC2337561GVj LIZLLL = new View.OnAttachStateChangeListener() { // from class: X.1GVj
        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewAttachedToWindow(View view) {
            if (view instanceof WebView) {
                C1GXE.LJIIIIZZ.LJJ((WebView) view);
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public final void onViewDetachedFromWindow(View view) {
            C1GXO c1gxo;
            if (view instanceof WebView) {
                WebView webView = (WebView) view;
                C1GXE c1gxe = C1GXE.LJIIIIZZ;
                c1gxe.getClass();
                try {
                    C1GXN c1gxnLJIILIIL = c1gxe.LJIILIIL(webView);
                    if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                        c1gxo.LIZ(webView);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "onViewDetach", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
                C1GXE c1gxe2 = C1GXE.LJIIIIZZ;
                c1gxe2.getClass();
                try {
                    C1GXN c1gxnLJIILIIL2 = c1gxe2.LJIILIIL(webView);
                    if (c1gxnLJIILIIL2 != null) {
                        if (c1gxnLJIILIIL2.LJIILL) {
                            C1GXE.LJII.LJJIFFI(webView);
                        }
                    }
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "isNeedAutoReport", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        }
    };
    public final C2337571GVk LJ = new C2337571GVk();
    public boolean LJFF = true;
    public final TransmitHandler LJI;

    @Override // X.InterfaceC1547160qFr
    public final void LIZIZ() {
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onClientOffline(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onOffline(WebView webView, String str, boolean z) {
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final C1GXN buildConfig() {
        return new C1GXN();
    }

    public final boolean LJIJI() {
        if (this.LJFF) {
            LJIILL().getClass();
            return true;
        }
        return false;
    }

    static {
        C1GXE c1gxe = new C1GXE();
        LJII = c1gxe;
        LJIIIIZZ = c1gxe;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.11HJ] */
    public static C11HJ LJIILL() {
        C1GWB c1gwb = (C1GWB) HybridMonitor.getInstance().getSettingManager();
        if (c1gwb.LIZ == null) {
            c1gwb.LIZ = new Object() { // from class: X.11HJ
                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("WebMonitorConfig{enableMonitor=");
                    sb.append(true);
                    sb.append(", enableBlank=");
                    sb.append(true);
                    sb.append(", enableFetch=");
                    sb.append(true);
                    sb.append(", enableJSB=");
                    sb.append(true);
                    sb.append(", enableInjectJS=");
                    sb.append(true);
                    sb.append('}');
                    return StringBuilderCache.release(sb);
                }
            };
        }
        return c1gwb.LIZ;
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1GVj] */
    public C1GXE() throws NoSuchMethodException, SecurityException {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "TTLiveWebViewMonitorHelper_<init>_mainHandler");
        this.LJI = transmitHandler;
        C1547080qFj.LIZIZ.put("web", this);
        try {
            Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.IWebViewDelegate");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.IWebViewClientDelegate");
            Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.IWebChromeClientDelegate");
            Method declaredMethod = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerGlobalWebViewDelegate", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2);
            C1GW9 c1gw9 = new C1GW9();
            c1gw9.a = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.IWebViewDelegate");
            c1gw9.b = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.WebViewDelegate").newInstance();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(c1gw9.a.getClassLoader(), new Class[]{c1gw9.a}, c1gw9)});
            Method declaredMethod2 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerGlobalWebViewClientDelegate", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName3);
            C1GW8 c1gw8 = new C1GW8();
            c1gw8.a = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.IWebViewClientDelegate");
            c1gw8.b = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.WebViewClientDelegate").newInstance();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod2, null, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(c1gw8.a.getClassLoader(), new Class[]{c1gw8.a}, c1gw8)});
            Method declaredMethod3 = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName.getDeclaredMethod("registerGlobalWebChromeClientDelegate", clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName4);
            C1GW7 c1gw7 = new C1GW7();
            c1gw7.a = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.IWebChromeClientDelegate");
            c1gw7.b = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.monitors.WebChromeClientDelegate").newInstance();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod3, null, new Object[]{GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(c1gw7.a.getClassLoader(), new Class[]{c1gw7.a}, c1gw7)});
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "regttwevdel2", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleFetchSuccess(WebView webView) {
        LJIJI();
    }

    public static boolean LJIJJLI(boolean z) {
        if (!HybridMonitor.isDebuggable() && !z) {
            return false;
        }
        return true;
    }

    public final boolean LJI(WebView webView) {
        C1GXO c1gxo;
        C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
        if (c1gxnLJIILIIL == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
            return false;
        }
        return c1gxo.LJIJJ(webView);
    }

    public final String LJIIIZ(WebView webView) {
        if (webView == null) {
            return "";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(webView.hashCode());
        sb.append("");
        return StringBuilderCache.release(sb);
    }

    public final InterfaceC2338391GYo LJIIL(WebView webView) {
        InterfaceC2338391GYo interfaceC2338391GYo = null;
        try {
            C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
            if (c1gxnLJIILIIL == null) {
                return null;
            }
            interfaceC2338391GYo = c1gxnLJIILIIL.LIZJ;
            return interfaceC2338391GYo;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "getBlankDetectCallback", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
            return interfaceC2338391GYo;
        }
    }

    public final boolean LJIJJ(WebView webView) {
        try {
            C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
            if (c1gxnLJIILIIL == null) {
                return false;
            }
            return c1gxnLJIILIIL.LJIILJJIL;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "isneemo", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
            return false;
        }
    }

    public final boolean LJIL(WebView webView) {
        C1GXO c1gxo;
        C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
        if (c1gxnLJIILIIL == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
            return false;
        }
        return c1gxo.LJIIJ(webView);
    }

    public final void LJJ(WebView webView) {
        C1GXO c1gxo;
        try {
            C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
            if (c1gxnLJIILIIL == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
                return;
            }
            c1gxo.LJIILL(webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "onViewAttach", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void initConfig(C1GXN c1gxn) {
        try {
            LJFF(c1gxn);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "incon", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onAttachedToWindow(WebView webView) {
        try {
            if (LJIJI() && LJIJJ(webView)) {
                LJJ(webView);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "oatt1twiinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // X.InterfaceC2338461GYv
    public final boolean LIZ(WebView webView) {
        try {
            return ((Boolean) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.bytedance.lynx.webview.TTWebSdk").getDeclaredMethod("isTTWebView", WebView.class), null, new Object[]{webView})).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "isTTWebview", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
            return false;
        }
    }

    public final InterfaceC2338471GYw LJIILJJIL(WebView webView) {
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo;
        try {
            if (!LJIJI() || !LJIJJ(webView) || (c1gxnLJIILIIL = LJIILIIL(webView)) == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
                return null;
            }
            return c1gxo.LJIIJJI(webView);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "getContainerContext", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
        return null;
    }

    public final void LJJIFFI(final WebView webView) {
        try {
            if (webView == null) {
                LIZJ(null);
                return;
            }
            Runnable runnable = new Runnable(webView) { // from class: X.1GVe
                public CallbackRunnable _d_p;
                public final WebView a;

                @Override // java.lang.Runnable
                public final void run() {
                    this.b.LIZJ(this.a);
                }

                {
                    this.a = webView;
                }
            };
            if (LJIL(webView)) {
                this.LJI.post(runnable);
            } else {
                this.LJI.post(new Runnable() { // from class: X.0UYD
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        try {
                            this.b.LJJIIZ(webView, true);
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper$6", "ru", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                });
                this.LJI.postDelayed(runnable, 500L);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "r", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void destroy(WebView webView) {
        C1GXO c1gxo;
        try {
            if (LJIJI() && LJIJJ(webView)) {
                LJJIIZ(webView, false);
                LJIIZILJ(webView, LJIIL(webView));
                try {
                    C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
                    if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                        c1gxo.LJ(webView);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "handleWebviewDestory", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "desinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void goBack(WebView webView) {
        try {
            if (LJIJI() && LJIJJ(webView)) {
                LJJIIZ(webView, false);
                LJIIZILJ(webView, LJIIL(webView));
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "gobacinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleViewCreate(WebView webView) {
        C1GXO c1gxo;
        try {
            if (LJIJI() && webView != null) {
                if (LJIJJ(webView)) {
                    C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
                    if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                        c1gxo.handleViewCreate(webView);
                        return;
                    }
                    return;
                }
                C1GXY c1gxyLJJIII = C1GXY.LJJIII();
                if (c1gxyLJJIII != null) {
                    c1gxyLJJIII.handleViewCreate(webView);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hvcinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void reload(WebView webView) {
        try {
            if (LJIJI() && LJIJJ(webView)) {
                LJJI(webView, "ttlive_web_view_last_url_tag");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "reloadInner", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void LIZJ(WebView webView) {
        C1GXO c1gxo;
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo2;
        try {
            if (webView != null) {
                try {
                    if (LJIJJ(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && (c1gxo2 = c1gxnLJIILIIL.LIZIZ) != null) {
                        if (c1gxo2.LIZLLL(webView)) {
                            return;
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hasReport", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
            try {
                C1GXN c1gxnLJIILIIL2 = LJIILIIL(webView);
                if (c1gxnLJIILIIL2 != null && (c1gxo = c1gxnLJIILIIL2.LIZIZ) != null) {
                    c1gxo.LJIJJLI(webView);
                }
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "handlePageExit", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
            }
            LJIIZILJ(webView, LJIIL(webView));
            LJJIII(webView, "loc_after_detach");
            LJJI(webView, "ttlive_web_view_last_url_tag");
            LJJI(webView, "ttlive_web_view_auto_report_tag");
            LJJI(webView, "ttlive_web_view_tag");
            ((HashMap) this.LIZIZ).remove(LJIIIZ(webView));
            ViewOnAttachStateChangeListenerC2337561GVj viewOnAttachStateChangeListenerC2337561GVj = this.LIZLLL;
            if (viewOnAttachStateChangeListenerC2337561GVj != null && webView != null) {
                webView.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC2337561GVj);
            }
        } catch (Exception e3) {
            CatcherTrace.reportThrowable(e3, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "reportTruly", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public final void LJFF(C1GXN c1gxn) {
        try {
            C1GXN c1gxnLJII = LJII(c1gxn);
            String[] strArr = c1gxnLJII.LJ;
            if (strArr != null && strArr.length != 0) {
                for (String str : strArr) {
                    ((HashMap) this.LIZIZ).put(str, c1gxnLJII);
                }
            }
            String[] strArr2 = c1gxnLJII.LIZLLL;
            if (strArr2 != null && strArr2.length != 0) {
                for (String str2 : strArr2) {
                    ((HashMap) this.LIZ).put(str2, c1gxnLJII);
                }
            }
            ((HashSet) this.LIZJ).clear();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "acon", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public final C1GXN LJIILIIL(WebView webView) {
        Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
        Class clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2;
        C1GXN c1gxn;
        if (webView == null) {
            return null;
        }
        C1GXN c1gxn2 = (C1GXN) ((HashMap) this.LIZIZ).get(LJIIIZ(webView));
        if (c1gxn2 != null) {
            return c1gxn2;
        }
        String name = webView.getClass().getName();
        C1GXN c1gxn3 = (C1GXN) ((HashMap) this.LIZ).get(name);
        if (c1gxn3 != null) {
            return c1gxn3;
        }
        if (((HashSet) this.LIZJ).contains(name)) {
            return null;
        }
        Iterator it = new HashSet(((HashMap) this.LIZ).keySet()).iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(name);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "locla", "java/lang/Throwable", ProfileManager.VERSION);
                C2337581GVl.LIZ();
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = null;
            }
            try {
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName(str);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "locla", "java/lang/Throwable", ProfileManager.VERSION);
                C2337581GVl.LIZ();
                clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 = null;
            }
            if (clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName != null && clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2 != null && clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName2.isAssignableFrom(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName) && (c1gxn = (C1GXN) ((HashMap) this.LIZ).get(str)) != null) {
                ((HashMap) this.LIZ).put(name, c1gxn);
                return c1gxn;
            }
        }
        ((HashSet) this.LIZJ).add(name);
        return null;
    }

    public static C1GXN LJII(C1GXN c1gxn) {
        String str;
        String[] strArr;
        JSONArray jSONArrayOptJSONArray;
        boolean zLIZIZ;
        String strRelease;
        boolean zLIZIZ2;
        boolean zLIZIZ3;
        boolean zLIZIZ4;
        boolean zLIZIZ5;
        boolean zLIZIZ6;
        C1GXN c1gxn2 = new C1GXN();
        c1gxn.LJIJJLI = c1gxn.LJIJJLI;
        C1GXO c1gxoLJJIII = c1gxn.LIZIZ;
        if (c1gxoLJJIII == null) {
            c1gxoLJJIII = C1GXY.LJJIII();
        }
        c1gxn2.LIZIZ = c1gxoLJJIII;
        String str2 = c1gxn.LJFF;
        if (str2 == null) {
            str2 = "WebViewMonitor";
        }
        c1gxn2.LJFF = str2;
        c1gxn2.LIZ = c1gxn.LIZ;
        c1gxn2.LJII = c1gxn.LJII;
        c1gxn2.LJI = c1gxn.LJI;
        c1gxn2.LJIILL = c1gxn.LJIILL;
        c1gxn2.LJIILLIIL = c1gxn.LJIILLIIL;
        c1gxn2.LJIJI = null;
        c1gxn2.LJIILJJIL = c1gxn.LJIILJJIL;
        c1gxn2.LJIIZILJ = c1gxn.LJIIZILJ;
        c1gxn2.LJ = c1gxn.LJ;
        c1gxn2.LIZLLL = c1gxn.LIZLLL;
        c1gxn2.LIZJ = c1gxn.LIZJ;
        c1gxn2.LJIJJLI = c1gxn.LJIJJLI;
        if (TextUtils.isEmpty(c1gxn.LJIJ)) {
            str = "SlardarHybrid('config',{sendCommonParams:{},monitors:{StaticErrorMonitor:{ignore:[]},StaticPerformanceMonitor:{slowSession:8000,sampleRate:0.1},FPSMonitor:{interval:3000},MemoryMonitor:{interval:3000},PerformanceMonitor:{interval:100,checkPoint:['DOMContentLoaded','load']}}});";
        } else {
            str = c1gxn.LJIJ;
        }
        c1gxn2.LJIJ = str;
        c1gxn2.LJIJJ = c1gxn.LJIJJ;
        c1gxn2.LJIIIZ = c1gxn.LJIIIZ;
        c1gxn2.LJIIJ = c1gxn.LJIIJ;
        c1gxn2.LJIIL = c1gxn.LJIIL;
        c1gxn2.LJIIJJI = c1gxn.LJIIJJI;
        c1gxn2.LJIILIIL = c1gxn.LJIILIIL;
        if (!TextUtils.isEmpty(c1gxn.LJIIIIZZ)) {
            JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(c1gxn.LJIIIIZZ);
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_classes") == null) {
                strArr = c1gxn2.LIZLLL;
            } else {
                String str3 = c1gxn.LJIIIIZZ;
                strArr = new String[0];
                if (!TextUtils.isEmpty(str3) && (jSONArrayOptJSONArray = C1GVX.LJIIIZ(str3).optJSONArray("webview_classes")) != null) {
                    strArr = new String[jSONArrayOptJSONArray.length()];
                    for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                        try {
                            strArr[i] = JSONArrayProtectorUtils.getString(jSONArrayOptJSONArray, i);
                        } catch (JSONException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "gwevcla", "org/json/JSONException", ProfileManager.VERSION);
                        }
                    }
                }
            }
            c1gxn2.LIZLLL = strArr;
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_is_need_monitor") == null) {
                zLIZIZ = c1gxn2.LJIILJJIL;
            } else {
                zLIZIZ = C1GVX.LIZIZ(C1GVX.LJIIIZ(c1gxn.LJIIIIZZ), "webview_is_need_monitor", Boolean.FALSE);
            }
            c1gxn2.LJIILJJIL = zLIZIZ;
            if (TextUtils.isEmpty(c1gxn.LJIIIIZZ)) {
                strRelease = c1gxn2.LJIJ;
            } else {
                C2338171GXs c2338171GXs = new C2338171GXs(c1gxn.LJIIIIZZ);
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                C1GVX.LJII(jSONObject, "monitors", jSONObject2);
                C1GVX.LJII(jSONObject, "sendCommonParams", c2338171GXs.LJ);
                C2338171GXs.LIZ(jSONObject2, c2338171GXs.LIZ);
                C2338171GXs.LIZ(jSONObject2, c2338171GXs.LIZIZ);
                C2338171GXs.LIZ(jSONObject2, c2338171GXs.LIZJ);
                C2338171GXs.LIZ(jSONObject2, c2338171GXs.LIZLLL);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("SlardarHybrid('config', ");
                sb.append(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
                sb.append(")");
                strRelease = StringBuilderCache.release(sb);
            }
            c1gxn2.LJIJ = strRelease;
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_is_open_blankdetect") == null) {
                zLIZIZ2 = c1gxn2.LJIIIZ;
            } else {
                zLIZIZ2 = C1GVX.LIZIZ(jSONObjectLJIIIZ, "webview_is_open_blankdetect", Boolean.FALSE);
            }
            c1gxn2.LJIIIZ = zLIZIZ2;
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_is_open_jsb") == null) {
                zLIZIZ3 = c1gxn2.LJIIJJI;
            } else {
                zLIZIZ3 = C1GVX.LIZIZ(jSONObjectLJIIIZ, "webview_is_open_jsb", Boolean.FALSE);
            }
            c1gxn2.LJIIJJI = zLIZIZ3;
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_is_open_fetch") == null) {
                zLIZIZ4 = c1gxn2.LJIIL;
            } else {
                zLIZIZ4 = C1GVX.LIZIZ(jSONObjectLJIIIZ, "webview_is_open_fetch", Boolean.FALSE);
            }
            c1gxn2.LJIIL = zLIZIZ4;
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_is_inject_js") == null) {
                zLIZIZ5 = c1gxn2.LJIIZILJ;
            } else {
                zLIZIZ5 = C1GVX.LIZIZ(jSONObjectLJIIIZ, "webview_is_inject_js", Boolean.FALSE);
            }
            c1gxn2.LJIIZILJ = zLIZIZ5;
            if (C1GVX.LIZLLL(jSONObjectLJIIIZ, "webview_is_update_page_data") == null) {
                zLIZIZ6 = c1gxn2.LJIILIIL;
            } else {
                zLIZIZ6 = C1GVX.LIZIZ(jSONObjectLJIIIZ, "webview_is_update_page_data", Boolean.FALSE);
            }
            c1gxn2.LJIILIIL = zLIZIZ6;
        }
        return c1gxn2;
    }

    public final void LJJI(WebView webView, String str) {
        String strLJIIIZ = LJIIIZ(webView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(strLJIIIZ);
        ((HashMap) LJIIIZ).remove(StringBuilderCache.release(sb));
    }

    public final String LJIILLIIL(WebView webView, String str) {
        String strLJIIIZ = LJIIIZ(webView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(strLJIIIZ);
        String str2 = (String) ((HashMap) LJIIIZ).get(StringBuilderCache.release(sb));
        if (str2 == null) {
            return null;
        }
        return str2.replaceAll(strLJIIIZ, "");
    }

    public final void LJJIII(WebView webView, String str) {
        C1GXO c1gxo;
        C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
        if (c1gxnLJIILIIL == null || c1gxnLJIILIIL.LJIILLIIL == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
            return;
        }
        if ("loc_force".equals(str) || "loc_after_detach".equals(str) || c1gxnLJIILIIL.LJIILLIIL.equals(str)) {
            c1gxo.LJI(webView, str);
        }
    }

    public final void LJJIIJZLJL(WebView webView, String str) {
        C1GXO c1gxo;
        if (LJIJJ(webView)) {
            if (!"ttlive_web_view_auto_report_tag".equals(LJIILLIIL(webView, "ttlive_web_view_auto_report_tag"))) {
                ViewOnAttachStateChangeListenerC2337561GVj viewOnAttachStateChangeListenerC2337561GVj = this.LIZLLL;
                if (viewOnAttachStateChangeListenerC2337561GVj != null && webView != null) {
                    webView.removeOnAttachStateChangeListener(viewOnAttachStateChangeListenerC2337561GVj);
                    webView.addOnAttachStateChangeListener(viewOnAttachStateChangeListenerC2337561GVj);
                }
                LJJIIJ(webView, "ttlive_web_view_auto_report_tag", "ttlive_web_view_auto_report_tag");
            }
            try {
                C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
                if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                    c1gxo.LJFF(webView, str);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "handlePageStart", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
            }
        }
    }

    public final void LJJIIZ(WebView webView, boolean z) {
        String str;
        C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
        if (c1gxnLJIILIIL == null || !LJIJJ(webView) || !LJIJJLI(c1gxnLJIILIIL.LJIILIIL) || LJIL(webView)) {
            return;
        }
        if (z) {
            str = "true";
        } else {
            str = "false";
        }
        String str2 = String.format(" javascript: (function () {\n    var target = {}\n    if (typeof SlardarHybrid !== 'undefined' && typeof jsIESLiveTimingMonitor !== 'undefined'){\n    var performacess = SlardarHybrid('getLatestPerformance');\n    var resourcess = SlardarHybrid('getLatestResource');\n    target.performance = performacess;\n    target.resource = resourcess;\n    target.needReport = %s;\n    jsIESLiveTimingMonitor.reportPageLatestData(target);}\n })()", str);
        if (webView != null) {
            webView.evaluateJavascript(str2, null);
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onPageFinished(WebView webView, String str) {
        C1GXO c1gxo;
        try {
            if (!LJIJI()) {
                this.LJ.LIZ(webView, str);
                return;
            }
            if (LJIJJ(webView)) {
                try {
                    C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
                    if (c1gxnLJIILIIL != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                        c1gxo.LJIIL(webView);
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "handlePageFinished", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "opagfin2inn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onProgressChanged(WebView webView, int i) {
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo;
        try {
            if (LJIJI()) {
                LJIJ(webView, i);
                if (webView != null) {
                    try {
                        if (LJIJJ(webView) && LJI(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                            c1gxo.LJIIIZ(webView, i);
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hpro2cha1", "java/lang/Exception", ProfileManager.VERSION);
                        C2337581GVl.LIZ();
                    }
                }
            }
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "opro2cha1inn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public final void LJIIJ(WebView webView, C2338241GXz c2338241GXz) throws JSONException {
        InterfaceC2338471GYw interfaceC2338471GYwLJIILJJIL;
        ITTLiveWebViewMonitor iTTLiveWebViewMonitor;
        String str;
        if (webView != null && (interfaceC2338471GYwLJIILJJIL = LJIILJJIL(webView)) != null) {
            String str2 = "";
            if (TextUtils.isEmpty(c2338241GXz.LIZIZ)) {
                C1GXN c1gxnLJIILIIL = LJIIIIZZ.LJIILIIL(((C2338141GXp) interfaceC2338471GYwLJIILJJIL).LIZ);
                if (c1gxnLJIILIIL == null) {
                    str = "";
                } else {
                    str = c1gxnLJIILIIL.LJIJJLI;
                }
                c2338241GXz.LIZIZ = str;
            }
            if (TextUtils.isEmpty(c2338241GXz.LIZ)) {
                c2338241GXz.LIZ = ((C2338141GXp) interfaceC2338471GYwLJIILJJIL).LIZ();
            }
            if (TextUtils.isEmpty(c2338241GXz.LJIIIIZZ)) {
                C1GXN c1gxnLJIILIIL2 = LJIIIIZZ.LJIILIIL(((C2338141GXp) interfaceC2338471GYwLJIILJJIL).LIZ);
                if (c1gxnLJIILIIL2 != null) {
                    str2 = c1gxnLJIILIIL2.LIZ;
                }
                c2338241GXz.LJIIIIZZ = str2;
            }
            C1GXN c1gxnLJIILIIL3 = LJIILIIL(webView);
            if (c1gxnLJIILIIL3 != null && (iTTLiveWebViewMonitor = c1gxnLJIILIIL3.LJII) != null) {
                c2338241GXz.LJIIJ = iTTLiveWebViewMonitor;
            }
        }
        C1GVX.LJFF(c2338241GXz.LJII, "platform", 0);
        HybridMonitor.getInstance().customReport(c2338241GXz);
    }

    public final void LJIIZILJ(WebView webView, InterfaceC2338391GYo interfaceC2338391GYo) {
        C1GXN c1gxnLJIILIIL;
        try {
            if (LJIL(webView) || webView == null || webView.getUrl() == null || webView.getUrl().equals("about:blank") || !LJIJJ(webView) || (c1gxnLJIILIIL = LJIILIIL(webView)) == null || !LJIJJLI(c1gxnLJIILIIL.LJIIIZ)) {
                return;
            }
            LJIILL().getClass();
            C1GXO c1gxo = c1gxnLJIILIIL.LIZIZ;
            if (c1gxo != null && !LJIL(webView)) {
                c1gxo.LJIJI(webView, C1778120wGN.LIZ(webView), interfaceC2338391GYo);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hbla1det1", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleFetchError(WebView webView, C1527180pjd c1527180pjd) {
        C1GXN c1gxnLJIILIIL;
        try {
            if (LJIJI() && webView != null && LJIJJ(webView) && LJI(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && LJIJJLI(c1gxnLJIILIIL.LJIIL)) {
                LJIILL().getClass();
                C1GXO c1gxo = c1gxnLJIILIIL.LIZIZ;
                if (c1gxo == null) {
                    return;
                }
                c1gxo.handleFetchError(webView, c1527180pjd);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hfeter", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleJSBError(WebView webView, C1517790pUU c1517790pUU) {
        C1GXN c1gxnLJIILIIL;
        try {
            if (LJIJI() && webView != null && LJIJJ(webView) && LJI(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && LJIJJLI(c1gxnLJIILIIL.LJIIJJI)) {
                LJIILL().getClass();
                C1GXO c1gxo = c1gxnLJIILIIL.LIZIZ;
                if (c1gxo == null) {
                    return;
                }
                c1gxo.handleJSBError(webView, c1517790pUU);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hjsber", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleJSBInfo(WebView webView, C1519830pXm c1519830pXm) {
        C1GXN c1gxnLJIILIIL;
        try {
            if (LJIJI() && webView != null && LJIJJ(webView) && LJI(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && LJIJJLI(c1gxnLJIILIIL.LJIIJJI)) {
                LJIILL().getClass();
                C1GXO c1gxo = c1gxnLJIILIIL.LIZIZ;
                if (c1gxo == null) {
                    return;
                }
                c1gxo.handleJSBInfo(webView, c1519830pXm);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hjsbi", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public final void LJIJ(WebView webView, int i) {
        String str;
        String str2;
        if (!LJIJJ(webView) || i < 15 || webView == null) {
            return;
        }
        if (!webView.getSettings().getJavaScriptEnabled()) {
            webView.getSettings().setJavaScriptEnabled(true);
        }
        try {
            String url = webView.getUrl();
            if (url != null && url.equals("about:blank")) {
                return;
            }
            String strLJIILLIIL = LJIILLIIL(webView, "ttlive_web_view_last_url_tag");
            if (!TextUtils.isEmpty(url) && !url.equals(strLJIILLIIL)) {
                C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
                if (c1gxnLJIILIIL == null) {
                    str = "SlardarHybrid('config',{sendCommonParams:{},monitors:{StaticErrorMonitor:{ignore:[]},StaticPerformanceMonitor:{slowSession:8000,sampleRate:0.1},FPSMonitor:{interval:3000},MemoryMonitor:{interval:3000},PerformanceMonitor:{interval:100,checkPoint:['DOMContentLoaded','load']}}});";
                    str2 = "";
                } else {
                    str = c1gxnLJIILIIL.LJIJ;
                    str2 = c1gxnLJIILIIL.LJIJI;
                    if (LJIJJLI(c1gxnLJIILIIL.LJIIZILJ)) {
                    }
                    LJJIIJ(webView, "ttlive_web_view_last_url_tag", url);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("injectJsScript : ");
                    sb.append(url);
                    StringBuilderCache.release(sb);
                    C1553440qPz.LIZ("WebViewMonitorHelper");
                }
                LJIILL().getClass();
                webView.evaluateJavascript(C1901320zT5.LIZ(webView.getContext(), str2, str, true), null);
                LJJIIJ(webView, "ttlive_web_view_last_url_tag", url);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("injectJsScript : ");
                sb2.append(url);
                StringBuilderCache.release(sb2);
                C1553440qPz.LIZ("WebViewMonitorHelper");
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "injjsscr2", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onLoadUrl(WebView webView, String str) {
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo;
        C1GXO c1gxo2;
        try {
            if (LJIJI() && LJIJJ(webView) && !str.contains("javascript:")) {
                LJJI(webView, "ttlive_web_view_last_url_tag");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onLoadUrl : ");
                sb.append(str);
                StringBuilderCache.release(sb);
                C1553440qPz.LIZ("TTLiveWebViewMonitorHelper");
                if ((TextUtils.isEmpty(str) || "about:blank".equals(str)) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                    String strLJII = c1gxo.LJII(webView);
                    if (!TextUtils.isEmpty(strLJII) && !strLJII.equals("about:blank")) {
                        LJJIIZ(webView, false);
                        LJIIZILJ(webView, LJIILIIL(webView).LIZJ);
                    }
                }
                if (LJIJJ(webView) && !"ttlive_web_view_tag".equals(LJIILLIIL(webView, "ttlive_web_view_tag"))) {
                    WebViewMonitorJsBridge webViewMonitorJsBridge = new WebViewMonitorJsBridge(webView);
                    if (!webView.getSettings().getJavaScriptEnabled()) {
                        webView.getSettings().setJavaScriptEnabled(true);
                    }
                    webView.addJavascriptInterface(webViewMonitorJsBridge, "iesJsBridgeTransferMonitor");
                    LJJIIJ(webView, "ttlive_web_view_tag", "ttlive_web_view_tag");
                }
                C1GXN c1gxnLJIILIIL2 = LJIILIIL(webView);
                if (c1gxnLJIILIIL2 != null && (c1gxo2 = c1gxnLJIILIIL2.LIZIZ) != null) {
                    c1gxo2.LJIILLIIL(webView, str);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "olourinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void addContext(final WebView webView, final String str, final Object obj) {
        C2214831Bfa.LIZIZ(new Runnable() { // from class: X.0qSV
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1GXN c1gxnLJIILIIL;
                C1GXO c1gxo;
                try {
                    if (!this.d.LJIJI() || !this.d.LJIJJ(webView) || (c1gxnLJIILIIL = this.d.LJIILIIL(webView)) == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
                        return;
                    }
                    c1gxo.addContext(webView, str, obj);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper$4", "ru", "java/lang/Exception", ProfileManager.VERSION);
                    C2337581GVl.LIZ();
                }
            }
        });
    }

    public final void LJJII(WebView webView, String str, String str2) {
        C1GXO c1gxo;
        try {
            C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
            if (c1gxnLJIILIIL == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
                return;
            }
            c1gxo.LJIILJJIL(webView, str, str2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "reportDirectly", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public final void LJJIIJ(WebView webView, String str, String str2) {
        String strLJIIIZ = LJIIIZ(webView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(strLJIIIZ);
        ((HashMap) LJIIIZ).put(StringBuilderCache.release(sb), str2);
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        try {
            if (!LJIJI()) {
                C2337571GVk c2337571GVk = this.LJ;
                c2337571GVk.getClass();
                if (HybridMonitor.getInstance().isAbTestEnable()) {
                    c2337571GVk.LIZ = System.currentTimeMillis();
                    return;
                }
                return;
            }
            LJJIIJZLJL(webView, str);
        } catch (Exception e) {
            try {
                CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "opagsta7inn", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
            } catch (Exception e2) {
                CatcherTrace.reportThrowable(e2, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "opagsta7", "java/lang/Exception", ProfileManager.VERSION);
                C2337581GVl.LIZ();
            }
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void saveData(WebView webView, String str, JSONObject jSONObject) {
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo;
        try {
            if (!LJIJI() || !LJIJJ(webView) || (c1gxnLJIILIIL = LJIILIIL(webView)) == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
                return;
            }
            c1gxo.LJIL(webView, str, jSONObject);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "sad", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // X.InterfaceC1547160qFr
    public final void LIZLLL(View view, C1549030qIs c1549030qIs, C1549050qIu c1549050qIu) {
        WebView webView;
        C1GXO c1gxo;
        try {
            if (!LJIJI()) {
                return;
            }
            if (view != null && (view instanceof WebView)) {
                webView = (WebView) view;
                if (LJIJJ(webView) && LJI(webView) && (c1gxo = LJIILIIL(webView).LIZIZ) != null) {
                    c1gxo.LJIILIIL(webView, c1549030qIs, c1549050qIu);
                    return;
                }
            } else {
                webView = null;
            }
            C1GXY.LJJIII().LJIILIIL(webView, c1549030qIs, c1549050qIu);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hcon4er", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleRequestError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo;
        try {
            if (LJIJI() && webView != null && webResourceRequest != null && webResourceError != null && LJIJJ(webView) && LJI(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && LJIJJLI(c1gxnLJIILIIL.LJIIJ) && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                c1gxo.LJIJ(webView, webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), webResourceError.getErrorCode(), webResourceError.getDescription().toString(), 0);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hreerinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleRequestHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        C1GXN c1gxnLJIILIIL;
        C1GXO c1gxo;
        try {
            if (LJIJI() && webView != null && webResourceRequest != null && webResourceResponse != null && LJIJJ(webView) && LJI(webView) && (c1gxnLJIILIIL = LJIILIIL(webView)) != null && LJIJJLI(c1gxnLJIILIIL.LJIIJ) && (c1gxo = c1gxnLJIILIIL.LIZIZ) != null) {
                c1gxo.LJIJ(webView, webResourceRequest.getUrl().toString(), webResourceRequest.isForMainFrame(), 0, webResourceResponse.getReasonPhrase(), webResourceResponse.getStatusCode());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hrehterinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // com.bytedance.android.monitor.webview.ITTLiveWebViewMonitorHelper
    public final void handleRequestError(WebView webView, int i, String str, String str2) {
        try {
            LJIJI();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "hreerinn", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public final void LJIIIIZZ(WebView webView, String str, String str2, String str3) {
        C1GXO c1gxo;
        try {
            C1GXN c1gxnLJIILIIL = LJIILIIL(webView);
            if (c1gxnLJIILIIL == null || (c1gxo = c1gxnLJIILIIL.LIZIZ) == null) {
                return;
            }
            c1gxo.LIZJ(webView, str, str2, str3);
            LJJIII(webView, "loc_after_tti");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "cov", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    @Override // X.C1GZ9
    public final void LJ(WebView webView, String str, String str2, String str3, String str4, String str5) {
        JSONObject jSONObject;
        String str6;
        String strLIZ = str;
        JSONObject jSONObjectLJIIIZ = C1GVX.LJIIIZ(str3);
        JSONObject jSONObjectLJIIIZ2 = C1GVX.LJIIIZ(str4);
        JSONObject jSONObjectLJIIIZ3 = C1GVX.LJIIIZ(str5);
        try {
            if (webView != null) {
                InterfaceC2338471GYw interfaceC2338471GYwLJIILJJIL = LJIILJJIL(webView);
                String str7 = "";
                ITTLiveWebViewMonitor iTTLiveWebViewMonitor = null;
                if (interfaceC2338471GYwLJIILJJIL == null) {
                    jSONObject = null;
                } else {
                    jSONObject = new JSONObject();
                    C2338141GXp c2338141GXp = (C2338141GXp) interfaceC2338471GYwLJIILJJIL;
                    C1GXE c1gxe = LJIIIIZZ;
                    C1GXN c1gxnLJIILIIL = c1gxe.LJIILIIL(c2338141GXp.LIZ);
                    if (c1gxnLJIILIIL == null) {
                        str6 = "";
                    } else {
                        str6 = c1gxnLJIILIIL.LIZ;
                    }
                    C1GVX.LJIIIIZZ(jSONObject, "virtual_aid", str6);
                    C1GXN c1gxnLJIILIIL2 = c1gxe.LJIILIIL(c2338141GXp.LIZ);
                    if (c1gxnLJIILIIL2 != null) {
                        str7 = c1gxnLJIILIIL2.LJIJJLI;
                    }
                    if (TextUtils.isEmpty(strLIZ)) {
                        strLIZ = c2338141GXp.LIZ();
                    }
                }
                C1GXN c1gxnLJIILIIL3 = LJIILIIL(webView);
                if (c1gxnLJIILIIL3 != null) {
                    iTTLiveWebViewMonitor = c1gxnLJIILIIL3.LJII;
                }
                LJIIJJI(str7, strLIZ, str2, jSONObjectLJIIIZ, jSONObjectLJIIIZ2, jSONObjectLJIIIZ3, jSONObject, iTTLiveWebViewMonitor);
                return;
            }
            LJIIJJI("", strLIZ, str2, jSONObjectLJIIIZ, jSONObjectLJIIIZ2, jSONObjectLJIIIZ3, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.mon.we.TTLiveWebViewMonitorHelper", "customReportInner", "java/lang/Exception", ProfileManager.VERSION);
            C2337581GVl.LIZ();
        }
    }

    public static void LJIIJJI(String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, JSONObject jSONObject4, ITTLiveWebViewMonitor iTTLiveWebViewMonitor) throws JSONException {
        if (jSONObject4 == null) {
            jSONObject4 = new JSONObject();
        }
        C1GVX.LJFF(jSONObject4, "platform", 0);
        C1GXQ c1gxq = new C1GXQ(str3);
        c1gxq.LIZIZ = str;
        c1gxq.LIZ = str2;
        c1gxq.LIZLLL = jSONObject;
        c1gxq.LJ = jSONObject2;
        c1gxq.LJFF = jSONObject3;
        c1gxq.LJII = jSONObject4;
        c1gxq.LJIIIZ = true;
        c1gxq.LJIIJ = iTTLiveWebViewMonitor;
        HybridMonitor.getInstance().customReport(c1gxq.LIZ());
    }
}
