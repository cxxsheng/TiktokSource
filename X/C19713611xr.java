package X;

import com.bytedance.android.gamecp.base.network.exception.ApiException;
import com.bytedance.android.gamecp.base.network.exception.ApiServerException;
import com.bytedance.android.gamecp.base.network.exception.CustomApiServerException;
import com.bytedance.android.gamecp.base.network.exception.NetworkErrorException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11xr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19713611xr {
    public static final String LIZIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        String message = th.getMessage();
        if (message != null && message.length() != 0) {
            return th.getMessage();
        }
        return th.toString();
    }

    public static final String LIZJ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof CustomApiServerException) {
            String xTtLogId = ((CustomApiServerException) th).getXTtLogId();
            Intrinsics.checkNotNull(xTtLogId);
            return xTtLogId;
        }
        return "";
    }

    public static final String LIZLLL(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof CustomApiServerException) {
            return ((ApiServerException) th).getPrompt();
        }
        return null;
    }

    public static final int LIZ(Throwable th) {
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof CustomApiServerException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof HttpResponseException) {
            return ((HttpResponseException) th).getStatusCode();
        }
        if (th instanceof ApiException) {
            return ((ApiException) th).getErrorCode();
        }
        if (th instanceof NetworkErrorException) {
            return ((NetworkErrorException) th).statusCode;
        }
        return -1;
    }
}
