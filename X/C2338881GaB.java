package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.lynx.webview.glue.TTWebViewPlugin;
import com.bytedance.lynx.webview.glue.TTWebViewPluginFactory;

/* renamed from: X.1GaB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2338881GaB implements TTWebViewPluginFactory {
    public final IHybridComponent LIZ;

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final String name() {
        return "ttplugin/webcast_alpha_video";
    }

    public C2338881GaB(IHybridComponent iHybridComponent) {
        this.LIZ = iHybridComponent;
    }

    @Override // com.bytedance.lynx.webview.glue.TTWebViewPluginFactory
    public final TTWebViewPlugin create(Object obj) {
        return new C2338811Ga4(obj);
    }
}
