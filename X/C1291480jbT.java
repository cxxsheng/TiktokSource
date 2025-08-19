package X;

import com.bytedance.frameworks.baselib.netx.partner.mutable.MutableUrl;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Response;
import com.bytedance.retrofit2.mime.TypedInput;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jbT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1291480jbT<T> {
    public final MutableUrl LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final C1288920jXL LIZLLL;
    public final TypedInput LJ;
    public final Object LJFF;
    public final T LJI;
    public final TypedInput LJII;
    public final SsResponse<T> LJIIIIZZ;

    public final SsResponse<T> LIZ() {
        Response response = new Response(this.LIZ.LIZIZ(), this.LIZIZ, this.LIZJ, this.LIZLLL.LIZIZ(), this.LJ);
        response.setExtraInfo(this.LJFF);
        if (this.LJIIIIZZ.isSuccessful()) {
            SsResponse<T> ssResponseSuccess = SsResponse.success(this.LJI, response);
            Intrinsics.checkNotNullExpressionValue(ssResponseSuccess, "SsResponse.success(successBody, response)");
            return ssResponseSuccess;
        }
        SsResponse<T> ssResponseError = SsResponse.error(this.LJII, response);
        Intrinsics.checkNotNullExpressionValue(ssResponseError, "SsResponse.error<T>(errorBody, response)");
        return ssResponseError;
    }

    public C1291480jbT(SsResponse<T> originSsResponse) {
        Intrinsics.checkNotNullParameter(originSsResponse, "originSsResponse");
        this.LJIIIIZZ = originSsResponse;
        Response responseRaw = originSsResponse.raw();
        Intrinsics.checkNotNullExpressionValue(responseRaw, "originSsResponse.raw()");
        MutableUrl mutableUrlLIZJ = MutableUrl.LIZJ(responseRaw.getUrl());
        Intrinsics.checkNotNullExpressionValue(mutableUrlLIZJ, "MutableUrl.parseUrl(originResponse.url)");
        this.LIZ = mutableUrlLIZJ;
        this.LIZIZ = responseRaw.getStatus();
        String reason = responseRaw.getReason();
        Intrinsics.checkNotNullExpressionValue(reason, "originResponse.reason");
        this.LIZJ = reason;
        List<Header> headers = responseRaw.getHeaders();
        Intrinsics.checkNotNullExpressionValue(headers, "originResponse.headers");
        this.LIZLLL = new C1288920jXL(headers);
        this.LJ = responseRaw.getBody();
        this.LJFF = responseRaw.getExtraInfo();
        this.LJI = originSsResponse.body();
        this.LJII = originSsResponse.errorBody();
        originSsResponse.getRetrofitMetrics();
    }
}
