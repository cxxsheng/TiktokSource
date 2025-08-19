package X;

import android.os.Looper;
import android.webkit.WebView;
import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.facebook.drawee.backends.pipeline.Fresco;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;

/* renamed from: X.1GaF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338921GaF implements TTWebViewPluginFactory {
    public static final TransmitHandler LIZJ;
    public final Map<Integer, C2338961GaJ> LIZ = new HashMap();
    public C2338941GaH LIZIZ;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "mixrender";
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Mr_");
        sb.append(C2338921GaF.class.getSimpleName());
        StringBuilderCache.release(sb);
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "MixRenderPluginManager_<clinit>_sMainHandler");
        LIZJ = transmitHandler;
    }

    public final void LIZIZ() {
        Iterator it = ((HashMap) this.LIZ).values().iterator();
        while (it.hasNext()) {
            C2338961GaJ c2338961GaJ = (C2338961GaJ) it.next();
            it.remove();
            c2338961GaJ.LIZLLL();
        }
        C2338941GaH c2338941GaH = this.LIZIZ;
        c2338941GaH.LIZ.clear();
        c2338941GaH.LIZIZ.clear();
        c2338941GaH.LIZJ.clear();
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(Object obj) {
        return new C2338961GaJ(obj, this);
    }

    public C2338921GaF(WebView webView) {
        Fresco.initialize(webView.getContext());
        this.LIZIZ = new C2338941GaH(webView);
    }

    public static void LIZ(Runnable runnable) {
        if (Looper.myLooper() == GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()) {
            runnable.run();
        } else {
            LIZJ.post(runnable);
        }
    }
}
