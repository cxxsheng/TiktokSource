package X;

import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSS, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSS {
    public static final <T extends BaseResponse> C0LSQ<T> LIZ(Call<T> call) {
        Intrinsics.checkNotNullParameter(call, "<this>");
        SsResponse<T> ssResponseExecute = call.execute();
        T tBody = ssResponseExecute.body();
        if (ssResponseExecute.isSuccessful() && tBody.status_code == 0) {
            C0LSP c0lsp = new C0LSP(tBody);
            c0lsp.LIZIZ = ssResponseExecute.headers();
            return c0lsp;
        }
        C0LSO c0lso = new C0LSO(new Exception(ssResponseExecute.body().message));
        c0lso.LIZIZ = ssResponseExecute.headers();
        return c0lso;
    }
}
