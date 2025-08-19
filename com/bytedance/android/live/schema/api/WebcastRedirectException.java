package com.bytedance.android.live.schema.api;

import X.C1F5N;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public final class WebcastRedirectException extends Exception {
    public static final C1F5N Companion = new Object() { // from class: X.1F5N
    };
    public final int code;
    public final Exception exception;
    public final String msg;

    public final int getCode() {
        return this.code;
    }

    public final Exception getException() {
        return this.exception;
    }

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebcastRedirectException(int i, String msg, Exception exc) {
        super(msg, exc);
        Intrinsics.checkNotNullParameter(msg, "msg");
        this.code = i;
        this.msg = msg;
        this.exception = exc;
    }
}
