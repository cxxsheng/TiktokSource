package X;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.bytedance.ies.bullet.core.BulletContext;
import com.bytedance.ies.bullet.kit.web.SSWebView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0W9m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C822830W9m {
    public final InterfaceC822740W9d LIZ;
    public final C1517380pTp LIZIZ;

    public C822830W9m(InterfaceC822740W9d innerLifeCycle) {
        Intrinsics.checkNotNullParameter(innerLifeCycle, "innerLifeCycle");
        this.LIZ = innerLifeCycle;
        this.LIZIZ = new C1517380pTp();
    }

    public final void LIZIZ(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ.loadUrl(url);
        C1517380pTp c1517380pTp = this.LIZIZ;
        c1517380pTp.getClass();
        if (StringsKt__StringsJVMKt.startsWith$default(url, "javascript", false, 2, null)) {
            c1517380pTp.LIZ(url);
        }
    }

    public final WebResourceResponse LIZJ(final WebResourceRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        if (!this.LIZ.LJ(request.getUrl())) {
            return null;
        }
        InterfaceC1526160phz interfaceC1526160phz = new InterfaceC1526160phz() { // from class: X.0W9g
            @Override // X.InterfaceC1526160phz
            public final /* synthetic */ Map getOptions() {
                return null;
            }

            @Override // X.InterfaceC1526160phz
            public final Map<String, String> getRequestHeaders() {
                return request.getRequestHeaders();
            }

            @Override // X.InterfaceC1526160phz
            public final Uri getUrl() {
                return request.getUrl();
            }

            @Override // X.InterfaceC1526160phz
            public final boolean isForMainFrame() {
                return request.isForMainFrame();
            }
        };
        C0WAR c0warLIZIZ = this.LIZ.LIZIZ(interfaceC1526160phz);
        if (c0warLIZIZ != null) {
            return new WebResourceResponse(c0warLIZIZ.getMimeType(), c0warLIZIZ.LIZIZ(), c0warLIZIZ.getData());
        }
        C0WAR c0warLJFF = this.LIZ.LJFF(interfaceC1526160phz, null);
        if (c0warLJFF == null) {
            return null;
        }
        return new WebResourceResponse(c0warLJFF.getMimeType(), c0warLJFF.LIZIZ(), c0warLJFF.getData());
    }

    public final void LIZ(SSWebView webView, BulletContext bulletContext) {
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(bulletContext, "bulletContext");
        C1517380pTp c1517380pTp = this.LIZIZ;
        c1517380pTp.getClass();
        c1517380pTp.LIZ = bulletContext;
        this.LIZ.LIZJ(this.LIZIZ);
        this.LIZ.LJI(webView);
    }
}
