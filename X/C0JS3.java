package X;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.thread.ThreadPools;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.bpea.hybrid.WebViewPageContextProvider;
import com.minigame.merge.miniapp.util.MimeTypeUtil;
import com.ss.android.ugc.aweme.bullet.experiments.HostLancetType;
import com.ss.android.ugc.aweme.net.NetWorkMonitorGlobalConfig;
import com.ss.android.ugc.aweme.net.model.InterceptActionEnum;
import com.ss.android.ugc.aweme.net.model.InterceptContext;
import com.ss.android.ugc.aweme.net.monitor.NetWorkMonitorManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.FileInputStream;
import org.json.JSONException;

/* renamed from: X.0JS3, reason: invalid class name */
/* loaded from: classes4.dex */
public class C0JS3 extends C0JS2 {
    public final /* synthetic */ boolean[] LIZLLL;
    public final /* synthetic */ int LJ;
    public final /* synthetic */ RunnableC491020J7h LJFF;

    @Override // X.C0JS2, android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        if (C0WN4.LIZIZ(webView, HostLancetType.WebViewClientLancet)) {
            super.onPageFinished(webView, str);
        } else {
            WebViewPageContextProvider.INSTANCE.getAndAddPageContainer(webView).loadNewUrl(str);
            super.onPageFinished(webView, str);
        }
        if (!TextUtils.isEmpty(str) && this.LJFF.i.isSameUri(Uri.parse(str), this.LJFF.b)) {
            C0J9U.LJFF(new Runnable() { // from class: X.0J7o
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C0JS3 c0js3 = this.a;
                    if (c0js3.LIZLLL[0]) {
                        ((C0J4D) c0js3.LJFF.c).LIZ(true, 0, null, c0js3.LJ);
                    } else {
                        ((C0J4D) c0js3.LJFF.c).LIZ(false, 1001, "load failed", c0js3.LJ);
                    }
                }
            }, ThreadPools.longIO(), true);
        }
    }

    @Override // X.C0JS2, android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        if (!NetWorkMonitorGlobalConfig.isReady()) {
            return LJ(webView, webResourceRequest);
        }
        InterceptContext<WebResourceRequest, WebResourceResponse> interceptContextOnShouldInterceptRequest = NetWorkMonitorManager.instance.onShouldInterceptRequest(new InterceptContext<>(webResourceRequest, null, webView, null, null, InterceptActionEnum.CONTINUE));
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.INTERCEPT && interceptContextOnShouldInterceptRequest.getResponse() != null) {
            return interceptContextOnShouldInterceptRequest.getResponse();
        }
        if (interceptContextOnShouldInterceptRequest.getAction() == InterceptActionEnum.EXCEPTION && interceptContextOnShouldInterceptRequest.getException() != null) {
            throw interceptContextOnShouldInterceptRequest.getException();
        }
        return LJ(interceptContextOnShouldInterceptRequest.getWebView(), interceptContextOnShouldInterceptRequest.getRequest());
    }

    public final WebResourceResponse LJ(WebView webView, WebResourceRequest webResourceRequest) {
        if (webResourceRequest != null && webResourceRequest.getUrl() != null) {
            Uri url = webResourceRequest.getUrl();
            String scheme = url.getScheme();
            String path = url.getPath();
            if (this.LJFF.d && TextUtils.equals(scheme, "file") && !TextUtils.isEmpty(path) && !path.startsWith(this.LJFF.e)) {
                try {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(this.LJFF.e);
                    sb.append(path);
                    File file = new File(StringBuilderCache.release(sb));
                    if (file.getCanonicalPath().startsWith(this.LJFF.e) && file.exists()) {
                        return new WebResourceResponse(MimeTypeUtil.LIZ(url.toString()), "UTF-8", new FileInputStream(file));
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.mi.me.m.ext11.con7.ModalWebViewControl$2$1", "com_minigame_merge_miniapp_extraWeb_control_ModalWebViewControl$2$1__shouldInterceptRequest$___twin___", "java/lang/Exception", ProfileManager.VERSION);
                    AppBrandLogger.e("ModalWebViewControl", "shouldInterceptRequest", e);
                }
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }
        return super.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // X.C0JS2, android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        if (this.LJFF.i.isSameUri(webResourceRequest.getUrl(), this.LJFF.b)) {
            this.LIZLLL[0] = false;
        }
        super.onReceivedError(webView, webResourceRequest, webResourceError);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0JS3(RunnableC491020J7h runnableC491020J7h, BdpAppContext bdpAppContext, boolean[] zArr, int i) {
        super(bdpAppContext);
        this.LJFF = runnableC491020J7h;
        this.LIZLLL = zArr;
        this.LJ = i;
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        if (!TextUtils.isEmpty(str2) && this.LJFF.i.isSameUri(Uri.parse(str2), this.LJFF.b)) {
            this.LIZLLL[0] = false;
        }
        C484670Iso appContext = this.LJFF.i.getAppContext();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openModalWebView onReceivedError errorCode:");
        sb.append(i);
        sb.append(" description:");
        sb.append(str);
        sb.append("failingUrl:");
        sb.append(str2);
        C482310Ip0.LJJJJIZL(appContext, StringBuilderCache.release(sb));
        super.onReceivedError(webView, i, str, str2);
    }
}
