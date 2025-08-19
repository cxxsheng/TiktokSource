package com.bytedance.android.live.core.utils.rxutils.autodispose;

/* loaded from: classes27.dex */
public class OutsideScopeException extends RuntimeException {
    @Override // java.lang.Throwable
    public final synchronized Throwable fillInStackTrace() {
        return this;
    }

    public OutsideScopeException(String str) {
        super(str);
    }
}
