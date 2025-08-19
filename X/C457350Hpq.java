package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import java.util.LinkedHashMap;
import org.json.JSONObject;

/* renamed from: X.0Hpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457350Hpq implements C08DH {
    public final /* synthetic */ INetworkExecutor.Callback LIZ;

    public C457350Hpq(INetworkExecutor.Callback callback) {
        this.LIZ = callback;
    }

    @Override // X.C08DH
    public final void LIZIZ(Integer num, Throwable th) {
        this.LIZ.onRequestFailed(th);
    }

    @Override // X.C08DH
    public final void LIZ(JSONObject jSONObject, String str, LinkedHashMap<String, String> linkedHashMap, Integer num, boolean z) {
        INetworkExecutor.Callback callback = this.LIZ;
        INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
        httpResponse.setBodyString(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        httpResponse.setHeaderMap(linkedHashMap);
        if (num != null) {
            httpResponse.setStatusCode(num.intValue());
        }
        callback.onRequestSucceed(httpResponse);
    }
}
