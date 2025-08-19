package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.ies.ugc.aweme.network.monitor.ApmNetMonitorExperiment;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import java.util.LinkedList;
import org.json.JSONObject;

/* renamed from: X.0jVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public abstract class AbstractC1287930jVk implements NetworkParams.MonitorProcessHook<HttpRequestInfo> {
    public abstract void LIZJ(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject);

    public abstract void LIZLLL(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, JSONObject jSONObject);

    public abstract void LJ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject);

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.MonitorProcessHook
    public final /* synthetic */ boolean handleApiSample(String str, String str2) {
        return NetworkParams.MonitorProcessHook.CC.$default$handleApiSample(this, str, str2);
    }

    public AbstractC1287930jVk() {
        HttpRequestInfo.injectCreate();
    }

    public static void LJI(Throwable th, JSONObject jSONObject) {
        if (th != null) {
            try {
                String message = th.getMessage();
                if (StringUtils.isEmpty(message)) {
                    return;
                }
                int length = message.length();
                int iIndexOf = message.indexOf("ErrorCode=");
                if (iIndexOf != -1) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = iIndexOf + 10; i < length; i++) {
                        char cCharAt = message.charAt(i);
                        if (!Character.isSpaceChar(cCharAt)) {
                            if (cCharAt != '-' && !Character.isDigit(cCharAt)) {
                                break;
                            } else {
                                sb.append(cCharAt);
                            }
                        }
                    }
                    if (sb.length() > 0) {
                        jSONObject.put("cronet_error_code", sb.toString());
                    }
                }
                int iIndexOf2 = message.indexOf("InternalErrorCode=");
                if (iIndexOf2 != -1) {
                    StringBuilder sb2 = new StringBuilder();
                    for (int i2 = iIndexOf2 + 18; i2 < length; i2++) {
                        char cCharAt2 = message.charAt(i2);
                        if (!Character.isSpaceChar(cCharAt2)) {
                            if (cCharAt2 != '-' && !Character.isDigit(cCharAt2)) {
                                break;
                            } else {
                                sb2.append(cCharAt2);
                            }
                        }
                    }
                    if (sb2.length() > 0) {
                        jSONObject.put("cronet_internal_error_code", sb2.toString());
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.n.mon.abs8", "tracro1err2cod", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public static boolean LJFF(String str, String str2, JSONObject jSONObject, HttpRequestInfo httpRequestInfo) {
        long j;
        long j2;
        if (((Boolean) ApmNetMonitorExperiment.LIZ.getValue()).booleanValue()) {
            C1284570jQK c1284570jQK = C1286200jSx.LIZ;
            if (c1284570jQK.b && ((LinkedList) c1284570jQK.z).size() == 1 && c1284570jQK.A != null && (!c1284570jQK.LJI(str2, jSONObject) || !c1284570jQK.LJII(str, str2, jSONObject))) {
                if (httpRequestInfo != null) {
                    j = httpRequestInfo.sentByteCount;
                    j2 = httpRequestInfo.receivedByteCount;
                } else {
                    j = 0;
                    j2 = 0;
                }
                C1287080jUN.LIZ.LIZJ(j + j2, "ttnet", str2);
                return true;
            }
        }
        return false;
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.MonitorProcessHook
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final void monitorApiOk(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo) {
        try {
            String[] strArr = new String[1];
            JSONObject jSONObject = new JSONObject();
            if (!LJFF("api_all", str, jSONObject, httpRequestInfo)) {
                if (str.contains("&config_retry=b")) {
                    jSONObject.put("log_config_retry", 1);
                }
                if (TextUtils.isEmpty(strArr[0]) && httpRequestInfo != null) {
                    strArr[0] = httpRequestInfo.remoteIp;
                    T t2 = httpRequestInfo.reqContext;
                    if (t2 != 0) {
                        if (((RequestContext) t2).cdn_request_num > 0) {
                            jSONObject.put("index", ((RequestContext) t2).cdn_request_num);
                        }
                        T t3 = httpRequestInfo.reqContext;
                        if (((RequestContext) t3).https_to_http > 0) {
                            jSONObject.put("httpIndex", ((RequestContext) t3).https_to_http);
                        }
                    }
                }
                try {
                    LJ(httpRequestInfo, jSONObject);
                    LIZLLL(j, j2, str, str2, strArr[0], httpRequestInfo, jSONObject);
                } catch (Throwable th) {
                    th = th;
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.abs8", "moapiok", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th2) {
            th = th2;
        }
    }

    @Override // com.bytedance.frameworks.baselib.network.http.NetworkParams.MonitorProcessHook
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final void monitorApiError(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo, Throwable th) {
        try {
            String[] strArr = new String[1];
            JSONObject jSONObject = new JSONObject();
            if (!LJFF("api_error", str, jSONObject, httpRequestInfo)) {
                if (TextUtils.isEmpty(strArr[0]) && httpRequestInfo != null) {
                    strArr[0] = httpRequestInfo.remoteIp;
                    T t2 = httpRequestInfo.reqContext;
                    if (t2 != 0) {
                        if (((RequestContext) t2).cdn_request_num > 0) {
                            jSONObject.put("index", ((RequestContext) t2).cdn_request_num);
                        }
                        T t3 = httpRequestInfo.reqContext;
                        if (((RequestContext) t3).https_to_http > 0) {
                            jSONObject.put("httpIndex", ((RequestContext) t3).https_to_http);
                        }
                    }
                }
                LJI(th, jSONObject);
                try {
                    LJ(httpRequestInfo, jSONObject);
                    LIZJ(j, j2, str, str2, strArr[0], httpRequestInfo, th, jSONObject);
                } catch (Throwable th2) {
                    th = th2;
                    CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.abs8", "moapier", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }
}
