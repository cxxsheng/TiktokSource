package com.bytedance.android.live.api.exceptions.local;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class EmptyResponseException extends ApiLocalException {
    public EmptyResponseException() {
        super(-1);
    }

    @Override // com.bytedance.android.live.api.exceptions.local.ApiLocalException, com.bytedance.android.live.base.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = EmptyResponseException ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }
}
