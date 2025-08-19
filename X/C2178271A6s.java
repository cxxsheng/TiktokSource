package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.exception.ClientProtocolException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.frameworks.baselib.network.http.exception.NoHttpResponseException;
import com.bytedance.frameworks.baselib.network.http.util.DownloadFileTooLargeException;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonParseException;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.consumption.ConsumptionIllegalArgumentException;
import com.ss.android.ugc.aweme.consumption.JsIllegalArgumentException;
import com.ss.android.ugc.aweme.consumption.MonitorError;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.xiaomi.mipush.sdk.MiPushMessage;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.io.IOException;
import java.net.BindException;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.PortUnreachableException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;
import org.apache.http.conn.ConnectTimeoutException;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A6s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C2178271A6s {
    public static final void LIZJ(int i, String serviceName, String str, String str2, Throwable th) {
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        LJ(serviceName, th, str, str2, i, null, null, 96);
    }

    public static final void LIZLLL(String str, String str2, Throwable th) {
        LJ("aweme_detail_api_monitor", th, str, str2, 0, null, null, 112);
    }

    public static final String LIZ(Throwable th) {
        String strOptString;
        if (th == null) {
            return null;
        }
        if (!(th instanceof ApiServerException)) {
            return LIZ(th.getCause());
        }
        ApiServerException apiServerException = (ApiServerException) th;
        if (apiServerException.getResponse() == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(apiServerException.getResponse());
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(MiPushMessage.KEY_EXTRA);
        if (jSONObjectOptJSONObject == null || (strOptString = jSONObjectOptJSONObject.optString("logid")) == null) {
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject("log_pb");
            if (jSONObjectOptJSONObject2 == null) {
                return null;
            }
            return jSONObjectOptJSONObject2.optString("impr_id");
        }
        return strOptString;
    }

    public static void LIZIZ(String serviceName, Throwable th, MonitorError monitorError, Integer num, String str, LogPbBean logPbBean, int i) {
        String imprId;
        JSONObject jSONObjectOptJSONObject;
        String strOptString;
        if ((i & 2) != 0) {
            th = null;
        }
        if ((i & 4) != 0) {
            monitorError = null;
        }
        if ((i & 8) != 0) {
            num = null;
        }
        if ((i & 16) != 0) {
            str = null;
        }
        if ((i & 32) != 0) {
            logPbBean = null;
        }
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Objects.toString(th);
        if (monitorError != null) {
            monitorError.getMessage();
            monitorError.getCode();
        }
        if (logPbBean != null) {
            logPbBean.getImprId();
        }
        try {
            JSONObject jSONObject = new JSONObject();
            if (logPbBean != null) {
                imprId = logPbBean.getImprId();
            } else {
                imprId = null;
            }
            int i2 = 0;
            if (th != null) {
                if (th instanceof ApiServerException) {
                    num = Integer.valueOf(((ApiServerException) th).getErrorCode());
                    str = ((ApiServerException) th).getErrorMsg();
                    String response = ((ApiServerException) th).getResponse();
                    if (response != null && (jSONObjectOptJSONObject = new JSONObject(response).optJSONObject("log_pb")) != null && (strOptString = jSONObjectOptJSONObject.optString("impr_id")) != null && strOptString.length() != 0) {
                        imprId = strOptString;
                    }
                } else {
                    num = Integer.valueOf(-C2178201A6l.LIZIZ(th, null));
                    str = th.getMessage();
                }
            } else if (monitorError != null) {
                num = Integer.valueOf(monitorError.getCode());
                str = monitorError.getMessage();
            }
            if (num != null) {
                jSONObject.put("error_code", num.intValue());
            }
            if (str != null) {
                jSONObject.put("error_msg", str);
            }
            if (th != null || monitorError != null || num != null) {
                i2 = 1;
                jSONObject.put("logid", imprId);
            }
            jSONObject.put("status", i2);
            ApmAgent.monitorEvent(serviceName, jSONObject, null, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.con16.mon32", "lstarat", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(String serviceName, Throwable th, String str, String str2, int i, Integer num, String str3, int i2) {
        Throwable cause;
        int code;
        String message;
        int i3;
        if ((i2 & 2) != 0) {
            th = null;
        }
        if ((i2 & 4) != 0) {
            str = null;
        }
        if ((i2 & 8) != 0) {
            str2 = null;
        }
        if ((i2 & 16) != 0) {
            i = -1;
        }
        if ((i2 & 32) != 0) {
            num = null;
        }
        if ((i2 & 64) != 0) {
            str3 = null;
        }
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        int i4 = 1;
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
            i3 = 2;
        } else {
            String str4 = "";
            if (!(cause instanceof MalformedJsonException) && !(cause instanceof JsonParseException) && !(cause instanceof JSONException)) {
                if (cause instanceof ConsumptionIllegalArgumentException) {
                    ConsumptionIllegalArgumentException consumptionIllegalArgumentException = (ConsumptionIllegalArgumentException) cause;
                    code = consumptionIllegalArgumentException.getCode();
                    message = consumptionIllegalArgumentException.getMsg();
                } else if (cause instanceof JsIllegalArgumentException) {
                    JsIllegalArgumentException jsIllegalArgumentException = (JsIllegalArgumentException) cause;
                    code = jsIllegalArgumentException.getCode();
                    message = jsIllegalArgumentException.getMsg();
                    i3 = 5;
                } else if (!(cause instanceof HttpResponseException) && !(cause instanceof DownloadFileTooLargeException) && !(cause instanceof ConnectTimeoutException) && !(cause instanceof SocketTimeoutException) && !(cause instanceof BindException) && !(cause instanceof ConnectException) && !(cause instanceof NoRouteToHostException) && !(cause instanceof PortUnreachableException) && !(cause instanceof SocketException) && !(cause instanceof UnknownHostException) && !(cause instanceof NoHttpResponseException) && !(cause instanceof ClientProtocolException) && !(cause instanceof IOException)) {
                    if (th != null) {
                        message = th.getMessage();
                        if (message == null) {
                            message = "";
                        }
                        i3 = 4;
                        code = 0;
                    } else {
                        code = 0;
                        i3 = 0;
                        message = null;
                    }
                } else {
                    code = -C2178201A6l.LIZIZ(cause, null);
                    message = cause.getMessage();
                    if (message == null) {
                        message = "";
                    }
                    i3 = 1;
                }
            } else {
                String message2 = cause.getMessage();
                if (message2 != null) {
                    str4 = message2;
                }
                code = 1000200;
                message = str4;
            }
            i3 = 3;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(PushMessageHelper.ERROR_TYPE, i3);
        jSONObject.put("error_code", code);
        jSONObject.put("error_msg", message);
        jSONObject.put("aweme_type", i);
        if (num != null) {
            jSONObject.put("mix_type", num.intValue());
        }
        if (i3 == 0) {
            i4 = 0;
        }
        jSONObject.put("status", i4);
        if (!TextUtils.isEmpty(str2)) {
            jSONObject.put("enter_from", str2);
        }
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("logid", str);
        }
        if (!TextUtils.isEmpty(str3)) {
            jSONObject.put("content_type", str3);
        }
        ApmAgent.monitorEvent(serviceName, jSONObject, null, null);
    }
}
