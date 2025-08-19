package com.bytedance.android.gamecp.common.network.api.exceptions.local;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class EmptyResponseException extends ApiLocalException {
    public EmptyResponseException() {
        super(-1);
    }

    @Override // com.bytedance.android.gamecp.common.network.api.exceptions.local.ApiLocalException, com.bytedance.android.gamecp.base.network.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = EmptyResponseException ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }
}
