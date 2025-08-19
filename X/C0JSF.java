package X;

import android.net.Uri;
import android.os.Build;
import android.webkit.WebResourceRequest;
import com.bytedance.ies.bullet.service.base.web.IWebResourceRequest;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JSF, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0JSF implements IWebResourceRequest {
    public final /* synthetic */ WebResourceRequest LIZ;

    @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceRequest
    public final boolean getHasGesture() {
        return this.LIZ.hasGesture();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceRequest
    public final CharSequence getMethod() {
        return this.LIZ.getMethod();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceRequest
    public final boolean isForMainFrame() {
        return this.LIZ.isForMainFrame();
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceRequest
    public final Map<String, String> getRequestHeaders() {
        Map<String, String> requestHeaders = this.LIZ.getRequestHeaders();
        if (requestHeaders == null) {
            return MapsKt__MapsKt.emptyMap();
        }
        return requestHeaders;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceRequest
    public final Uri getUrl() {
        Uri url = this.LIZ.getUrl();
        Intrinsics.checkNotNullExpressionValue(url, "getUrl()");
        return url;
    }

    @Override // com.bytedance.ies.bullet.service.base.web.IWebResourceRequest
    public final boolean isRedirect() {
        if (Build.VERSION.SDK_INT >= 24) {
            return this.LIZ.isRedirect();
        }
        return false;
    }

    public C0JSF(WebResourceRequest webResourceRequest) {
        this.LIZ = webResourceRequest;
    }
}
