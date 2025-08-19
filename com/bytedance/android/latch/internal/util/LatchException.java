package com.bytedance.android.latch.internal.util;

import X.C1516740pSn;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public final class LatchException extends RuntimeException {
    public static final C1516740pSn Companion = new Object() { // from class: X.0pSn
    };
    public final int code;
    public final String message;

    public final int getCode() {
        return this.code;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LatchException(int i, String message, Throwable th) {
        super(message, th);
        Intrinsics.checkNotNullParameter(message, "message");
        this.code = i;
        this.message = message;
    }
}
