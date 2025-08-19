package X;

import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0j2d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public class C1269880j2d implements Interceptor {
    public Response LIZ(Interceptor.Chain chain) {
        throw null;
    }

    public boolean LIZIZ() {
        return true;
    }

    public static boolean LIZJ(Request request) {
        if (request != null && request.url() != null && C1290670jaA.LIZIZ(request.url().toString())) {
            return true;
        }
        return false;
    }

    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        if (LIZIZ() && LIZJ(request)) {
            return LIZ(chain);
        }
        return chain.proceed(chain.request());
    }
}
