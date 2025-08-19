package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A62, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A62 {
    public static void LIZ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) {
        if (httpRequestInfo != null) {
            try {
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
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.mon25", "addRequestContextInfo", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LJII(Throwable th, JSONObject jSONObject) {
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
                CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.n.mon.mon25", "tracro1err2cod", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
            }
        }
    }

    public static void LJ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo != null) {
            try {
                jSONObject.put("nt_band_width", C120C.LIZ.LIZIZ());
                jSONObject.put("cdn_nt_band_width", C19871512iE.LIZ.LIZIZ());
                jSONObject.put("cronet_open", AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).LJ());
                jSONObject.put("cronet_plugin_install", TTNetInit.getTTNetDepend().isCronetPluginInstalled());
                jSONObject.put("requestStart", httpRequestInfo.requestStart);
                jSONObject.put("responseBack", httpRequestInfo.responseBack);
                jSONObject.put("completeReadResponse", httpRequestInfo.completeReadResponse);
                jSONObject.put("appLevelRequestStart", httpRequestInfo.appLevelRequestStart);
                jSONObject.put("beforeAllInterceptors", httpRequestInfo.beforeAllInterceptors);
                jSONObject.put("requestEnd", httpRequestInfo.requestEnd);
                jSONObject.put("recycleCount", httpRequestInfo.recycleCount);
                if (httpRequestInfo.httpClientType == 0) {
                    jSONObject.put("timing_dns", httpRequestInfo.dnsTime);
                    jSONObject.put("timing_connect", httpRequestInfo.connectTime);
                    jSONObject.put("timing_ssl", httpRequestInfo.sslTime);
                    jSONObject.put("timing_send", httpRequestInfo.sendTime);
                    jSONObject.put("timing_waiting", httpRequestInfo.ttfbMs);
                    jSONObject.put("timing_receive", httpRequestInfo.receiveTime);
                    jSONObject.put("timing_total", httpRequestInfo.totalTime);
                    jSONObject.put("timing_isSocketReused", httpRequestInfo.isSocketReused);
                    jSONObject.put("timing_totalSendBytes", httpRequestInfo.sentByteCount);
                    jSONObject.put("timing_totalReceivedBytes", httpRequestInfo.receivedByteCount);
                    jSONObject.put("timing_remoteIP", httpRequestInfo.remoteIp);
                    jSONObject.put("request_log", httpRequestInfo.requestLog);
                }
                JSONObject jSONObject2 = httpRequestInfo.extraInfo;
                if (jSONObject2 != null) {
                    jSONObject.put("req_info", jSONObject2);
                }
                jSONObject.put("download", httpRequestInfo.downloadFile);
                if (httpRequestInfo instanceof C20147413ld) {
                    jSONObject.put("player_id", ((C20147413ld) httpRequestInfo).LIZ);
                    jSONObject.put("video_cache_use_ttnet", ((C20147413ld) httpRequestInfo).LIZIZ);
                    jSONObject.put("video_cache_retry_count", ((C20147413ld) httpRequestInfo).LIZJ);
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.mon.mon25", "pacrepar16", "org/json/JSONException", ProfileManager.VERSION);
            }
        }
    }

    public static void LIZIZ(long j, long j2, String str, String str2, HttpRequestInfo httpRequestInfo) {
        String str3;
        JSONObject jSONObject = new JSONObject();
        try {
            if (str.contains("&config_retry=b")) {
                jSONObject.put("log_config_retry", 1);
            }
            if (httpRequestInfo != null) {
                str3 = httpRequestInfo.remoteIp;
            } else {
                str3 = "";
            }
            LIZ(httpRequestInfo, jSONObject);
            LJ(httpRequestInfo, jSONObject);
            LIZLLL(j, j2, str, str2, str3, httpRequestInfo, jSONObject);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.mon25", "moapiok", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LJFF(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, JSONObject jSONObject) {
        if (httpRequestInfo != null) {
            try {
                JSONObject jSONObject2 = httpRequestInfo.extraInfo;
                if (jSONObject2 != null && jSONObject2.has("MONITOR_NETWORK_BUSINESS_CODE")) {
                    int i = JSONObjectProtectorUtils.getInt(httpRequestInfo.extraInfo, "MONITOR_NETWORK_BUSINESS_CODE");
                    httpRequestInfo.extraInfo.remove("MONITOR_NETWORK_BUSINESS_CODE");
                    jSONObject.put("businessErrorCode", i);
                    if (i != 0) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("businessErrorCode: url  ");
                        sb.append(str);
                        sb.append(";ErrorCode :");
                        sb.append(i);
                        StringBuilderCache.release(sb);
                        TerminalMonitor.monitorApiError(j, j2, str, str3, str2, CameraPositionSearchWaitTime.DEFAULT, jSONObject);
                    }
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.mon25", "reportBussinessError", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
    }

    public static void LJI(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, JSONObject jSONObject) {
        try {
            if (httpRequestInfo instanceof C20148013lj) {
                ((C20148013lj) httpRequestInfo).getClass();
                if (!TextUtils.isEmpty(null)) {
                    jSONObject.put("errorCode", (Object) null);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("TTNetBussinessError: url  ");
                    sb.append(str);
                    sb.append(";ErrorCode :");
                    sb.append((String) null);
                    StringBuilderCache.release(sb);
                    if (!"0".equals(null)) {
                        ((C20148013lj) httpRequestInfo).getClass();
                        jSONObject.put("logid", (Object) null);
                        TerminalMonitor.monitorApiError(j, j2, str, str3, str2, CameraPositionSearchWaitTime.DEFAULT, jSONObject);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.mon25", "reportTTNetBussinessError", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onApiSuccess :");
        sb.append(j);
        sb.append(" timestamp");
        sb.append(j2);
        sb.append(" ");
        sb.append(str);
        StringBuilderCache.release(sb);
        try {
            if (!HttpClient.isCronetClientEnable()) {
                jSONObject.put("netClientType", "TTOkhttp3Client");
            } else {
                jSONObject.put("netClientType", "CronetClient");
            }
            C2178041A5v c2178041A5v = C120C.LIZ;
            jSONObject.put("networkQuality", c2178041A5v.LIZIZ().toString());
            jSONObject.put("downloadSpeed", (int) c2178041A5v.LIZJ());
            if (str.contains("/aweme/v2/feed") && str.contains("rid")) {
                jSONObject.put("is_feed_compound", ProfileManager.VERSION);
            }
            jSONObject.put("cronet_plugin_install", Network.LIZ().LJII.LIZ());
            jSONObject.put("cronet_plugin_version", Network.LIZ().LJIIIIZZ.LIZ());
            if (httpRequestInfo != null) {
                jSONObject.put("addExecutorToAllInterceptors", httpRequestInfo.beforeAllInterceptors - httpRequestInfo.appLevelRequestStart);
                jSONObject.put("addExecutorTime", httpRequestInfo.appLevelRequestStart);
                jSONObject.put("allInterceptorsTime", httpRequestInfo.beforeAllInterceptors);
                jSONObject.put("fallback", httpRequestInfo.fallbackReason);
                jSONObject.put("requestHeader", httpRequestInfo.requestHeaders);
                jSONObject.put("responseHeader", httpRequestInfo.responseHeaders);
                jSONObject.put("download", httpRequestInfo.downloadFile);
                LJI(j, j2, str, str2, str3, httpRequestInfo, jSONObject);
                LJFF(j, j2, str, str2, str3, httpRequestInfo, jSONObject);
            }
        } catch (JSONException e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.mon.mon25", "oapisu", "org/json/JSONException", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        TerminalMonitor.monitorSLA(j, j2, str, str3, str2, CameraPositionSearchWaitTime.DEFAULT, jSONObject);
        C1292400jcx.LIZ(jSONObject, Integer.valueOf(CameraPositionSearchWaitTime.DEFAULT), Long.valueOf(j), str, str2);
    }

    public static void LIZJ(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) throws JSONException {
        int iLIZIZ = C2178201A6l.LIZIZ(th, new String[]{str3});
        int iLIZJ = C2178201A6l.LIZJ(th);
        if (th != null) {
            try {
                jSONObject.put("errorDesc", th.toString());
                C2178041A5v c2178041A5v = C120C.LIZ;
                jSONObject.put("networkQuality", c2178041A5v.LIZIZ().toString());
                jSONObject.put("downloadSpeed", (int) c2178041A5v.LIZJ());
                jSONObject.put("cronet_plugin_install", Network.LIZ().LJII.LIZ());
                jSONObject.put("cronet_plugin_version", Network.LIZ().LJIIIIZZ.LIZ());
                jSONObject.put("substatus", iLIZJ);
                if (!HttpClient.isCronetClientEnable()) {
                    jSONObject.put("netClientType", "TTOkhttp3Client");
                } else {
                    jSONObject.put("netClientType", "CronetClient");
                }
                if (str.contains("/aweme/v2/feed") && str.contains("rid")) {
                    jSONObject.put("is_feed_compound", ProfileManager.VERSION);
                }
                jSONObject.put("businessErrorCode", "networkerror");
                if (httpRequestInfo != null) {
                    jSONObject.put("addExecutorToAllInterceptors", httpRequestInfo.beforeAllInterceptors - httpRequestInfo.appLevelRequestStart);
                    jSONObject.put("addExecutorTime", httpRequestInfo.appLevelRequestStart);
                    jSONObject.put("allInterceptorsTime", httpRequestInfo.beforeAllInterceptors);
                    jSONObject.put("fallback", httpRequestInfo.fallbackReason);
                    jSONObject.put("requestHeader", httpRequestInfo.requestHeaders);
                    jSONObject.put("responseHeader", httpRequestInfo.responseHeaders);
                    jSONObject.put("download", httpRequestInfo.downloadFile);
                    try {
                        if (httpRequestInfo instanceof C20148013lj) {
                            if (!TextUtils.isEmpty(null)) {
                                jSONObject.put("errorCode", (Object) null);
                            }
                            if (!TextUtils.isEmpty(null)) {
                                jSONObject.put("logid", (Object) null);
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.n.mon.mon25", "oapier", "java/lang/Throwable", ProfileManager.VERSION);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                    }
                }
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.mon.mon25", "oapier", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        TerminalMonitor.monitorApiError(j, j2, str, str3, str2, iLIZIZ, jSONObject);
        TerminalMonitor.monitorSLA(j, j2, str, str3, str2, iLIZIZ, jSONObject);
        C1292400jcx.LIZ(jSONObject, Integer.valueOf(iLIZIZ), Long.valueOf(j), str, str2);
    }
}
