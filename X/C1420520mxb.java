package X;

import com.ss.android.ugc.aweme.cert_api.IAwemeCert;
import org.json.JSONObject;

/* renamed from: X.0mxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final /* synthetic */ class C1420520mxb implements IAwemeCert.FaceLiveProxyCallback {
    public final /* synthetic */ InterfaceC1416040mqN a;

    @Override // com.ss.android.ugc.aweme.cert_api.IAwemeCert.FaceLiveProxyCallback
    public final void onDetectFaceLiveFinish(boolean z, int i, int i2, String str, String str2, JSONObject jSONObject) {
        this.a.onDetectFaceLiveFinish(z, i, i2, str, str2, jSONObject);
    }
}
