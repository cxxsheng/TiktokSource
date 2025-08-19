package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.live.browser.jsbridge.utils.GyroscopeHelper;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.ies.web.jsbridge2.JsBridge2;

/* renamed from: X.0pDH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1507120pDH extends AbstractC1410670mhi<C1507130pDI, Object> {
    public JsBridge2 a;
    public IHybridComponent b;
    public final TokenCert c = TokenCert.Companion.with("bpea-requestOrientationPermission_jsb_request_gyroscope_orientation");

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        GyroscopeHelper.a.LIZIZ();
        this.a = null;
        this.b = null;
    }

    public C1507120pDH(JsBridge2 jsBridge2) {
        this.a = jsBridge2;
    }

    /* JADX WARN: Removed duplicated region for block: B:37:0x00e2  */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void invoke(java.lang.Object r18, com.bytedance.ies.web.jsbridge2.CallContext r19) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1507120pDH.invoke(java.lang.Object, com.bytedance.ies.web.jsbridge2.CallContext):void");
    }
}
