package X;

import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.ss.android.ugc.aweme.o.c2feed.core.flow.monitor.C2MonitorError;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.IOException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0Lk8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C555730Lk8 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, JSONObject jSONObject, Throwable th) throws JSONException {
        if (th instanceof HttpResponseException) {
            int statusCode = ((HttpResponseException) th).getStatusCode();
            C2MonitorError c2MonitorError = C2MonitorError.HTTP_RESPONSE_EXCEPTION;
            jSONObject.put("error_code", statusCode);
            jSONObject.put("error_desc", c2MonitorError.getMessage());
            jSONObject.put("logid", "");
            jSONObject.put("enter_from", str);
            jSONObject.put("status", 1);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, c2MonitorError.getErrorType());
            return;
        }
        if (th instanceof CronetIOException) {
            int statusCode2 = ((CronetIOException) th).getStatusCode();
            C2MonitorError c2MonitorError2 = C2MonitorError.CRONET_IO_EXCEPTION;
            jSONObject.put("error_code", statusCode2);
            jSONObject.put("error_desc", c2MonitorError2.getMessage());
            jSONObject.put("logid", "");
            jSONObject.put("enter_from", str);
            jSONObject.put("status", 1);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, c2MonitorError2.getErrorType());
            return;
        }
        if (th instanceof IOException) {
            String message = th.getMessage();
            if (message == null) {
                message = "";
            }
            C2MonitorError c2MonitorError3 = C2MonitorError.IO_EXCEPTION;
            jSONObject.put("error_code", c2MonitorError3.getCode());
            jSONObject.put("error_desc", message);
            jSONObject.put("logid", "");
            jSONObject.put("enter_from", str);
            jSONObject.put("status", 1);
            jSONObject.put(PushMessageHelper.ERROR_TYPE, c2MonitorError3.getErrorType());
            return;
        }
        String message2 = th.getMessage();
        if (message2 == null) {
            message2 = "";
        }
        C2MonitorError c2MonitorError4 = C2MonitorError.UNKONW_ERROR;
        jSONObject.put("error_code", c2MonitorError4.getCode());
        jSONObject.put("error_desc", message2);
        jSONObject.put("logid", "");
        jSONObject.put("status", 1);
        jSONObject.put("enter_from", str);
        jSONObject.put(PushMessageHelper.ERROR_TYPE, c2MonitorError4.getErrorType());
    }
}
