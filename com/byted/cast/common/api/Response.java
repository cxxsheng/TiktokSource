package com.byted.cast.common.api;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* loaded from: classes3.dex */
public class Response {
    public String body;
    public int code;
    public Map<String, String> headers;
    public String msg;

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Response{headers=");
        sb.append(this.headers);
        sb.append(", body='");
        sb.append(this.body);
        sb.append('\'');
        sb.append(", code=");
        sb.append(this.code);
        sb.append(", msg='");
        sb.append(this.msg);
        sb.append('\'');
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public Response(String str, int i, String str2) {
        this.body = str;
        this.code = i;
        this.msg = str2;
    }

    public Response(Map<String, String> map, String str, int i, String str2) {
        this.headers = map;
        this.body = str;
        this.code = i;
        this.msg = str2;
    }
}
