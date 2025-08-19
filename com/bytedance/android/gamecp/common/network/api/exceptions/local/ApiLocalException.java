package com.bytedance.android.gamecp.common.network.api.exceptions.local;

import com.bytedance.android.gamecp.base.network.exception.ApiException;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class ApiLocalException extends ApiException {
    @Override // com.bytedance.android.gamecp.base.network.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = ApiLocalException ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public ApiLocalException(int i) {
        super(i);
    }

    public ApiLocalException(int i, Throwable th) {
        super(i, th);
    }
}
