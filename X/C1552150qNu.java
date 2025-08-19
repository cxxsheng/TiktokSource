package X;

import android.view.View;
import android.webkit.WebView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.bullet.core.container.IBulletContainer;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qNu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1552150qNu extends AbstractC1506330pC0 {
    @Override // com.bytedance.ies.bullet.service.base.bridge.IGenericBridgeMethod
    public final String getName() {
        return "getPageData";
    }

    @Override // X.AbstractC1506330pC0, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public final Aweme LIZIZ() {
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = C1033090csi.LIZ.LIZ();
        if (interfaceC1549190qJ8LIZ != null) {
            return interfaceC1549190qJ8LIZ.getCardAweme();
        }
        return null;
    }

    public static Map LIZJ() {
        C1549510qJe c1549510qJe = C1033090csi.LIZ;
        if (c1549510qJe.LIZ() == null) {
            return new LinkedHashMap();
        }
        InterfaceC1549190qJ8 interfaceC1549190qJ8LIZ = c1549510qJe.LIZ();
        Intrinsics.checkNotNull(interfaceC1549190qJ8LIZ);
        return interfaceC1549190qJ8LIZ.getCardDataMap();
    }

    public final WebView LIZLLL() {
        View viewRealView;
        IKitViewService kitView;
        WebView webView;
        IESJsBridge jsBridge = getJsBridge();
        if (jsBridge == null || (webView = jsBridge.getWebView()) == null) {
            IBulletContainer kitContainerApi = getKitContainerApi();
            if (kitContainerApi == null || (kitView = kitContainerApi.getKitView()) == null || (viewRealView = kitView.realView()) == null || !(viewRealView instanceof WebView)) {
                viewRealView = null;
            }
            if (!(viewRealView instanceof WebView)) {
                return null;
            }
            return (WebView) viewRealView;
        }
        return webView;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1552150qNu(ContextProviderFactory contextProviderFactory) {
        super(contextProviderFactory);
        Intrinsics.checkNotNullParameter(contextProviderFactory, "contextProviderFactory");
    }

    /* JADX WARN: Removed duplicated region for block: B:131:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0221  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x0248  */
    /* JADX WARN: Removed duplicated region for block: B:159:0x024a  */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0258  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x025c  */
    /* JADX WARN: Removed duplicated region for block: B:201:0x02d9  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00b9  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00bf A[PHI: r4
      0x00bf: PHI (r4v11 org.json.JSONObject) = 
      (r4v3 org.json.JSONObject)
      (r4v7 org.json.JSONObject)
      (r4v8 org.json.JSONObject)
      (r4v12 org.json.JSONObject)
      (r4v13 org.json.JSONObject)
     binds: [B:207:0x0307, B:47:0x00bd, B:43:0x00a9, B:35:0x008d, B:25:0x006d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00f7  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0036  */
    @Override // X.AbstractC1506330pC0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void handle(org.json.JSONObject r9, X.InterfaceC537170KvI r10) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 803
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1552150qNu.handle(org.json.JSONObject, X.0KvI):void");
    }
}
