package cn.ever.cloud.network.retrofit;

import java.util.Map;

/* loaded from: classes6.dex */
public final class NetResponse {
    public final NetTypedInput body;
    public final Object extraInfo;
    public final Map<String, String> headers;
    public final String reason;
    public final int status;

    public final NetTypedInput getBody() {
        return this.body;
    }

    public final Object getExtraInfo() {
        return this.extraInfo;
    }

    public final Map<String, String> getHeaders() {
        return this.headers;
    }

    public final String getReason() {
        return this.reason;
    }

    public final int getStatus() {
        return this.status;
    }

    public NetResponse(int i, String str, Map<String, String> map, NetTypedInput netTypedInput, Object obj) {
        this.status = i;
        this.reason = str;
        this.headers = map;
        this.body = netTypedInput;
        this.extraInfo = obj;
    }
}
