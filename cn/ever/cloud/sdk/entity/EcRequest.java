package cn.ever.cloud.sdk.entity;

import java.nio.ByteBuffer;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public final class EcRequest {
    public final ByteBuffer body;
    public final Map<String, String> headers;
    public final String method;
    public final String url;

    public final ByteBuffer getBody() {
        return this.body;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getMethod() {
        return this.method;
    }

    public final String getUrl() {
        return this.url;
    }

    public EcRequest(String method, String url, Map<String, String> headers, ByteBuffer body) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        Intrinsics.checkNotNullParameter(body, "body");
        this.method = method;
        this.url = url;
        this.headers = headers;
        this.body = body;
    }
}
