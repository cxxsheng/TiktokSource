package com.bytedance.android.ad.sheo.resource;

import java.io.InputStream;

/* loaded from: classes26.dex */
public final class ResourceResult {
    public final InputStream inputStream;
    public final Throwable throwable;
    public final String url;

    public final InputStream getInputStream() {
        return this.inputStream;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public final String getUrl() {
        return this.url;
    }

    public final boolean isSuccess() {
        if (this.inputStream != null) {
            return true;
        }
        return false;
    }

    public ResourceResult(InputStream inputStream, String str, Throwable th) {
        this.inputStream = inputStream;
        this.url = str;
        this.throwable = th;
    }
}
