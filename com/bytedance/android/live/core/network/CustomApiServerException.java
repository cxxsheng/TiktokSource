package com.bytedance.android.live.core.network;

import android.text.TextUtils;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public class CustomApiServerException extends ApiServerException {
    public String traceId;
    public String url;
    public String xTtLogId;

    public String getTraceId() {
        return this.traceId;
    }

    public String getUrl() {
        return this.url;
    }

    public String getXTtLogId() {
        return this.xTtLogId;
    }

    @Override // com.bytedance.android.live.base.exception.ApiServerException, com.bytedance.android.live.base.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = CustomApiServerException, url = ");
        sb.append(this.url);
        sb.append(", xTtLogId = ");
        sb.append(this.xTtLogId);
        sb.append("  , traceId = ");
        sb.append(this.traceId);
        sb.append("  ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public CustomApiServerException(int i, String str, String str2, String str3) {
        super(i);
        if (TextUtils.isEmpty(str)) {
            this.url = "";
        } else {
            this.url = str;
        }
        if (TextUtils.isEmpty(str2)) {
            this.xTtLogId = "";
        } else {
            this.xTtLogId = str2;
        }
        if (TextUtils.isEmpty(str3)) {
            this.traceId = "";
        } else {
            this.traceId = str3;
        }
    }
}
