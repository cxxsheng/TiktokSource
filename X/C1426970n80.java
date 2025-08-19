package X;

import android.webkit.WebView;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import org.json.JSONObject;

/* renamed from: X.0n80, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1426970n80 extends BaseStatelessMethod<JSONObject, JSONObject> {
    public final WebView a;

    public C1426970n80(WebView webView) {
        this.a = webView;
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0088  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatelessMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final org.json.JSONObject invoke(org.json.JSONObject r6, com.bytedance.ies.web.jsbridge2.CallContext r7) throws org.json.JSONException {
        /*
            r5 = this;
            org.json.JSONObject r6 = (org.json.JSONObject) r6
            java.lang.String r0 = "params"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            java.lang.String r0 = "context"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "type"
            java.lang.String r3 = r6.optString(r0)
            r2 = 1
            if (r3 == 0) goto L88
            int r1 = r3.hashCode()
            r0 = -892481550(0xffffffffcacdcff2, float:-6744057.0)
            if (r1 == r0) goto L80
            r0 = -677145915(0xffffffffd7a392c5, float:-3.59701531E14)
            if (r1 == r0) goto L70
            r0 = 3015911(0x2e04e7, float:4.226191E-39)
            if (r1 != r0) goto L88
            java.lang.String r0 = "back"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L88
            android.webkit.WebView r0 = r5.a
            if (r0 == 0) goto L37
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_goBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_goBack(r0)
        L37:
            r1 = 1
        L38:
            org.json.JSONObject r4 = new org.json.JSONObject
            r4.<init>()
            java.lang.String r0 = "code"
            r4.put(r0, r1)
            org.json.JSONObject r3 = new org.json.JSONObject
            r3.<init>()
            android.webkit.WebView r0 = r5.a
            if (r0 == 0) goto L6e
            boolean r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_security_web_MultiPlatformSecurityLancet_canGoBack_com_bytedance_ies_security_lancet_web_SecLinkLancet_canGoBack(r0)
            if (r0 != r2) goto L6e
            r1 = 1
        L52:
            java.lang.String r0 = "canGoBack"
            r3.put(r0, r1)
            android.webkit.WebView r0 = r5.a
            if (r0 == 0) goto L6c
            boolean r0 = r0.canGoForward()
            if (r0 != r2) goto L6c
        L61:
            java.lang.String r0 = "canGoForward"
            r3.put(r0, r2)
            java.lang.String r0 = "data"
            r4.put(r0, r3)
            return r4
        L6c:
            r2 = 0
            goto L61
        L6e:
            r1 = 0
            goto L52
        L70:
            java.lang.String r0 = "forward"
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto L88
            android.webkit.WebView r0 = r5.a
            if (r0 == 0) goto L37
            r0.goForward()
            goto L37
        L80:
            java.lang.String r0 = "status"
            boolean r0 = r3.equals(r0)
            if (r0 != 0) goto L37
        L88:
            r1 = 0
            goto L38
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1426970n80.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):java.lang.Object");
    }
}
