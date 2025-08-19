package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.Callback;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.ttnet.utils.RetrofitUtils;
import com.ss.android.excitingvideo.INetworkListener;
import com.ss.android.excitingvideo.model.Response;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18nr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21435218nr implements Callback<String> {
    public final /* synthetic */ INetworkListener.NetworkCallback a;
    public final /* synthetic */ C21435118nq b;

    public C21435218nr(INetworkListener.NetworkCallback networkCallback, C21435118nq c21435118nq) {
        this.a = networkCallback;
        this.b = c21435118nq;
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onFailure(Call<String> call, Throwable t2) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(t2, "t");
        C21435118nq c21435118nq = this.b;
        INetworkListener.NetworkCallback networkCallback = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network error, http response code = -1 , message = ");
        sb.append(t2);
        String strRelease = StringBuilderCache.release(sb);
        c21435118nq.getClass();
        C21435118nq.LIZJ(strRelease, networkCallback);
    }

    @Override // com.bytedance.retrofit2.Callback
    public final void onResponse(Call<String> call, SsResponse<String> response) {
        Intrinsics.checkNotNullParameter(call, "call");
        Intrinsics.checkNotNullParameter(response, "response");
        INetworkListener.NetworkCallback networkCallback = this.a;
        Response.Builder builder = new Response.Builder();
        builder.httpCode(response.code());
        builder.httpBody(response.body());
        builder.LIZ.LIZJ = RetrofitUtils.getHeaderValueIgnoreCase(response.headers(), "x-tt-logid");
        builder.errorCode(response.code());
        StringBuilder sb = StringBuilderCache.get();
        sb.append("network error, http response code = ");
        sb.append(response.code());
        sb.append(" , message = ");
        sb.append(response.body());
        builder.errorMessage(StringBuilderCache.release(sb));
        networkCallback.onResponse(builder.build());
    }
}
