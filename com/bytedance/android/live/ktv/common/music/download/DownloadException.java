package com.bytedance.android.live.ktv.common.music.download;

/* loaded from: classes8.dex */
public final class DownloadException extends Exception {
    public final String errorMsg;
    public final String toastMsg;

    public final String getErrorMsg() {
        return this.errorMsg;
    }

    public final String getToastMsg() {
        return this.toastMsg;
    }

    public DownloadException() {
        this(null, null);
    }

    public DownloadException(String str, String str2) {
        super(str);
        this.errorMsg = str;
        this.toastMsg = str2;
    }
}
