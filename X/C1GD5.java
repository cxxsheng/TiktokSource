package X;

import Y.ARunnableS98S0300000_50;
import com.bytedance.pia.core.bridge.channel.WebViewPort;
import com.bytedance.pia.core.utils.ThreadUtil;
import com.google.gson.JsonObject;

/* renamed from: X.1GD5, reason: invalid class name */
/* loaded from: classes47.dex */
public final /* synthetic */ class C1GD5 implements InterfaceC1508420pFN {
    public final /* synthetic */ WebViewPort LIZ;
    public final /* synthetic */ Boolean LIZIZ;

    public /* synthetic */ C1GD5(WebViewPort webViewPort, Boolean bool) {
        this.LIZ = webViewPort;
        this.LIZIZ = bool;
    }

    @Override // X.InterfaceC1508420pFN
    public final void accept(Object obj) {
        WebViewPort webViewPort = this.LIZ;
        webViewPort.getClass();
        ThreadUtil.LIZJ(new ARunnableS98S0300000_50(webViewPort, this.LIZIZ, (JsonObject) obj, 2));
    }
}
