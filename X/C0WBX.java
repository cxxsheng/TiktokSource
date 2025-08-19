package X;

import Y.ARunnableS45S1100000_20;
import android.webkit.JavascriptInterface;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.accountseal.view.SealWebView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;
import t.TimonTransmit;

/* renamed from: X.0WBX, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WBX {
    public InterfaceC823370WBo LIZ;
    public WebView LIZIZ;
    public final C823410WBs LIZJ = new C823410WBs();

    public final void LIZ(String jsCode) {
        Intrinsics.checkNotNullParameter(jsCode, "jsCode");
        WebView webView = this.LIZIZ;
        if (webView != null) {
            TimonTransmit.android_view_View_post(webView, new ARunnableS45S1100000_20(this, jsCode, 0));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("callJsCode ====== ");
        sb.append(jsCode);
        StringBuilderCache.release(sb);
    }

    public C0WBX(InterfaceC823370WBo interfaceC823370WBo, SealWebView sealWebView) {
        WebSettings settings;
        this.LIZ = interfaceC823370WBo;
        this.LIZIZ = sealWebView;
        WebView webView = this.LIZIZ;
        if (webView != null && (settings = webView.getSettings()) != null) {
            settings.setJavaScriptEnabled(true);
        }
        WebView webView2 = this.LIZIZ;
        if (webView2 != null) {
            webView2.addJavascriptInterface(new Object() { // from class: X.0WBk
                @JavascriptInterface
                public final void offMethodParams(String str) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("JS called method ======= offMethodParams(");
                    sb.append(str);
                    sb.append(')');
                    StringBuilderCache.release(sb);
                    C823410WBs c823410WBs = this.LIZ.LIZJ;
                    c823410WBs.getClass();
                    c823410WBs.LIZ.remove(str);
                }

                @JavascriptInterface
                public final void onMethodParams(String str) {
                    Intrinsics.checkNotNullParameter(str, "str");
                    try {
                        Intrinsics.checkNotNullExpressionValue(JSONObjectProtectorUtils.getString(new JSONObject(str), "__callback_id"), "obj.getString(CALL_BACK_ID)");
                    } catch (JSONException e) {
                        CatcherTrace.reportThrowable(e, "c.b.acc10.met1.JsBridgeModule$AndroidJsInterface", "onMethodParams", "org/json/JSONException", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                    }
                }

                @JavascriptInterface
                public final void callMethodParams(String str) throws JSONException {
                    Intrinsics.checkNotNullParameter(str, "str");
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("JS called method ======= callMethodParams(");
                    sb.append(str);
                    sb.append(')');
                    StringBuilderCache.release(sb);
                    C0WBX c0wbx = this.LIZ;
                    InterfaceC823370WBo interfaceC823370WBo2 = c0wbx.LIZ;
                    if (interfaceC823370WBo2 != null) {
                        C823410WBs c823410WBs = c0wbx.LIZJ;
                        c823410WBs.getClass();
                        C823480WBz c823480WBz = new C823480WBz(c0wbx, str);
                        if (c823480WBz.LIZIZ != null) {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.put("name", c823480WBz.LIZIZ);
                            C0WKZ.LIZ("self_unpunish_bridge_2_sdk", jSONObject);
                            HashMap<String, InterfaceC823350WBm> map = c823410WBs.LIZ;
                            String str2 = c823480WBz.LIZIZ;
                            Intrinsics.checkNotNull(str2);
                            InterfaceC823350WBm interfaceC823350WBm = map.get(str2);
                            if (interfaceC823350WBm != null) {
                                interfaceC823350WBm.LIZ(interfaceC823370WBo2, c823480WBz);
                            }
                        }
                    }
                }
            }, "androidJsBridge");
        }
    }
}
