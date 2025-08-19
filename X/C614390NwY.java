package X;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.ec.core.hybrid.ECHybridMonitorHelper;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NwY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C614390NwY {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(IECLiveHybridComponent target, Map values) {
        WebView webView;
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(values, "values");
        ECHybridMonitorHelper.INSTANCE.getClass();
        if (!values.isEmpty()) {
            View implView = target.getImplView();
            if ((implView instanceof WebView) && (webView = (WebView) implView) != null) {
                IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
                for (Map.Entry entry : values.entrySet()) {
                    webViewMonitorHelper.addContext(webView, (String) entry.getKey(), (String) entry.getValue());
                }
            }
        }
    }
}
