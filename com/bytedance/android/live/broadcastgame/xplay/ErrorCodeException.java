package com.bytedance.android.live.broadcastgame.xplay;

import X.C1428350nAE;
import com.bytedance.android.livesdk.utils.ErrorUtilsKt;

/* loaded from: classes25.dex */
public final class ErrorCodeException extends RuntimeException {
    public final Integer errorCode;
    public final String errorMsg;

    public ErrorCodeException() {
        this(null, null, null);
    }

    public final int getCode() {
        Integer num = this.errorCode;
        if (num != null) {
            return num.intValue();
        }
        Throwable cause = getCause();
        if (cause != null) {
            return C1428350nAE.LIZ(cause);
        }
        return -1;
    }

    public final String getMsg() {
        String strErrorMsg;
        String str = this.errorMsg;
        if (str == null) {
            Throwable cause = getCause();
            if (cause == null || (strErrorMsg = ErrorUtilsKt.errorMsg(cause)) == null) {
                return "";
            }
            return strErrorMsg;
        }
        return str;
    }

    public ErrorCodeException(Integer num, String str, Throwable th) {
        super(str, th);
        this.errorCode = num;
        this.errorMsg = str;
    }
}
