package com.bytedance.android.gamecp.base.network.exception;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class CustomApiServerException extends ApiServerException {
    public String url;
    public String xTtLogId;

    public String getUrl() {
        return this.url;
    }

    public String getXTtLogId() {
        return this.xTtLogId;
    }

    @Override // com.bytedance.android.gamecp.base.network.exception.ApiServerException, com.bytedance.android.gamecp.base.network.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = CustomApiServerException, url = ");
        sb.append(this.url);
        sb.append(", xTtLogId = ");
        sb.append(this.xTtLogId);
        sb.append("  ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public CustomApiServerException(int i, String str, String str2) {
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
    }
}
