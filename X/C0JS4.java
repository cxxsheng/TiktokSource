package X;

import android.os.Build;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.minigame.merge.app.miniapp.business.launch.contextservice.LaunchScheduler;
import com.example.webviewclient_hook_library.WebViewClientUtils;

/* renamed from: X.0JS4, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JS4 extends WebViewClient {
    public final BdpAppContext LIZ;

    public C0JS4(BdpAppContext bdpAppContext) {
        this.LIZ = bdpAppContext;
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        LaunchScheduler launchScheduler;
        BdpLogger.e("BaseWebViewClient", "onRenderProcessGone");
        Boolean boolValueOf = null;
        if (Build.VERSION.SDK_INT >= 26 && renderProcessGoneDetail != null) {
            boolValueOf = Boolean.valueOf(renderProcessGoneDetail.didCrash());
        }
        BdpAppContext bdpAppContext = this.LIZ;
        if (bdpAppContext != null && (launchScheduler = (LaunchScheduler) bdpAppContext.getService(LaunchScheduler.class)) != null) {
            launchScheduler.onRenderProcessGone(boolValueOf);
        }
        return WebViewClientUtils.insertActionInMethod(webView, renderProcessGoneDetail);
    }
}
