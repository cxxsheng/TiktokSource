package X;

import android.webkit.WebView;
import com.bytedance.android.monitorV2.webview.IWebViewMonitorHelper;
import com.bytedance.android.monitorV2.webview.WebViewMonitorHelper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pjg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1527210pjg implements InterfaceC1482300oZF {
    public static final C1527210pjg LIZ = new C1527210pjg();

    @Override // X.InterfaceC1482300oZF
    public final void LIZ(WebView webView, String str, String method, int i, String str2) {
        Intrinsics.checkNotNullParameter(method, "method");
    }

    @Override // X.InterfaceC1482300oZF
    public final void LIZJ(IWebViewMonitorHelper.Config config) {
    }

    @Override // X.InterfaceC1482300oZF
    public final void initConfig(C1GXN c1gxn) {
    }

    @Override // X.InterfaceC1482300oZF
    public final IWebViewMonitorHelper.Config LIZIZ() {
        IWebViewMonitorHelper.Config configBuildConfig = WebViewMonitorHelper.getInstance().buildConfig();
        Intrinsics.checkNotNullExpressionValue(configBuildConfig, "buildConfig(...)");
        return configBuildConfig;
    }

    @Override // X.InterfaceC1482300oZF
    public final C1GXN buildConfig() {
        C1GXE.LJII.getClass();
        return new C1GXN();
    }
}
