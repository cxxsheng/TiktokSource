package com.bytedance.android.gamecp.common.network.biz.impl.interceptor;

import android.text.TextUtils;
import com.bytedance.android.gamecp.host_api.GameCpTargetUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import com.bytedance.retrofit2.mime.TypedByteArray;
import com.bytedance.retrofit2.mime.TypedOutput;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* loaded from: classes21.dex */
public class ApiRequestInterceptor implements Interceptor {
    public static volatile ApiRequestInterceptor c;
    public Map<String, String> a;
    public final List<String> b;

    public ApiRequestInterceptor() {
        ArrayList arrayList = new ArrayList();
        this.b = arrayList;
        arrayList.add("https://aweme.snssdk.com/luckycat/aweme/v1/");
    }

    public static ApiRequestInterceptor LIZ() {
        if (c == null) {
            synchronized (ApiRequestInterceptor.class) {
                if (c == null) {
                    c = new ApiRequestInterceptor();
                }
            }
        }
        return c;
    }

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        boolean z;
        Request request = chain.request();
        Iterator it = ((ArrayList) this.b).iterator();
        while (it.hasNext()) {
            if (request.getUrl().startsWith((String) it.next())) {
                return chain.proceed(request);
            }
        }
        String path = request.getPath();
        if (path != null && !path.isEmpty()) {
            TypedOutput body = request.getBody();
            String url = request.getUrl();
            if (!path.endsWith("/")) {
                int iIndexOf = request.getUrl().indexOf(path) + path.length();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(request.getUrl().substring(0, iIndexOf));
                sb.append("/");
                sb.append(request.getUrl().substring(iIndexOf));
                url = StringBuilderCache.release(sb);
                z = true;
            } else {
                z = false;
            }
            if (GameCpTargetUtils.isSaaS()) {
                if (!url.contains("/openapi/") && url.contains("/webcast/")) {
                    url = url.replace("/webcast/", "/webcast/openapi/");
                    z = true;
                }
                Map<String, String> map = this.a;
                if (map == null || map.entrySet().size() == 0) {
                    HashMap map2 = new HashMap();
                    this.a = map2;
                    map2.put("anchor_id", "anchor_open_id");
                    this.a.put("user_id", "user_open_id");
                    this.a.put("promoter_id", "promoter_saas_open_id");
                    this.a.put("author_id", "author_open_id");
                }
                for (Map.Entry<String, String> entry : this.a.entrySet()) {
                    if (url.contains(entry.getKey())) {
                        url = url.replace(entry.getKey(), entry.getValue());
                        z = true;
                    }
                }
                if (TextUtils.equals(request.getMethod(), "POST")) {
                    String strReplace = "";
                    try {
                        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                        if (body != null) {
                            body.writeTo(byteArrayOutputStream);
                            strReplace = new String(byteArrayOutputStream.toByteArray(), StandardCharsets.UTF_8);
                        }
                    } catch (IOException e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.g.com.n.biz.im.int2.ApiRequestInterceptor", "botstr", "java/io/IOException", ProfileManager.VERSION);
                    }
                    for (Map.Entry<String, String> entry2 : this.a.entrySet()) {
                        if (strReplace.contains(entry2.getKey())) {
                            strReplace = strReplace.replace(entry2.getKey(), entry2.getValue());
                            body = new TypedByteArray(body.mimeType(), strReplace.getBytes(StandardCharsets.UTF_8), body.fileName());
                            z = true;
                        }
                    }
                }
            }
            if (z) {
                request = new Request(request.getMethod(), url, request.getHeaders(), body, request.getPriorityLevel(), request.isResponseStreaming(), request.getMaxLength(), request.isAddCommonParam(), request.getExtraInfo());
            }
        }
        return chain.proceed(request);
    }
}
