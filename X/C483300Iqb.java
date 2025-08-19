package X;

import android.webkit.WebView;
import com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebLoadListener;
import com.bytedance.bdp.app.miniapp.ttwebview.IBdpTTWebViewExtension;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Iqb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C483300Iqb implements BdpTTWebSupportService {
    public static final C483300Iqb b = new C483300Iqb();
    public final /* synthetic */ BdpTTWebSupportService a = (BdpTTWebSupportService) BdpManager.getInst().getService(BdpTTWebSupportService.class);

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final IBdpTTWebViewExtension createTTWebViewExtension(WebView webview) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        return this.a.createTTWebViewExtension(webview);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void executeHotReload() {
        this.a.executeHotReload();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final String getFailInfo() {
        return this.a.getFailInfo();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final String getLastDeleteReason() {
        return this.a.getLastDeleteReason();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final String getLoadSoVersionCode() {
        return this.a.getLoadSoVersionCode();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final long[] getV8pipeInterfaces() {
        return this.a.getV8pipeInterfaces();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final BdpTTWebSupportService.TTWebSdkState getWebSdkState() {
        return this.a.getWebSdkState();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean hasExecuteHotReload() {
        return this.a.hasExecuteHotReload();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isFeatureSupport(int i) {
        return this.a.isFeatureSupport(i);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isFeatureSupport(int i, int i2) {
        return this.a.isFeatureSupport(i, i2);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebSdkInit() {
        return this.a.isTTWebSdkInit();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebSdkSharedPrefEnable() {
        return this.a.isTTWebSdkSharedPrefEnable();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebView() {
        return this.a.isTTWebView();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean isTTWebView(WebView webview) {
        Intrinsics.checkNotNullParameter(webview, "webview");
        return this.a.isTTWebView(webview);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void preConnectHost(String url, int i) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.a.preConnectHost(url, i);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final boolean pullSettings(long j) {
        return this.a.pullSettings(j);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void registerSpecificEventListener() {
        this.a.registerSpecificEventListener();
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void setTTWebDebuggingEnabled(boolean z) {
        this.a.setTTWebDebuggingEnabled(z);
    }

    @Override // com.bytedance.bdp.app.miniapp.ttwebview.BdpTTWebSupportService
    public final void tryDownloadKernel(boolean z, IBdpTTWebLoadListener listener, String processName) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(processName, "processName");
        this.a.tryDownloadKernel(z, listener, processName);
    }
}
