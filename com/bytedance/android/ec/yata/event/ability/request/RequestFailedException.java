package com.bytedance.android.ec.yata.event.ability.request;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes45.dex */
public final class RequestFailedException extends RuntimeException {
    public final String logId;
    public final Integer statusCode;
    public final String statusMsg;

    public final String getLogId() {
        return this.logId;
    }

    public final Integer getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RequestFailedException(Integer num, String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("request failed. statusCode is ");
        sb.append(num);
        sb.append(", statusCode is ");
        sb.append(num);
        super(StringBuilderCache.release(sb));
        this.statusCode = num;
        this.statusMsg = str;
        this.logId = str2;
    }
}
