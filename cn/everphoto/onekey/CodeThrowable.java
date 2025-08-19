package cn.everphoto.onekey;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes32.dex */
public final class CodeThrowable extends RuntimeException {
    public final int code;
    public final Throwable throwable;

    public final int getCode() {
        return this.code;
    }

    public final Throwable getThrowable() {
        return this.throwable;
    }

    public CodeThrowable(int i, Throwable throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        this.code = i;
        this.throwable = throwable;
    }
}
