package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GZE, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GZE implements ValueCallback<String> {
    public static long LJIIL;
    public boolean LIZ;
    public final C1GZH LIZIZ = new C1GZH();
    public final WeakReference<WebView> LIZJ;
    public final WebView LIZLLL;
    public final List<String> LJ;
    public final InterfaceC20308614Rt LJFF;
    public final boolean LJI;
    public final String LJII;
    public int LJIIIIZZ;
    public final TransmitHandler LJIIIZ;
    public String LJIIJ;
    public final C1GZF LJIIJJI;

    public static boolean LIZJ(String str) {
        if (!TextUtils.isEmpty(str) && (str.startsWith("http") || str.startsWith("https"))) {
            return false;
        }
        if (TextUtils.equals("about:blank", str) || (str != null && str.length() > 9 && str.substring(0, 10).equalsIgnoreCase("javascript"))) {
            return true;
        }
        return false;
    }

    @Override // android.webkit.ValueCallback
    public final void onReceiveValue(String str) {
        String str2 = str;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2) && !TextUtils.equals("{}", str2)) {
            try {
                JSONObject jSONObject = new JSONObject(str2);
                if (jSONObject.has("detailGetWebViewData")) {
                    this.LJIIJ = JSONObjectProtectorUtils.getString(jSONObject, "detailGetWebViewData");
                    SystemClock.uptimeMillis();
                }
                jSONObject.has("detailClearWebViewData");
                jSONObject.has("detailEnableDomData");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.h5.h5b", "orec1va", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public final void LIZ(boolean z, boolean z2) {
        if (this.LIZ) {
            return;
        }
        this.LIZ = true;
        C1GZH c1gzh = this.LIZIZ;
        if (c1gzh.LJIIIIZZ) {
            return;
        }
        if (!z && z2) {
            return;
        }
        c1gzh.LJIIIZ = true;
    }

    public final void LIZIZ(C1GZE c1gze, String str) {
        WebView webView = this.LIZLLL;
        if (webView != null && this.LJI) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttwebview:/*");
            sb.append(str);
            sb.append("*/;");
            webView.evaluateJavascript(StringBuilderCache.release(sb), c1gze);
        }
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.1GZF] */
    public C1GZE(WebView webView, List<String> list, InterfaceC20308614Rt interfaceC20308614Rt, C1GYO c1gyo) {
        boolean z;
        String webViewType;
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "H5BlankScreenMonitor_<init>_mHandler");
        this.LJIIIZ = transmitHandler;
        this.LJIIJJI = new Runnable() { // from class: X.1GZF
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                WeakReference<WebView> weakReference = this.a.LIZJ;
                if (weakReference != null && weakReference.get() != null) {
                    this.a.LIZIZ.getClass();
                    this.a.LIZIZ.getClass();
                    final C1GZE c1gze = this.a;
                    c1gze.getClass();
                    int i = c1gze.LJIIIIZZ + 1;
                    c1gze.LJIIIIZZ = i;
                    if (i < 3) {
                        c1gze.LJIIIZ.postDelayed(this, 1000L);
                        return;
                    }
                    WebView webView2 = c1gze.LIZLLL;
                    if (webView2 == null) {
                        return;
                    }
                    try {
                        webView2.evaluateJavascript("javascript:var result = {};var timing = window.performance && window.performance.timing;result.dom_ready = timing.domComplete - timing.domInteractive;", null);
                        c1gze.LIZLLL.evaluateJavascript("javascript:result", new ValueCallback<String>() { // from class: X.1GZG
                            @Override // android.webkit.ValueCallback
                            public final void onReceiveValue(String str) {
                                try {
                                    if (JSONObjectProtectorUtils.getLong(new JSONObject(str), "dom_ready") <= 0) {
                                        C1GZH c1gzh = c1gze.LIZIZ;
                                        c1gzh.LJIIJ = -4;
                                        c1gzh.LJIIIIZZ = true;
                                    }
                                    c1gze.LIZ(true, false);
                                } catch (JSONException e) {
                                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.h5.H5BlankScreenMonitor$2", "orec1va", "org/json/JSONException", ProfileManager.VERSION);
                                }
                            }
                        });
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.s.a.u.aw.hy.mon.h5.h5b", "injjsttespagfin1", "java/lang/Exception", ProfileManager.VERSION);
                    }
                }
            }
        };
        this.LIZJ = new WeakReference<>(webView);
        this.LIZLLL = webView;
        this.LJ = list;
        this.LJFF = interfaceC20308614Rt;
        if (c1gyo != null && c1gyo.isTTWebView()) {
            z = true;
        } else {
            z = false;
        }
        this.LJI = z;
        if (c1gyo != null) {
            webViewType = c1gyo.getWebViewType();
        } else {
            webViewType = "";
        }
        this.LJII = webViewType;
    }
}
