package X;

import android.webkit.WebView;
import com.bytedance.android.live.browser.jsbridge.base.AppInfoResultModel;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.bullet.core.model.context.ContextProviderFactory;
import java.util.Iterator;
import java.util.List;
import org.json.JSONObject;

/* renamed from: X.0oT4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1478470oT4 extends AbstractC1410700mhl<JSONObject, AppInfoResultModel> {
    public final WebView a;
    public C1478480oT5 b;
    public TokenCert c = TokenCert.with("bpea-appInfoMethod_jsb_get_network_access");

    public final boolean LJIIIIZZ() {
        List<String> list;
        WebView webView = this.a;
        if (webView != null && webView.getUrl() != null) {
            if (this.b == null) {
                this.b = new SSettingKey<C1478480oT5>() { // from class: X.0oT6
                    {
                        new C1478480oT5();
                        new C1478480oT5();
                    }
                }.getValue();
            }
            C1478480oT5 c1478480oT5 = this.b;
            if (c1478480oT5 != null && (list = c1478480oT5.LIZ) != null && list.size() != 0) {
                String url = this.a.getUrl();
                Iterator<String> it = this.b.LIZ.iterator();
                while (it.hasNext()) {
                    if (it.next().contains(url)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public C1478470oT4(WebView webView) {
        this.a = webView;
    }

    public C1478470oT4(ContextProviderFactory contextProviderFactory) {
        this.a = (WebView) contextProviderFactory.provideInstance(WebView.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x01b8  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r10, com.bytedance.ies.web.jsbridge2.CallContext r11) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1478470oT4.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
