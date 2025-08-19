package com.bytedance.android.ec.core.vmsdk.exception;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes23.dex */
public final class InitJsException extends RuntimeException {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InitJsException(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化业务js失败\n");
        sb.append(msg);
        super(StringBuilderCache.release(sb));
        this.msg = msg;
    }
}
