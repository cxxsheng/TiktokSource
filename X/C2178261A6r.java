package X;

import com.bytedance.frameworks.baselib.network.http.exception.ClientProtocolException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NoHttpResponseException;
import com.bytedance.frameworks.baselib.network.http.util.DownloadFileTooLargeException;
import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException;
import com.ss.android.ugc.aweme.consumption.JsIllegalArgumentException;
import java.io.IOException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;

/* renamed from: X.1A6r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178261A6r {
    public static final C21611019b7 LIZ(Throwable th) {
        Throwable cause;
        String message;
        int i = 1;
        int code = 0;
        if (th == null) {
            cause = null;
        } else {
            cause = th;
            while (!(cause instanceof ApiServerException) && !(cause instanceof MalformedJsonException) && !(cause instanceof JsonParseException) && !(cause instanceof ConsumptionIllegalArgumentException) && !(cause instanceof JsIllegalArgumentException) && !(cause instanceof HttpResponseException) && !(cause instanceof DownloadFileTooLargeException) && !(cause instanceof ConnectTimeoutException) && !(cause instanceof SocketTimeoutException) && !(cause instanceof BindException) && !(cause instanceof ConnectException) && !(cause instanceof NoRouteToHostException) && !(cause instanceof PortUnreachableException) && !(cause instanceof SocketException) && !(cause instanceof UnknownHostException) && !(cause instanceof NoHttpResponseException) && !(cause instanceof ClientProtocolException) && !(cause instanceof IOException) && !(cause instanceof JSONException) && (cause = cause.getCause()) != null) {
            }
        }
        if (cause instanceof ApiServerException) {
            ApiServerException apiServerException = (ApiServerException) cause;
            code = apiServerException.getErrorCode();
            message = apiServerException.getErrorMsg();
            Intrinsics.checkNotNullExpressionValue(message, "getErrorMsg(...)");
            i = 2;
        } else {
            if (!(cause instanceof MalformedJsonException) && !(cause instanceof JsonParseException) && !(cause instanceof JSONException)) {
                if (cause instanceof ConsumptionIllegalArgumentException) {
                    ConsumptionIllegalArgumentException consumptionIllegalArgumentException = (ConsumptionIllegalArgumentException) cause;
                    code = consumptionIllegalArgumentException.getCode();
                    message = consumptionIllegalArgumentException.getMsg();
                } else if (cause instanceof JsIllegalArgumentException) {
                    JsIllegalArgumentException jsIllegalArgumentException = (JsIllegalArgumentException) cause;
                    code = jsIllegalArgumentException.getCode();
                    message = jsIllegalArgumentException.getMsg();
                    i = 5;
                } else if (!(cause instanceof HttpResponseException) && !(cause instanceof DownloadFileTooLargeException) && !(cause instanceof ConnectTimeoutException) && !(cause instanceof SocketTimeoutException) && !(cause instanceof BindException) && !(cause instanceof ConnectException) && !(cause instanceof NoRouteToHostException) && !(cause instanceof PortUnreachableException) && !(cause instanceof SocketException) && !(cause instanceof UnknownHostException) && !(cause instanceof NoHttpResponseException) && !(cause instanceof ClientProtocolException) && !(cause instanceof IOException)) {
                    if (th != null) {
                        message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        i = 4;
                    } else {
                        i = 0;
                        message = "";
                    }
                } else {
                    code = -C2178201A6l.LIZIZ(cause, null);
                    message = cause.getMessage();
                    if (message == null) {
                        message = "";
                    }
                }
            } else {
                message = cause.getMessage();
                if (message == null) {
                    message = "";
                }
                code = 1000200;
            }
            i = 3;
        }
        return new C21611019b7(i, code, message);
    }
}
