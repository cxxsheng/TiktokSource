package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.listen.v2.util.MonitorError;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0i28, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1231130i28 {
    public static final C0IQP LIZ(Throwable th, boolean z) {
        int code;
        String strLIZ;
        Intrinsics.checkNotNullParameter(th, "<this>");
        if (th instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) th;
            code = apiServerException.getErrorCode();
            strLIZ = apiServerException.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(strLIZ, "getErrorMsg(...)");
        } else if (th instanceof CronetIOException) {
            CronetIOException cronetIOException = (CronetIOException) th;
            code = cronetIOException.getStatusCode();
            if (code == 0) {
                code = cronetIOException.getCronetInternalErrorCode();
            }
            strLIZ = MonitorError.RESPONSE_HTTP_CODE_ERROR.getMessage();
        } else if (th instanceof NetworkNotAvailabeException) {
            MonitorError monitorError = MonitorError.NETWORK_NOT_AVAILABLE;
            code = monitorError.getCode();
            strLIZ = monitorError.getMessage();
        } else {
            code = -C2178201A6l.LIZIZ(th, null);
            String message = th.getMessage();
            if (message == null || (strLIZ = StringExtKt.LIZ(CameraPositionSearchWaitTime.DEFAULT, message)) == null) {
                strLIZ = "";
            }
            if (code == -1 && z && th.getCause() != null) {
                LIZ(th, false);
            }
        }
        return new C0IQP(code, strLIZ);
    }
}
