package com.bytedance.android.live.api.exceptions.local;

import X.C1430760nE7;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class ResponseNoDataException extends ApiLocalException {
    public C1430760nE7 mResponse;

    public C1430760nE7 getResponse() {
        return this.mResponse;
    }

    public ResponseNoDataException() {
        super(-2);
    }

    @Override // com.bytedance.android.live.api.exceptions.local.ApiLocalException, com.bytedance.android.live.base.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = ResponseNoDataException ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public ResponseNoDataException(C1430760nE7 c1430760nE7) {
        super(-2);
        this.mResponse = c1430760nE7;
    }
}
