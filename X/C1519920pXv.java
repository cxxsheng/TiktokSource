package X;

import Y.ARunnableS356S0100000_20;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.AbstractBridge;
import com.bytedance.ies.web.jsbridge2.Environment;
import com.bytedance.ies.web.jsbridge2.ISafeWebView;
import com.bytedance.ies.web.jsbridge2.Js2JavaCall;
import com.bytedance.ies.web.jsbridge2.JsBridgeException;
import com.bytedance.ies.web.jsbridge2.TimeLineEvent;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.concurrent.CopyOnWriteArrayList;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0pXv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1519920pXv extends AbstractBridge {
    public String LJIILIIL;
    public WebView LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;
    public ISafeWebView LJIIZILJ;

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIILLIIL() {
        super.LJIILLIIL();
        this.LJIILJJIL.removeJavascriptInterface(this.LJIILIIL);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final String LJI() {
        WebView webView = this.LJIILJJIL;
        if (webView instanceof ISafeWebView) {
            String safeUrl = ((ISafeWebView) webView).getSafeUrl();
            if (TextUtils.isEmpty(safeUrl)) {
                return this.LJIILJJIL.getUrl();
            }
            return safeUrl;
        }
        ISafeWebView iSafeWebView = this.LJIIZILJ;
        if (iSafeWebView != null) {
            String safeUrl2 = iSafeWebView.getSafeUrl();
            if (TextUtils.isEmpty(safeUrl2)) {
                return this.LJIILJJIL.getUrl();
            }
            return safeUrl2;
        }
        boolean z = this.LJIILL;
        boolean z2 = this.LJIILLIIL;
        if (z && z2 && webView != 0 && !(webView instanceof ISafeWebView)) {
            TimonTransmit.android_view_View_post(webView, new ARunnableS356S0100000_20(webView, 6));
        }
        return this.LJIILJJIL.getUrl();
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final Context LJFF(Environment environment) {
        Context context = environment.LJFF;
        if (context != null) {
            return context;
        }
        WebView webView = environment.LIZ;
        if (webView != null) {
            return webView.getContext();
        }
        throw new IllegalStateException("WebView cannot be null!");
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIIZ(Environment environment) {
        this.LJIILL = environment.LJI;
        this.LJIILLIIL = environment.LJIJI;
        WebView webView = environment.LIZ;
        this.LJIILJJIL = webView;
        String str = environment.LIZLLL;
        this.LJIILIIL = str;
        if (!environment.LJIILJJIL) {
            webView.addJavascriptInterface(this, str);
        }
        this.LJIIZILJ = environment.LJJI;
    }

    @JavascriptInterface
    public void invokeMethod(final String str) {
        if (!this.released) {
            C1519850pXo c1519850pXo = new C1519850pXo();
            c1519850pXo.LIZLLL();
            c1519850pXo.LIZ = TimeLineEvent.Constants.LABEL_PRE_CALL_ORIGIN_URL;
            final TimeLineEvent timeLineEventLIZIZ = c1519850pXo.LIZIZ();
            this.LIZLLL.post(new Runnable() { // from class: X.0pXx
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    Js2JavaCall js2JavaCallLIZJ;
                    if (this.released) {
                        return;
                    }
                    try {
                        js2JavaCallLIZJ = this.LIZJ(new JSONObject(str));
                        if (js2JavaCallLIZJ != null) {
                            ((CopyOnWriteArrayList) js2JavaCallLIZJ.LIZLLL).add(timeLineEventLIZIZ);
                        }
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.ie.web.jsb2.AbstractBridge$2", "ru", "org/json/JSONException", ProfileManager.VERSION);
                        js2JavaCallLIZJ = null;
                    }
                    if (Js2JavaCall.LIZ(js2JavaCallLIZJ)) {
                        if (js2JavaCallLIZJ != null) {
                            C1519850pXo c1519850pXo2 = new C1519850pXo();
                            c1519850pXo2.LIZJ(str, "value");
                            c1519850pXo2.LIZJ("call_invalid_1", MiPushCommandMessage.KEY_REASON);
                            c1519850pXo2.LIZ("label_abstract_bridge_reject", js2JavaCallLIZJ.LIZLLL);
                            AbstractBridge abstractBridge = this;
                            abstractBridge.LIZ(3, abstractBridge.LJI(), js2JavaCallLIZJ.methodName, "call_invalid_1", js2JavaCallLIZJ.LIZLLL);
                            this.LIZLLL(C1429420nBx.LIZ(new JsBridgeException(js2JavaCallLIZJ.LIZ, "Failed to parse invocation.")), js2JavaCallLIZJ);
                            return;
                        }
                        return;
                    }
                    this.LJIILL(js2JavaCallLIZJ);
                }
            });
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("javascript:");
        sb.append(this.LJIILIIL);
        sb.append("._handleMessageFromToutiao(");
        sb.append(str);
        sb.append(")");
        LJIJ(StringBuilderCache.release(sb));
    }

    public final void LJIJ(final String str) {
        if (this.released || TextUtils.isEmpty(str)) {
            return;
        }
        Runnable runnable = new Runnable() { // from class: X.0pXw
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.b.released) {
                    return;
                }
                this.b.LJIILJJIL.evaluateJavascript(str, null);
            }
        };
        if (Looper.myLooper() != GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            this.LIZLLL.post(runnable);
        } else {
            runnable.run();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.AbstractBridge
    public final void LJIIL(String str, Js2JavaCall js2JavaCall) {
        if (js2JavaCall != null && !TextUtils.isEmpty(js2JavaCall.iFrameUrl)) {
            String str2 = js2JavaCall.iFrameUrl;
            LJIJ(String.format("javascript:(function(){   const iframe = document.querySelector(atob('%s'));   if (iframe && iframe.contentWindow) {        iframe.contentWindow.postMessage(%s, atob('%s'));   }})()", Base64.encodeToString(String.format("iframe[src=\"%s\"", str2).getBytes(), 2), str, Base64.encodeToString(str2.getBytes(), 2)));
            return;
        }
        LJIIJ(str);
    }
}
