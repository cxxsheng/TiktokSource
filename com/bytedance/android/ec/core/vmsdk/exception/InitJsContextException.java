package com.bytedance.android.ec.core.vmsdk.exception;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes2.dex */
public final class InitJsContextException extends RuntimeException {
    public final String msg;

    public final String getMsg() {
        return this.msg;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public InitJsContextException(String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("初始化js上下文环境失败\n");
        sb.append(msg);
        super(StringBuilderCache.release(sb));
        this.msg = msg;
    }
}
