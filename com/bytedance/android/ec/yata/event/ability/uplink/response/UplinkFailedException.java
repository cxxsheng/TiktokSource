package com.bytedance.android.ec.yata.event.ability.uplink.response;

import X.C360720DyN;
import com.bytedance.android.ec.yata.common.protocol.data.DownLinkDataResponse;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* loaded from: classes53.dex */
public final class UplinkFailedException extends RuntimeException {
    public static final C360720DyN Companion = new C360720DyN();
    public final DownLinkDataResponse response;
    public final int statusCode;
    public final String statusMsg;

    public final DownLinkDataResponse getResponse() {
        return this.response;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    public final String getStatusMsg() {
        return this.statusMsg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UplinkFailedException(DownLinkDataResponse downLinkDataResponse, int i, String str, DefaultConstructorMarker defaultConstructorMarker) {
        String logId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("uplink failed. statusCode is ");
        sb.append(i);
        sb.append(", statusCode is ");
        sb.append(i);
        sb.append(", logId:");
        if (downLinkDataResponse != null) {
            logId = downLinkDataResponse.getLogId();
        } else {
            logId = null;
        }
        sb.append(logId);
        super(StringBuilderCache.release(sb));
        this.response = downLinkDataResponse;
        this.statusCode = i;
        this.statusMsg = str;
    }
}
