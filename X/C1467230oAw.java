package X;

import com.bytedance.android.live.broadcastgame.xplay.ErrorCodeException;
import com.bytedance.android.live.broadcastgame.xplay.XplayErrorCode;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0oAw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467230oAw {
    public static final /* synthetic */ int LIZJ = 0;
    public final XplayErrorCode LIZ;
    public final ErrorCodeException LIZIZ;

    static {
        new C1467260oAz();
    }

    public final int LIZ() {
        ErrorCodeException errorCodeException;
        XplayErrorCode xplayErrorCode = this.LIZ;
        if (xplayErrorCode == XplayErrorCode.XPLAY_INTERNAL_ERROR && (errorCodeException = this.LIZIZ) != null) {
            return errorCodeException.getCode();
        }
        return xplayErrorCode.getCode();
    }

    public final String LIZIZ() {
        String msg;
        ErrorCodeException errorCodeException = this.LIZIZ;
        String msg2 = null;
        if (errorCodeException != null) {
            msg = errorCodeException.getMsg();
        } else {
            msg = null;
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(msg)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZ.getErrorMsg());
            sb.append(": ");
            ErrorCodeException errorCodeException2 = this.LIZIZ;
            if (errorCodeException2 != null) {
                msg2 = errorCodeException2.getMsg();
            }
            sb.append(msg2);
            return StringBuilderCache.release(sb);
        }
        return this.LIZ.getErrorMsg();
    }

    public C1467230oAw(XplayErrorCode xplayErrorCode, ErrorCodeException errorCodeException) {
        this.LIZ = xplayErrorCode;
        this.LIZIZ = errorCodeException;
    }
}
