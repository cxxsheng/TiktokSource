package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import java.util.Map;
import okhttp3.Headers;
import okhttp3.Interceptor;
import okhttp3.Request;
import okhttp3.Response;

/* renamed from: X.0j45, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270780j45 implements Interceptor {
    @Override // okhttp3.Interceptor
    public final Response intercept(Interceptor.Chain chain) {
        Map<String, String> mapTryAddOecSecurityFactor;
        Request request = chain.request();
        if (ProfileManager.VERSION.equals(request.headers().get("x-metasec-bypass-mssdk"))) {
            Request.Builder builderNewBuilder = request.newBuilder();
            builderNewBuilder.removeHeader("x-metasec-bypass-mssdk");
            return chain.proceed(builderNewBuilder.build());
        }
        Map<String, String> mapTryAddSecurityFactor = NetworkParams.tryAddSecurityFactor(request.url().toString(), request.headers().toMultimap());
        if (ProfileManager.VERSION.equals(request.headers().get("x-tt-oec-opaque-enable"))) {
            mapTryAddOecSecurityFactor = NetworkParams.tryAddOecSecurityFactor(request.url().toString(), request.headers().toMultimap());
        } else {
            mapTryAddOecSecurityFactor = null;
        }
        if (mapTryAddSecurityFactor == null && mapTryAddOecSecurityFactor == null) {
            return chain.proceed(request);
        }
        Request.Builder builder = new Request.Builder();
        builder.url(request.url());
        builder.method(request.method(), request.body());
        builder.tag(request.tag());
        Headers.Builder builderNewBuilder2 = request.headers().newBuilder();
        if (mapTryAddSecurityFactor != null) {
            for (Map.Entry<String, String> entry : mapTryAddSecurityFactor.entrySet()) {
                builderNewBuilder2.add(entry.getKey(), entry.getValue());
            }
        }
        if (mapTryAddOecSecurityFactor != null) {
            for (Map.Entry<String, String> entry2 : mapTryAddOecSecurityFactor.entrySet()) {
                builderNewBuilder2.add(entry2.getKey(), entry2.getValue());
            }
        }
        builderNewBuilder2.removeAll("x-tt-oec-opaque-enable");
        builder.headers(builderNewBuilder2.build());
        return chain.proceed(builder.build());
    }
}
