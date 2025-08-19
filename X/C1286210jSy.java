package X;

import android.text.TextUtils;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0jSy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1286210jSy implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (TextUtils.isEmpty(request.header("x-tt-trace-log"))) {
            C1284570jQK c1284570jQK = C1286200jSx.LIZ;
            if (c1284570jQK.u) {
                if (c1284570jQK.LJIIJ() && c1284570jQK.j) {
                    builderNewBuilder.addHeader("x-tt-trace-log", "01");
                } else if (c1284570jQK.i == 1 && c1284570jQK.j) {
                    builderNewBuilder.addHeader("x-tt-trace-log", "02");
                }
            }
        }
        return chain.proceed(builderNewBuilder.build());
    }
}
