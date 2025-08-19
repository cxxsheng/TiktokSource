package com.bytedance.android.live.base.exception;

import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes25.dex */
public class ApiServerException extends ApiException implements IApiException {
    public boolean blockNotice;
    public String mAlert;
    public String mErrorMsg;
    public String mExtra;
    public boolean mProcessed;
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

    public boolean getProcessed() {
        return this.mProcessed;
    }

    public String getPrompt() {
        return this.mPrompt;
    }

    public boolean isBlockNotice() {
        return this.blockNotice;
    }

    @Override // com.bytedance.android.live.base.exception.ApiException, java.lang.Throwable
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

    public void setAlert(String str) {
        this.mAlert = str;
    }

    public void setBlockNotice(boolean z) {
        this.blockNotice = z;
    }

    public void setErrorMsg(String str) {
        this.mErrorMsg = str;
    }

    public void setExtra(String str) {
        this.mExtra = str;
    }

    public void setHasProcess(boolean z) {
        this.mProcessed = z;
    }

    public ApiServerException setProcessAndReturn(boolean z) {
        this.mProcessed = z;
        return this;
    }

    public void setPrompt(String str) {
        this.mPrompt = str;
    }
}
