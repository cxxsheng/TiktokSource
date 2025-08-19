package com.bytedance.android.livesdk.gift.platform.core.download;

import X.C1899220zPh;
import X.C21215217tT;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException;
import com.bytedance.memoryx.StringBuilderCache;

/* loaded from: classes32.dex */
public class TTDownloadException extends BaseGetResourceException {
    public C1899220zPh mDownloadRequest;
    public int mErrorCode;

    public int getErrorCode() {
        return this.mErrorCode;
    }

    @Override // com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.BaseGetResourceException, java.lang.Throwable
    public String getMessage() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.mDownloadRequest.toString());
        sb.append("\n");
        sb.append(super.getMessage());
        return StringBuilderCache.release(sb);
    }

    public TTDownloadException(String str, Throwable th, C21215217tT c21215217tT, int i, C1899220zPh c1899220zPh) {
        super(str, th, c21215217tT);
        this.mErrorCode = i;
        this.mDownloadRequest = c1899220zPh;
    }
}
