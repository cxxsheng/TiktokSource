package com.bytedance.android.live.network.impl.interceptor;

import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes13.dex */
public class ApiRequestInterceptor implements Interceptor {
    public static volatile ApiRequestInterceptor b;
    public final List<String> a;

    public ApiRequestInterceptor() {
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        arrayList.add("https://aweme.snssdk.com/luckycat/aweme/v1/");
    }

    public static ApiRequestInterceptor LIZ() {
        if (b == null) {
            synchronized (ApiRequestInterceptor.class) {
                if (b == null) {
                    b = new ApiRequestInterceptor();
                }
            }
        }
        return b;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        Iterator it = ((ArrayList) this.a).iterator();
        while (it.hasNext()) {
            if (request.getUrl().startsWith((String) it.next())) {
                return chain.proceed(request);
            }
        }
        String path = request.getPath();
        if (path != null && !path.isEmpty() && !path.endsWith("/")) {
            int iIndexOf = request.getUrl().indexOf(path) + path.length();
            StringBuilder sb = StringBuilderCache.get();
            sb.append(request.getUrl().substring(0, iIndexOf));
            sb.append("/");
            sb.append(request.getUrl().substring(iIndexOf));
            String strRelease = StringBuilderCache.release(sb);
            if (new SSettingKey<Boolean>() { // from class: X.0OoL
                {
                    Boolean bool = Boolean.TRUE;
                }
            }.getValue().booleanValue()) {
                Request.Builder builderNewBuilder = request.newBuilder();
                builderNewBuilder.url(strRelease);
                return chain.proceed(builderNewBuilder.build());
            }
            return chain.proceed(new Request(request.getMethod(), strRelease, request.getHeaders(), request.getBody(), request.getPriorityLevel(), request.isResponseStreaming(), request.getMaxLength(), request.isAddCommonParam(), request.getExtraInfo()));
        }
        return chain.proceed(request);
    }
}
