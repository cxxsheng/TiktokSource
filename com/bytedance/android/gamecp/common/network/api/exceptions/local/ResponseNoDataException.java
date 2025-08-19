package com.bytedance.android.gamecp.common.network.api.exceptions.local;

import X.C19759312Cm;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class ResponseNoDataException extends ApiLocalException {
    public C19759312Cm mResponse;

    public C19759312Cm getResponse() {
        return this.mResponse;
    }

    public ResponseNoDataException() {
        super(-2);
    }

    @Override // com.bytedance.android.gamecp.common.network.api.exceptions.local.ApiLocalException, com.bytedance.android.gamecp.base.network.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = ResponseNoDataException ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public ResponseNoDataException(C19759312Cm c19759312Cm) {
        super(-2);
        this.mResponse = c19759312Cm;
    }
}
