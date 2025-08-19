package X;

import Y.ACallableS48S0300000_10;
import com.benchmark.collection.ByteBenchV2;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.mime.TypedInput;

/* renamed from: X.1Dj5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2267961Dj5 implements Callback<TypedInput> {
    public final /* synthetic */ ByteBenchV2 a;

    public C2267961Dj5(ByteBenchV2 byteBenchV2) {
        this.a = byteBenchV2;
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<TypedInput> call, SsResponse<TypedInput> ssResponse) {
        C2268111DjK.LIZ(new ACallableS48S0300000_10(this, ssResponse, call, 0), C2268111DjK.LJ);
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<TypedInput> call, Throwable th) {
        if (th instanceof HttpResponseException) {
            HttpResponseException httpResponseException = (HttpResponseException) th;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onFailure: ");
            sb.append(httpResponseException.getStatusCode());
            sb.append("----");
            sb.append(httpResponseException.getMessage());
            StringBuilderCache.release(sb);
            C1784050wPw.LIZIZ("BytebenchV2");
        }
        C1784050wPw.LIZ("BytebenchV2");
        this.a.LIZ.LIZ(103, -1, th.getMessage());
    }
}
