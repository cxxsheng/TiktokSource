package X;

import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.bytedance.ies.argus.bean.ArgusVerifyAction;
import com.bytedance.ies.argus.util.CommonUtils;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0pei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524130pei extends AbstractC1523970peS<C1524210peq> {
    public final WebView LIZIZ;
    public final WebResourceRequest LIZJ;
    public final WebResourceResponse LIZLLL;
    public final WebViewClient LJ;

    @Override // com.bytedance.ies.argus.api.params.BaseAspectParams
    public final AbstractC1523690pe0 LJI() {
        return new C1524210peq(0);
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZLLL(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        return LIZJ(action);
    }

    @Override // X.AbstractC1524090pee
    public final JSONObject LIZJ(ArgusVerifyAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        JSONObject jSONObject = new JSONObject();
        CommonUtils commonUtils = CommonUtils.LIZ;
        String string = this.LIZJ.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "request.url.toString()");
        commonUtils.getClass();
        C03BY.LIZIZ("request_url", CommonUtils.LJFF(string), jSONObject);
        C03BY.LIZIZ("origin_request_url", this.LIZJ.getUrl().toString(), jSONObject);
        return jSONObject;
    }

    public C1524130pei(WebView webView, WebResourceRequest request, WebResourceResponse webResourceResponse, WebViewClient webViewClient) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(webViewClient, "webViewClient");
        this.LIZIZ = webView;
        this.LIZJ = request;
        this.LIZLLL = webResourceResponse;
        this.LJ = webViewClient;
    }
}
