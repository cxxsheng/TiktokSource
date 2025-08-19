package com.bytedance.android.ec.core.hybrid;

import android.view.View;
import android.webkit.WebView;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import com.lynx.tasm.LynxView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECHybridMonitorHelper {
    public static final ECHybridMonitorHelper INSTANCE = new ECHybridMonitorHelper();

    public void addContextToMonitor(IECLiveHybridComponent target, Map<String, String> values) {
        Intrinsics.checkNotNullParameter(target, "target");
        Intrinsics.checkNotNullParameter(values, "values");
        if (values.isEmpty()) {
            return;
        }
        View implView = target.getImplView();
        if (implView instanceof LynxView) {
            LynxViewMonitor instance = LynxViewMonitor.Companion.getINSTANCE();
            for (Map.Entry<String, String> entry : values.entrySet()) {
                instance.LIZ((LynxView) implView, entry.getKey(), entry.getValue());
            }
            return;
        }
        if (implView instanceof WebView) {
            IWebViewMonitorHelper webViewMonitorHelper = WebViewMonitorHelper.getInstance();
            for (Map.Entry<String, String> entry2 : values.entrySet()) {
                webViewMonitorHelper.addContext((WebView) implView, entry2.getKey(), entry2.getValue());
            }
        }
    }
}
