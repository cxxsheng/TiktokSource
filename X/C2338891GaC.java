package X;

import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;

/* renamed from: X.1GaC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338891GaC implements TTWebViewPluginFactory {
    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "ttplugin/webcast_video";
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(Object obj) {
        return new C2338821Ga5(obj);
    }
}
