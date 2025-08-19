package com.bytedance.android.jsonopt;

import java.io.IOException;

/* loaded from: classes21.dex */
public final class MalformedJsonException extends IOException {
    public static final long serialVersionUID = 1;

    public MalformedJsonException(String str) {
        super(str);
    }

    public MalformedJsonException(Throwable th) {
        initCause(th);
    }

    public MalformedJsonException(String str, Throwable th) {
        super(str);
        initCause(th);
    }
}
