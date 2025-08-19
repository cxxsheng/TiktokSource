package X;

import com.bytedance.android.live.xplay.basic.api.ErrorCodeException;
import com.bytedance.android.live.xplay.basic.api.XplayErrorCode;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0oRp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477700oRp {
    public static final /* synthetic */ int LIZJ = 0;
    public final XplayErrorCode LIZ;
    public final ErrorCodeException LIZIZ;

    static {
        new C1477720oRr();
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
        if (errorCodeException != null && (msg = errorCodeException.getMsg()) != null && msg.length() > 0) {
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

    public C1477700oRp(XplayErrorCode xplayErrorCode, ErrorCodeException errorCodeException) {
        this.LIZ = xplayErrorCode;
        this.LIZIZ = errorCodeException;
    }
}
