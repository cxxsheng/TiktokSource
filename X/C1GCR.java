package X;

import Y.ARunnableS181S0200000_50;
import Y.ARunnableS386S0100000_50;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.bytedance.pia.core.plugins.PiaPropsPlugin;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.google.gson.JsonElement;
import java.lang.ref.WeakReference;

/* renamed from: X.1GCR, reason: invalid class name */
/* loaded from: classes47.dex */
public class C1GCR implements C1FSC {
    public final InterfaceC2332971GDs LIZIZ;
    public final WeakReference<WebView> LIZJ;

    @JavascriptInterface
    public String getManifest() {
        return LIZ("getManifest");
    }

    @JavascriptInterface
    public String getPageConfig() {
        return LIZ("getPageConfig");
    }

    @Override // X.C1FSC
    public final void release() {
        ThreadUtil.LIZIZ(new ARunnableS386S0100000_50(this, 16));
    }

    public final String LIZ(String str) {
        C2332391GBm c2332391GBm;
        JsonElement jsonElement;
        Object obj = this.LIZIZ.get("ctx-pia-runtime");
        if (!(obj instanceof C2332391GBm) || (c2332391GBm = (C2332391GBm) obj) == null) {
            return null;
        }
        AbstractC2332661GCn abstractC2332661GCnLJFF = c2332391GBm.LJFF("pia_props");
        if (!(abstractC2332661GCnLJFF instanceof PiaPropsPlugin) || (jsonElement = ((PiaPropsPlugin) abstractC2332661GCnLJFF).LIZJ.get(str)) == null) {
            return null;
        }
        return jsonElement.getAsString();
    }

    public C1GCR(InterfaceC2332971GDs interfaceC2332971GDs, WebView webView) {
        this.LIZIZ = interfaceC2332971GDs;
        this.LIZJ = new WeakReference<>(webView);
        ThreadUtil.LIZIZ(new ARunnableS181S0200000_50(this, webView, 12));
    }
}
