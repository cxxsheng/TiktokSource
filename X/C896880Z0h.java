package X;

import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import com.bytedance.ies.bullet.kit.web.WebKitView;
import com.bytedance.ies.bullet.service.base.IKitViewService;
import com.ss.android.ugc.aweme.discover.webview.SearchWebInjectData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896880Z0h {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IKitViewService iKitViewService, String rawData, String extraData) {
        WebKitView webKitView;
        SSWebView sSWebView;
        ContextProviderFactory contextProviderFactory;
        Intrinsics.checkNotNullParameter(rawData, "rawData");
        Intrinsics.checkNotNullParameter(extraData, "extraData");
        if ((iKitViewService instanceof WebKitView) && (webKitView = (WebKitView) iKitViewService) != null && (sSWebView = webKitView.h) != null) {
            SearchWebInjectData searchWebInjectData = new SearchWebInjectData();
            searchWebInjectData.LIZ = rawData;
            searchWebInjectData.LIZIZ = extraData;
            sSWebView.addJavascriptInterface(searchWebInjectData, "rawData");
            InterfaceC895170YxM contextProviderFactory2 = ((WebKitView) iKitViewService).getContextProviderFactory();
            if ((contextProviderFactory2 instanceof ContextProviderFactory) && (contextProviderFactory = (ContextProviderFactory) contextProviderFactory2) != null) {
                contextProviderFactory.registerHolder(SearchWebInjectData.class, searchWebInjectData);
            }
        }
    }
}
