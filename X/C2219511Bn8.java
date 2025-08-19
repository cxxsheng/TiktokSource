package X;

import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebView;
import com.example.webviewclient_hook_library.ICallback;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.1Bn8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2219511Bn8 implements ICallback {
    public static final C2219511Bn8 LIZ = new C2219511Bn8();

    @Override // com.example.webviewclient_hook_library.ICallback
    public final boolean callback(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        String str;
        String originalUrl;
        String url;
        String title;
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        if (renderProcessGoneDetail.didCrash()) {
            str = "crash";
        } else {
            str = "system kill";
        }
        eventJsonBuilderNewBuilder.addValuePair("exit_type", str);
        eventJsonBuilderNewBuilder.addValuePair("renderer_priority", Integer.valueOf(renderProcessGoneDetail.rendererPriorityAtExit()));
        eventJsonBuilderNewBuilder.addValuePair("WebView", webView.getClass().getCanonicalName());
        if (webView.getOriginalUrl() != null) {
            originalUrl = webView.getOriginalUrl();
        } else {
            originalUrl = "original_url is Null";
        }
        eventJsonBuilderNewBuilder.addValuePair("original_url", originalUrl);
        if (webView.getUrl() != null) {
            url = webView.getUrl();
        } else {
            url = "url is Null";
        }
        eventJsonBuilderNewBuilder.addValuePair("url", url);
        if (webView.getTitle() != null) {
            title = webView.getTitle();
        } else {
            title = "title is Null";
        }
        eventJsonBuilderNewBuilder.addValuePair(MiPushMessage.KEY_TITLE, title);
        boolean zDidCrash = renderProcessGoneDetail.didCrash();
        TerminalMonitor.monitorStatusRate("aweme_webview_render_exception", zDidCrash ? 1 : 0, eventJsonBuilderNewBuilder.build());
        return true;
    }
}
