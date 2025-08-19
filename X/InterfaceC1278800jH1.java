package X;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.ss.android.ugc.aweme.net.model.InterceptContext;

/* renamed from: X.0jH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public interface InterfaceC1278800jH1 {
    InterceptContext<WebResourceRequest, WebResourceResponse> onShouldInterceptRequest(InterceptContext<WebResourceRequest, WebResourceResponse> interceptContext);

    InterceptContext<String, WebResourceResponse> onShouldInterceptRequestUrl(InterceptContext<String, WebResourceResponse> interceptContext);
}
