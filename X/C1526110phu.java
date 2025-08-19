package X;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1526110phu implements WebResourceRequest {
    public final InterfaceC1526160phz LIZ;

    @Override // android.webkit.WebResourceRequest
    public final String getMethod() {
        return "GET";
    }

    @Override // android.webkit.WebResourceRequest
    public final boolean hasGesture() {
        return false;
    }

    @Override // android.webkit.WebResourceRequest
    public final boolean isRedirect() {
        return false;
    }

    @Override // android.webkit.WebResourceRequest
    public final boolean isForMainFrame() {
        return this.LIZ.isForMainFrame();
    }

    @Override // android.webkit.WebResourceRequest
    public final Map<String, String> getRequestHeaders() {
        Map<String, String> requestHeaders = this.LIZ.getRequestHeaders();
        if (requestHeaders == null) {
            return new LinkedHashMap();
        }
        return requestHeaders;
    }

    @Override // android.webkit.WebResourceRequest
    public final Uri getUrl() {
        Uri url = this.LIZ.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "request.url");
        return url;
    }

    public C1526110phu(InterfaceC1526160phz request) {
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = request;
    }
}
