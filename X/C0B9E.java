package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.base.model.exception.NetworkErrorException;

/* renamed from: X.0B9E, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9E {
    public static int LIZ(Throwable th) {
        if (th instanceof ApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof NetworkErrorException) {
            return ((NetworkErrorException) th).statusCode;
        }
        if (th instanceof ApiException) {
            return ((ApiException) th).getErrorCode();
        }
        return 0;
    }

    public static String LIZIZ(Throwable th) {
        if (th instanceof ApiServerException) {
            return ((ApiServerException) th).getErrorMsg();
        }
        if (th instanceof NetworkErrorException) {
            return ((NetworkErrorException) th).getMessage();
        }
        if (th instanceof Exception) {
            return th.getMessage();
        }
        return null;
    }
}
