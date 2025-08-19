package X;

import android.util.SparseArray;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1GaH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338941GaH {
    public static final TransmitHandler LJ;
    public final SparseArray<InterfaceC1683140tnB> LIZ = new SparseArray<>();
    public final SparseArray<InterfaceC2339011GaO> LIZIZ = new SparseArray<>();
    public final SparseArray<List<C2339001GaN>> LIZJ = new SparseArray<>();
    public WebView LIZLLL;

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mr_");
        sb.append(C2338941GaH.class.getSimpleName());
        StringBuilderCache.release(sb);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "NativeBridge_<clinit>_sMainHandler");
        LJ = transmitHandler;
    }

    public C2338941GaH(WebView webView) {
        this.LIZLLL = webView;
        LJ.post(new RunnableC2338931GaG(this, String.format(Locale.US, "window.byted_mixrender_config = {mixrender_component_support_list:%s}", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(C0CYN.LIZ)))));
        this.LIZLLL.addJavascriptInterface(this, "byted_mixrender_native");
    }

    @JavascriptInterface
    public void callback(int i, String str) {
        C1810810x76 c1810810x76;
        C1810810x76 c1810810x762 = C1810810x76.LIZJ;
        try {
            JSONObject jSONObject = new JSONObject(str);
            c1810810x76 = new C1810810x76(jSONObject.optInt("status"), jSONObject.optJSONObject("data"));
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.mix27.br.InvokeResult", "fjstr", "org/json/JSONException", ProfileManager.VERSION);
            c1810810x76 = null;
        }
        InterfaceC1683140tnB interfaceC1683140tnB = this.LIZ.get(i);
        if (interfaceC1683140tnB != null) {
            interfaceC1683140tnB.LIZ(c1810810x76);
            this.LIZ.remove(i);
        }
    }

    @JavascriptInterface
    public String invokeSync(String str, String str2) {
        if ("getFeatures".equals(str)) {
            return new C1810810x76(0, new JSONObject(C0CYN.LIZ)).LIZ();
        }
        return C1810810x76.LIZLLL.LIZ();
    }

    public final void LIZ(int i, final int i2, String str, String str2) {
        JSONObject jSONObject;
        InterfaceC2339011GaO interfaceC2339011GaO = this.LIZIZ.get(i);
        if (interfaceC2339011GaO == null) {
            return;
        }
        InterfaceC1683140tnB interfaceC1683140tnB = null;
        try {
            jSONObject = new JSONObject(str2);
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ly.we.mix27.br.NativeBridge", "processInvoke", "org/json/JSONException", ProfileManager.VERSION);
            jSONObject = null;
        }
        if (i2 >= 0) {
            interfaceC1683140tnB = new InterfaceC1683140tnB() { // from class: X.1GaI
                @Override // X.InterfaceC1683140tnB
                public final void LIZ(C1810810x76 c1810810x76) {
                    String strReplace;
                    C2338941GaH c2338941GaH = this.LIZIZ;
                    int i3 = i2;
                    c2338941GaH.getClass();
                    if (c1810810x76 != null) {
                        strReplace = c1810810x76.LIZ().replace("\\", "\\\\");
                    } else {
                        strReplace = "null";
                    }
                    C2338941GaH.LJ.post(new RunnableC2338931GaG(c2338941GaH, String.format(Locale.US, "byted_mixrender_web.callback(%d,'%s')", Integer.valueOf(i3), strReplace)));
                }
            };
        }
        interfaceC2339011GaO.LIZIZ(str, jSONObject, interfaceC1683140tnB);
    }

    @JavascriptInterface
    public void invoke(int i, String str, String str2, int i2) {
        if (this.LIZIZ.get(i) == null) {
            if (this.LIZJ.get(i) == null) {
                this.LIZJ.put(i, new LinkedList());
            }
            this.LIZJ.get(i).add(new C2339001GaN(str, str2, i2));
            return;
        }
        LIZ(i, i2, str, str2);
    }
}
