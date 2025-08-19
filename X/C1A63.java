package X;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.apm.ApmContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.bytedance.ttnet.http.RequestContext;
import com.ss.android.common.util.NetworkUtils;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.net.CronetDepeendAdapter;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A63, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A63 implements InterfaceC1891570zDM {
    public static void LIZJ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo != null) {
            try {
                jSONObject.put("nt_band_width", C120C.LIZ.LIZIZ());
                jSONObject.put("cdn_nt_band_width", C19871512iE.LIZ.LIZIZ());
                jSONObject.put("cronet_open", AppConfig.getInstance(AppContextManager.INSTANCE.getApplicationContext()).LJ());
                jSONObject.put("cronet_plugin_install", CronetDepeendAdapter.LJFF());
                jSONObject.put("cronet_plugin_version", CronetDepeendAdapter.LIZJ());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.fre7", "tracro1swandot", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
            try {
                jSONObject.put("requestStart", httpRequestInfo.requestStart);
                jSONObject.put("responseBack", httpRequestInfo.responseBack);
                jSONObject.put("completeReadResponse", httpRequestInfo.completeReadResponse);
                jSONObject.put("appLevelRequestStart", httpRequestInfo.appLevelRequestStart);
                jSONObject.put("beforeAllInterceptors", httpRequestInfo.beforeAllInterceptors);
                jSONObject.put("requestEnd", httpRequestInfo.requestEnd);
                jSONObject.put("recycleCount", httpRequestInfo.recycleCount);
                if (!HttpClient.isCronetClientEnable()) {
                    jSONObject.put("netClientType", "TTOkhttp3Client");
                } else {
                    jSONObject.put("netClientType", "CronetClient");
                }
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
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.fre7", "pacrepar16", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public final void LIZ(long j, long j2, String str, HttpRequestInfo httpRequestInfo, JSONObject jSONObject) {
        TerminalMonitor.monitorCommonLog("aweme_image_api", "", LIZIZ(true, j, j2, str, httpRequestInfo, null));
        try {
            StringUtils.isEmpty(new String[1][0]);
            LIZJ(httpRequestInfo, jSONObject);
            if (ApmContext.isDebugMode()) {
                throw new RuntimeException("ImageMonitor has not worked, please use ByteFresco or ByteGlide");
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ima.fre7", "oimokcalbac", "java/lang/Throwable", ProfileManager.VERSION);
        }
    }

    public static JSONObject LIZIZ(boolean z, long j, long j2, String str, HttpRequestInfo httpRequestInfo, Throwable th) throws JSONException {
        int iLIZIZ;
        JSONObject jSONObject = new JSONObject();
        if (z) {
            try {
                if (str.contains("&config_retry=b")) {
                    jSONObject.put("log_config_retry", 1);
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ima.fre7", "pac1j", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                return jSONObject;
            }
        }
        String[] strArr = new String[1];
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
        if (httpRequestInfo != null) {
            jSONObject.put("requestStart", httpRequestInfo.requestStart);
            jSONObject.put("responseBack", httpRequestInfo.responseBack);
            jSONObject.put("completeReadResponse", httpRequestInfo.completeReadResponse);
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
            jSONObject.put("download", httpRequestInfo.downloadFile);
        }
        if (HttpClient.isCronetClientEnable()) {
            jSONObject.put("netClientType", "CronetClient");
        } else {
            jSONObject.put("netClientType", "TTOkhttp3Client");
        }
        C2178041A5v c2178041A5v = C120C.LIZ;
        jSONObject.put("networkQuality", c2178041A5v.LIZIZ().toString());
        jSONObject.put("downloadSpeed", (int) c2178041A5v.LIZJ());
        if (!z && th != null) {
            jSONObject.put("errorDesc", Log.getStackTraceString(th));
        }
        jSONObject.put("duration", j);
        if (!TextUtils.isEmpty(str)) {
            jSONObject.put("uri", Uri.parse(str));
        }
        if (j2 > 0) {
            jSONObject.put("timestamp", j2);
        }
        if (z) {
            iLIZIZ = CameraPositionSearchWaitTime.DEFAULT;
        } else {
            iLIZIZ = C2178201A6l.LIZIZ(th, strArr);
        }
        jSONObject.put("status", iLIZIZ);
        if (!TextUtils.isEmpty(strArr[0])) {
            jSONObject.put("ip", strArr[0]);
        }
        jSONObject.put("network_type", NetworkUtils.getNetworkTypeWithCert(AppContextManager.INSTANCE.getApplicationContext().getApplicationContext(), TokenCert.with("bpea-lme_lighten_monitor_aweme_image_api")).getValue());
        return jSONObject;
    }
}
