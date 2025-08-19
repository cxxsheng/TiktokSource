package com.bytedance.android.gamecp.base.network.exception;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes35.dex */
public class ApiServerException extends ApiException {
    public boolean blockNotice;
    public String mAlert;
    public String mErrorMsg;
    public String mExtra;
    public String mPrompt;

    public String getAlert() {
        return this.mAlert;
    }

    public String getErrorMsg() {
        return this.mErrorMsg;
    }

    public String getExtra() {
        return this.mExtra;
    }

    public String getPrompt() {
        return this.mPrompt;
    }

    public boolean isBlockNotice() {
        return this.blockNotice;
    }

    @Override // com.bytedance.android.gamecp.base.network.exception.ApiException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(" TYPE = ApiServerException, errorMsg = ");
        sb.append(this.mErrorMsg);
        sb.append(" extra = ");
        sb.append(this.mExtra);
        sb.append(" ");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public ApiServerException(int i) {
        super(i);
    }

    public ApiServerException setAlert(String str) {
        this.mAlert = str;
        return this;
    }

    public ApiServerException setBlockNotice(boolean z) {
        this.blockNotice = z;
        return this;
    }

    public ApiServerException setErrorMsg(String str) {
        this.mErrorMsg = str;
        return this;
    }

    public ApiServerException setExtra(String str) {
        this.mExtra = str;
        return this;
    }

    public ApiServerException setPrompt(String str) {
        this.mPrompt = str;
        return this;
    }
}
