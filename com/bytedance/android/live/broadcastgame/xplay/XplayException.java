package com.bytedance.android.live.broadcastgame.xplay;

import X.C1467230oAw;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class XplayException extends RuntimeException {
    public final int code;
    public final C1467230oAw errorInfo;
    public final boolean retryable;
    public final String userHint;

    public final int getCode() {
        return this.code;
    }

    public final C1467230oAw getErrorInfo() {
        return this.errorInfo;
    }

    public final boolean getRetryable() {
        return this.retryable;
    }

    public final String getUserHint() {
        return this.userHint;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public XplayException(C1467230oAw errorInfo, boolean z, String userHint) {
        Throwable cause;
        Intrinsics.checkNotNullParameter(errorInfo, "errorInfo");
        Intrinsics.checkNotNullParameter(userHint, "userHint");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(errorInfo.LIZIZ());
        sb.append(" (code=");
        sb.append(errorInfo.LIZ());
        sb.append(", retryable=");
        sb.append(z);
        sb.append(", userHint=");
        sb.append(userHint);
        sb.append(')');
        String strRelease = StringBuilderCache.release(sb);
        ErrorCodeException errorCodeException = errorInfo.LIZIZ;
        if (errorCodeException != null) {
            cause = errorCodeException.getCause();
        } else {
            cause = null;
        }
        super(strRelease, cause);
        this.errorInfo = errorInfo;
        this.retryable = z;
        this.userHint = userHint;
        this.code = errorInfo.LIZ();
    }
}
