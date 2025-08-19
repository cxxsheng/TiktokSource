package cn.ever.cloud.network.retrofit;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class NetRequest {
    public final boolean addCommonParams;
    public final NetTypedOutput body;
    public final Object extraInfo;
    public final Map<String, String> headers;
    public final int maxLength;
    public final String method;
    public final int priorityLevel;
    public final boolean responseStreaming;
    public final String url;

    public final boolean getAddCommonParams() {
        return this.addCommonParams;
    }

    public final NetTypedOutput getBody() {
        return this.body;
    }

    public final Object getExtraInfo() {
        return this.extraInfo;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final int getMaxLength() {
        return this.maxLength;
    }

    public final String getMethod() {
        return this.method;
    }

    public final int getPriorityLevel() {
        return this.priorityLevel;
    }

    public final boolean getResponseStreaming() {
        return this.responseStreaming;
    }

    public final String getUrl() {
        return this.url;
    }

    public NetRequest(String method, String url, Map<String, String> headers, NetTypedOutput netTypedOutput, int i, boolean z, int i2, boolean z2, Object obj) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(headers, "headers");
        this.method = method;
        this.url = url;
        this.headers = headers;
        this.body = netTypedOutput;
        this.priorityLevel = i;
        this.responseStreaming = z;
        this.maxLength = i2;
        this.addCommonParams = z2;
        this.extraInfo = obj;
    }
}
