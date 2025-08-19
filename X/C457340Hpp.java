package X;

import android.text.TextUtils;
import com.bytedance.ies.tools.prefetch.INetworkExecutor;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.HashMap;
import java.util.List;

/* renamed from: X.0Hpp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C457340Hpp implements Callback<String> {
    public final /* synthetic */ INetworkExecutor.Callback a;
    public final /* synthetic */ C455840HnP b;

    public C457340Hpp(C455840HnP c455840HnP, INetworkExecutor.Callback callback) {
        this.b = c455840HnP;
        this.a = callback;
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<String> call, Throwable th) {
        INetworkExecutor.Callback callback = this.a;
        if (callback != null) {
            callback.onRequestFailed(th);
        }
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
        if (this.a != null) {
            INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
            if (ssResponse != null) {
                httpResponse.setStatusCode(ssResponse.code());
                C455840HnP c455840HnP = this.b;
                List<Header> listHeaders = ssResponse.headers();
                c455840HnP.getClass();
                HashMap map = new HashMap();
                for (Header header : listHeaders) {
                    map.put(header.getName(), header.getValue());
                }
                httpResponse.setHeaderMap(map);
                if (!TextUtils.isEmpty(ssResponse.body())) {
                    httpResponse.setBodyString(ssResponse.body());
                } else {
                    httpResponse.setBodyString("");
                }
            }
            this.a.onRequestSucceed(httpResponse);
        }
    }
}
