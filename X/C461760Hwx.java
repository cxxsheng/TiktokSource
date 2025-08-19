package X;

import android.text.TextUtils;
import com.bytedance.ies.bullet.prefetchv2.INetworkExecutor;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Hwx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461760Hwx implements Callback<String> {
    public final /* synthetic */ C455850HnQ a;
    public final /* synthetic */ INetworkExecutor.Callback b;

    public C461760Hwx(C455850HnQ c455850HnQ, INetworkExecutor.Callback callback) {
        this.a = c455850HnQ;
        this.b = callback;
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<String> call, Throwable th) {
        INetworkExecutor.Callback callback = this.b;
        if (th == null) {
            th = new RuntimeException("throwable is null");
        }
        callback.onRequestFailed(th);
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<String> call, SsResponse<String> ssResponse) {
        String name;
        String value;
        INetworkExecutor.HttpResponse httpResponse = new INetworkExecutor.HttpResponse();
        if (ssResponse != null) {
            httpResponse.setStatusCode(ssResponse.code());
            C455850HnQ c455850HnQ = this.a;
            List<Header> listHeaders = ssResponse.headers();
            c455850HnQ.getClass();
            HashMap map = new HashMap();
            if (listHeaders != null) {
                for (Header header : listHeaders) {
                    if (header != null && (name = header.getName()) != null && (!StringsKt__StringsKt.isBlank(name)) && (value = header.getValue()) != null && (!StringsKt__StringsKt.isBlank(value))) {
                        String name2 = header.getName();
                        Intrinsics.checkExpressionValueIsNotNull(name2, "it.name");
                        String value2 = header.getValue();
                        Intrinsics.checkExpressionValueIsNotNull(value2, "it.value");
                        map.put(name2, value2);
                    }
                }
            }
            httpResponse.setHeaderMap(map);
            if (!TextUtils.isEmpty(ssResponse.body())) {
                httpResponse.setBodyString(ssResponse.body());
            } else {
                httpResponse.setBodyString("");
            }
        }
        this.b.onRequestSucceed(httpResponse);
    }
}
