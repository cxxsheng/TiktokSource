package com.bytedance.android.gamecp.base.network.exception;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class ApiException extends Exception {
    public final int mErrorCode;
    public int requestType;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    public int getRequestType() {
        return this.requestType;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = ApiException, errorCode = ");
        sb.append(this.mErrorCode);
        sb.append(" ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public void setRequestType(int i) {
        this.requestType = i;
    }

    public ApiException(int i) {
        this.mErrorCode = i;
    }

    public ApiException(int i, Throwable th) {
        super(th);
        this.mErrorCode = i;
    }
}
