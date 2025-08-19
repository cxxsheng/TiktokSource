package X;

import android.os.SystemClock;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.network.http.cronet.impl.CronetIOException;
import com.bytedance.frameworks.baselib.network.http.exception.HttpResponseException;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.network.Network;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.ttnet.HttpClient;
import com.bytedance.ttnet.TTNetInit;
import com.bytedance.ttnet.config.AppConfig;
import com.bytedance.ttnet.http.HttpRequestInfo;
import com.google.gson.JsonSyntaxException;
import com.google.gson.stream.MalformedJsonException;
import com.ss.android.ugc.aweme.ab.PartnerInterceptorsTimeExp;
import com.ss.android.ugc.aweme.ab.RequestLogMetricsOptExp;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.base.api.exceptions.ApiException;
import com.ss.android.ugc.aweme.base.api.exceptions.local.JSONParseException;
import com.ss.android.ugc.aweme.base.api.exceptions.server.ApiServerException;
import com.ss.android.ugc.aweme.net.monitor.TrafficErrorManager;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1A61, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A61 extends AbstractC1287930jVk {
    public static void LJIIL(JSONObject jSONObject) {
        String strOptString = jSONObject.optString("url", "");
        if (!TextUtils.isEmpty(strOptString) && !strOptString.endsWith("jpeg")) {
            if (strOptString.contains("/aweme/v") || strOptString.contains("/tfe/api/") || strOptString.contains("/user/info/") || strOptString.contains("/passport/") || strOptString.contains("/ies/speed/")) {
                TerminalMonitor.monitorCommonLog("api_libra", jSONObject);
            }
        }
    }

    public static void LJIILIIL(JSONObject jSONObject) {
        try {
            jSONObject.put("nt_band_width", C120C.LIZ.LIZIZ());
            jSONObject.put("cdn_nt_band_width", C19871512iE.LIZ.LIZIZ());
            jSONObject.put("cronet_open", AppConfig.getInstance(TTNetInit.getTTNetDepend().getContext()).LJ());
            jSONObject.put("cronet_plugin_install", TTNetInit.getTTNetDepend().isCronetPluginInstalled());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.n.mon.cro5", "tracro1swandot", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
        }
    }

    public static void LJIIIZ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo instanceof C20147413ld) {
            C20147413ld c20147413ld = (C20147413ld) httpRequestInfo;
            jSONObject.put("player_id", c20147413ld.LIZ);
            jSONObject.put("video_cache_use_ttnet", c20147413ld.LIZIZ);
            jSONObject.put("video_cache_retry_count", c20147413ld.LIZJ);
        }
    }

    @Override // X.AbstractC1287930jVk
    public final void LJ(HttpRequestInfo httpRequestInfo, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo != null) {
            LJIILIIL(jSONObject);
            try {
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
                    C13Q3.LJIJJ = httpRequestInfo.totalTime;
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
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.mon.cro5", "pacrepar16", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
    }

    public static void LJIIJ(long j, String str, String str2) {
        boolean z;
        String str3;
        if (C2178331A6y.LIZIZ()) {
            if (!TextUtils.isEmpty(str2) && str2.startsWith("image/")) {
                z = true;
            } else {
                z = false;
            }
            TrafficErrorManager trafficErrorManager = TrafficErrorManager.LIZ;
            String strLIZ = AnonymousClass0295.LIZ(str);
            if (z) {
                str3 = "ttnet-image";
            } else {
                str3 = "ttnet-other";
            }
            trafficErrorManager.LIZIZ(j, strLIZ, str3);
        }
    }

    public static void LJII(Throwable th, int i, RetrofitMetrics retrofitMetrics, JSONObject jSONObject) throws JSONException {
        int cronetInternalErrorCode;
        int i2;
        int i3;
        Throwable th2;
        if (retrofitMetrics == null) {
            return;
        }
        if (((Boolean) PartnerInterceptorsTimeExp.LIZ.getValue()).booleanValue()) {
            if (retrofitMetrics.bizExtraInfo.get("network_parter_requestduration") != null) {
                HashMap map = (HashMap) retrofitMetrics.bizExtraInfo.get("network_parter_requestduration");
                JSONObject jSONObject2 = new JSONObject();
                for (String str : map.keySet()) {
                    jSONObject2.put(str, map.get(str));
                }
                jSONObject.put("request_partner_interceptors_time", jSONObject2);
            }
            if (retrofitMetrics.bizExtraInfo.get("network_parter_responseduration") != null) {
                HashMap map2 = (HashMap) retrofitMetrics.bizExtraInfo.get("network_parter_responseduration");
                JSONObject jSONObject3 = new JSONObject();
                for (String str2 : map2.keySet()) {
                    jSONObject3.put(str2, map2.get(str2));
                }
                jSONObject.put("response_partner_interceptors_time", jSONObject3);
            }
        }
        Object obj = retrofitMetrics.bizExtraInfo.get("biz_tag");
        if (obj != null) {
            jSONObject.put("biz_tag", obj);
        }
        Object obj2 = retrofitMetrics.bizExtraInfo.get("scene_tag");
        if (obj2 != null) {
            jSONObject.put("scene_tag", obj2);
        }
        Object obj3 = retrofitMetrics.bizExtraInfo.get("tag_time");
        if (obj3 != null) {
            jSONObject.put("tag_time", obj3);
        }
        Object obj4 = retrofitMetrics.bizExtraInfo.get("activity");
        if (obj2 != null) {
            jSONObject.put("activity_name", obj4);
        }
        Object obj5 = retrofitMetrics.bizExtraInfo.get("biz_cache_enable");
        int i4 = 0;
        if (obj5 != null) {
            jSONObject.put("cache_enable", obj5);
            Object obj6 = retrofitMetrics.bizExtraInfo.get("biz_cache_type");
            if (obj6 == null) {
                obj6 = 0;
            }
            jSONObject.put("cache_type", obj6);
        }
        Object obj7 = retrofitMetrics.bizExtraInfo.get("last");
        if (obj7 != null) {
            jSONObject.put("last", obj7);
        }
        Object obj8 = retrofitMetrics.bizExtraInfo.get("retry");
        if (obj8 != null) {
            jSONObject.put("retry", obj8);
        }
        Object obj9 = retrofitMetrics.bizExtraInfo.get("biz_resp_msg");
        if (obj9 != null) {
            jSONObject.put("biz_error_msg", obj9);
        }
        if (th == null && (th2 = retrofitMetrics.interceptorResponseThrowable) != null) {
            th = th2;
        }
        if (th == null) {
            Object obj10 = retrofitMetrics.bizExtraInfo.get("biz_resp_code");
            if (obj10 instanceof Integer) {
                int iIntValue = ((Integer) obj10).intValue();
                if (iIntValue > 0) {
                    i3 = 40000000;
                } else if (iIntValue < 0) {
                    iIntValue = -iIntValue;
                    i3 = 41000000;
                }
                i4 = iIntValue + i3;
            }
            jSONObject.put("biz_err_code", i4);
            return;
        }
        if (th instanceof ApiServerException) {
            cronetInternalErrorCode = ((ApiException) th).getErrorCode();
            i2 = 90000000;
        } else {
            if (retrofitMetrics.responseConvertSuccess && !(th instanceof JSONParseException) && !(th.getCause() instanceof JSONParseException) && !(th instanceof JsonSyntaxException) && !(th.getCause() instanceof JsonSyntaxException) && !(th instanceof MalformedJsonException) && !(th.getCause() instanceof MalformedJsonException)) {
                if (th instanceof IllegalArgumentException) {
                    i4 = 70000000;
                } else if (th instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) th;
                    int statusCode = cronetIOException.getStatusCode();
                    if (statusCode > 0) {
                        i4 = statusCode + 60000000;
                    } else {
                        cronetInternalErrorCode = cronetIOException.getCronetInternalErrorCode();
                        if (cronetInternalErrorCode < 0) {
                            cronetInternalErrorCode = -cronetInternalErrorCode;
                        }
                        i2 = 50000000;
                    }
                } else if (th instanceof HttpResponseException) {
                    int statusCode2 = ((HttpResponseException) th).getStatusCode();
                    if (statusCode2 > 0) {
                        i4 = statusCode2 + 60000000;
                    }
                } else if (th instanceof IOException) {
                    i4 = i + 10000000;
                } else {
                    i4 = 10000000;
                }
            } else {
                i4 = 80000000;
            }
            jSONObject.put("biz_err_code", i4);
        }
        i4 = cronetInternalErrorCode + i2;
        jSONObject.put("biz_err_code", i4);
    }

    public static void LJIIIIZZ(JSONObject jSONObject, HttpRequestInfo httpRequestInfo, Throwable th, int i) throws JSONException {
        long jLongValue;
        Throwable th2;
        int i2;
        int statusCode;
        int i3;
        int i4;
        int i5;
        jSONObject.put("use_deprecated_api", httpRequestInfo.useDeprecatedApi);
        T t2 = httpRequestInfo.reqContext;
        if (t2 != 0) {
            long j = t2.protect_timeout;
            if (j > 0) {
                jSONObject.put("protect_timeout", j);
                jSONObject.put("connect_timeout", httpRequestInfo.reqContext.socket_connect_timeout);
                jSONObject.put("read_timeout", httpRequestInfo.reqContext.socket_read_timeout);
                jSONObject.put("write_timeout", httpRequestInfo.reqContext.socket_write_timeout);
            } else {
                jSONObject.put("connect_timeout", t2.timeout_connect);
                jSONObject.put("read_timeout", httpRequestInfo.reqContext.timeout_read);
                jSONObject.put("write_timeout", httpRequestInfo.reqContext.timeout_write);
            }
        }
        RetrofitMetrics retrofitMetrics = httpRequestInfo.metrics;
        if (retrofitMetrics == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        int i6 = C1281200jKt.LIZJ;
        if (i6 == 0) {
            arrayList.add("12263129");
        } else if (i6 == 1) {
            arrayList.add("12263130");
        }
        jSONObject.put("libra_vid", arrayList);
        jSONObject.put("resp_comp", retrofitMetrics.responseCompressType);
        jSONObject.put("req_comp", retrofitMetrics.requestCompressType);
        Long l = retrofitMetrics.responseInterceptDuration.get("CallServerInterceptor");
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        jSONObject.put("parse_time", jLongValue);
        jSONObject.put("priority_level", retrofitMetrics.priorityLevel);
        jSONObject.put("req_priority_level", retrofitMetrics.requestPriorityLevel);
        jSONObject.put("thread_priority", ThreadMethodProxy.currentThread().getPriority());
        if (((Boolean) RequestLogMetricsOptExp.LIZ.getValue()).booleanValue()) {
            if (httpRequestInfo.metrics.executeTime > 0) {
                jSONObject.put("biz_before_time", retrofitMetrics.executeTime - retrofitMetrics.appCreateRetrofitStartUpTime);
                jSONObject.put("queue_time", retrofitMetrics.responseChainTime - retrofitMetrics.executeTime);
                jSONObject.put("preprocess_time", retrofitMetrics.executeCallStartTime - retrofitMetrics.responseChainTime);
                jSONObject.put("realcall_time", retrofitMetrics.executeCallEndTime - retrofitMetrics.executeCallStartTime);
                jSONObject.put("is_async", 0);
                if (httpRequestInfo.downloadFile) {
                    if (retrofitMetrics.executeEndTime > 0) {
                        if (retrofitMetrics.interceptorResponseInfos.size() > 0) {
                            jSONObject.put("postprocess_time", retrofitMetrics.executeEndTime - retrofitMetrics.interceptorResponseInfos.get(0).start);
                        }
                        jSONObject.put("cb_time", retrofitMetrics.executeCallEndTime - retrofitMetrics.executeEndTime);
                    } else {
                        jSONObject.put("postprocess_time", -1);
                        jSONObject.put("cb_time", -1);
                        jSONObject.put("executeCallEndTime", retrofitMetrics.executeCallEndTime);
                        jSONObject.put("executeEndTime", retrofitMetrics.executeEndTime);
                    }
                    jSONObject.put("biz_total_time", retrofitMetrics.executeCallEndTime - retrofitMetrics.appCreateRetrofitStartUpTime);
                } else {
                    jSONObject.put("postprocess_time", retrofitMetrics.executeEndTime - retrofitMetrics.executeCallEndTime);
                    jSONObject.put("biz_total_time", retrofitMetrics.executeEndTime - retrofitMetrics.appCreateRetrofitStartUpTime);
                }
            } else {
                long j2 = retrofitMetrics.enqueueTime;
                if (j2 > 0) {
                    jSONObject.put("biz_before_time", j2 - retrofitMetrics.appCreateRetrofitStartUpTime);
                    jSONObject.put("queue_time", retrofitMetrics.responseChainTime - retrofitMetrics.enqueueTime);
                    jSONObject.put("preprocess_time", retrofitMetrics.executeCallStartTime - retrofitMetrics.responseChainTime);
                    jSONObject.put("realcall_time", retrofitMetrics.executeCallEndTime - retrofitMetrics.executeCallStartTime);
                    jSONObject.put("is_async", 1);
                    if (httpRequestInfo.downloadFile) {
                        if (retrofitMetrics.enqueueCallbackStartTime > 0) {
                            if (retrofitMetrics.interceptorResponseInfos.size() > 0) {
                                jSONObject.put("postprocess_time", retrofitMetrics.enqueueCallbackStartTime - retrofitMetrics.interceptorResponseInfos.get(0).start);
                            }
                            jSONObject.put("cb_time", retrofitMetrics.executeCallEndTime - retrofitMetrics.enqueueCallbackStartTime);
                        } else {
                            jSONObject.put("postprocess_time", -1);
                            jSONObject.put("cb_time", -1);
                            jSONObject.put("enqueueCallbackStartTime", retrofitMetrics.enqueueCallbackStartTime);
                            jSONObject.put("executeCallEndTime", retrofitMetrics.executeCallEndTime);
                        }
                        jSONObject.put("biz_total_time", retrofitMetrics.executeCallEndTime - retrofitMetrics.appCreateRetrofitStartUpTime);
                    } else {
                        long jUptimeMillis = SystemClock.uptimeMillis();
                        jSONObject.put("postprocess_time", retrofitMetrics.enqueueCallbackStartTime - retrofitMetrics.executeCallEndTime);
                        jSONObject.put("cb_time", jUptimeMillis - retrofitMetrics.enqueueCallbackStartTime);
                        jSONObject.put("biz_total_time", jUptimeMillis - retrofitMetrics.appCreateRetrofitStartUpTime);
                    }
                }
            }
        } else {
            long j3 = retrofitMetrics.enqueueCallbackEndTime;
            long j4 = 0;
            if (j3 > 0) {
                jSONObject.put("cb_time", j3 - retrofitMetrics.enqueueCallbackStartTime);
                jSONObject.put("biz_total_time", retrofitMetrics.enqueueCallbackEndTime - retrofitMetrics.appCreateRetrofitStartUpTime);
                jSONObject.put("is_async", 1);
                j4 = 0;
            } else {
                long j5 = retrofitMetrics.executeEndTime;
                if (j5 > 0) {
                    jSONObject.put("biz_total_time", j5 - retrofitMetrics.appCreateRetrofitStartUpTime);
                    jSONObject.put("is_async", 0);
                }
            }
            long j6 = retrofitMetrics.responseChainTime;
            if (j6 > j4) {
                long j7 = retrofitMetrics.enqueueTime;
                if (j7 > j4) {
                    jSONObject.put("queue_time", j6 - j7);
                }
            }
            long j8 = retrofitMetrics.enqueueTime;
            if (j8 > j4) {
                jSONObject.put("biz_before_time", j8 - retrofitMetrics.appCreateRetrofitStartUpTime);
            }
        }
        if (((Boolean) PartnerInterceptorsTimeExp.LIZ.getValue()).booleanValue()) {
            if (retrofitMetrics.bizExtraInfo.get("network_parter_requestduration") != null) {
                HashMap map = (HashMap) retrofitMetrics.bizExtraInfo.get("network_parter_requestduration");
                JSONObject jSONObject2 = new JSONObject();
                for (String str : map.keySet()) {
                    jSONObject2.put(str, map.get(str));
                }
                jSONObject.put("request_partner_interceptors_time", jSONObject2);
            }
            if (retrofitMetrics.bizExtraInfo.get("network_parter_responseduration") != null) {
                HashMap map2 = (HashMap) retrofitMetrics.bizExtraInfo.get("network_parter_responseduration");
                JSONObject jSONObject3 = new JSONObject();
                for (String str2 : map2.keySet()) {
                    jSONObject3.put(str2, map2.get(str2));
                }
                jSONObject.put("response_partner_interceptors_time", jSONObject3);
            }
        }
        if (retrofitMetrics.interceptorRequestInfos.size() > 0) {
            if (((Boolean) PartnerInterceptorsTimeExp.LIZ.getValue()).booleanValue()) {
                HashMap map3 = new HashMap();
                for (int i7 = 0; i7 < retrofitMetrics.interceptorRequestInfos.size(); i7++) {
                    RetrofitMetrics.InterceptorInfo interceptorInfo = retrofitMetrics.interceptorRequestInfos.get(i7);
                    long j9 = interceptorInfo.end - interceptorInfo.start;
                    Long l2 = (Long) map3.get(interceptorInfo.name);
                    if (l2 == null) {
                        map3.put(interceptorInfo.name, Long.valueOf(j9));
                    } else {
                        map3.put(interceptorInfo.name, Long.valueOf(l2.longValue() + j9));
                    }
                }
                JSONObject jSONObject4 = new JSONObject();
                for (String str3 : map3.keySet()) {
                    jSONObject4.put(str3, map3.get(str3));
                }
                jSONObject.put("request_interceptors_time", jSONObject4);
                HashMap map4 = new HashMap();
                for (int i8 = 0; i8 < retrofitMetrics.interceptorResponseInfos.size(); i8++) {
                    RetrofitMetrics.InterceptorInfo interceptorInfo2 = retrofitMetrics.interceptorResponseInfos.get(i8);
                    long j10 = interceptorInfo2.end - interceptorInfo2.start;
                    Long l3 = (Long) map4.get(interceptorInfo2.name);
                    if (l3 == null) {
                        map4.put(interceptorInfo2.name, Long.valueOf(j10));
                    } else {
                        map4.put(interceptorInfo2.name, Long.valueOf(l3.longValue() + j10));
                    }
                }
                JSONObject jSONObject5 = new JSONObject();
                for (String str4 : map4.keySet()) {
                    jSONObject5.put(str4, map4.get(str4));
                }
                jSONObject.put("response_interceptors_time", jSONObject5);
            } else {
                HashMap map5 = new HashMap();
                long j11 = 0;
                for (int i9 = 0; i9 < retrofitMetrics.interceptorRequestInfos.size(); i9++) {
                    RetrofitMetrics.InterceptorInfo interceptorInfo3 = retrofitMetrics.interceptorRequestInfos.get(i9);
                    long j12 = interceptorInfo3.end - interceptorInfo3.start;
                    j11 += j12;
                    Long l4 = (Long) map5.get(interceptorInfo3.name);
                    if (l4 == null) {
                        map5.put(interceptorInfo3.name, Long.valueOf(j12));
                    } else {
                        map5.put(interceptorInfo3.name, Long.valueOf(l4.longValue() + j12));
                    }
                }
                JSONObject jSONObject6 = new JSONObject();
                jSONObject6.put("total", j11);
                JSONArray jSONArray = new JSONArray();
                for (Object obj : map5.keySet()) {
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("name", obj);
                    jSONObject7.put("time", map5.get(obj));
                    jSONArray.put(jSONObject7);
                }
                jSONObject6.put("value", jSONArray);
                jSONObject.put("request_interceptors_time", jSONObject6);
                HashMap map6 = new HashMap();
                long j13 = 0;
                for (int i10 = 0; i10 < retrofitMetrics.interceptorResponseInfos.size(); i10++) {
                    RetrofitMetrics.InterceptorInfo interceptorInfo4 = retrofitMetrics.interceptorResponseInfos.get(i10);
                    long j14 = interceptorInfo4.end - interceptorInfo4.start;
                    j13 += j14;
                    Long l5 = (Long) map6.get(interceptorInfo4.name);
                    if (l5 == null) {
                        map6.put(interceptorInfo4.name, Long.valueOf(j14));
                    } else {
                        map6.put(interceptorInfo4.name, Long.valueOf(l5.longValue() + j14));
                    }
                }
                JSONObject jSONObject8 = new JSONObject();
                jSONObject8.put("total", j13);
                JSONArray jSONArray2 = new JSONArray();
                for (Object obj2 : map6.keySet()) {
                    JSONObject jSONObject9 = new JSONObject();
                    jSONObject9.put("name", obj2);
                    jSONObject9.put("time", map6.get(obj2));
                    jSONArray2.put(jSONObject9);
                }
                jSONObject8.put("value", jSONArray2);
                jSONObject.put("response_interceptors_time", jSONObject8);
            }
        }
        Object obj3 = retrofitMetrics.bizExtraInfo.get("biz_tag");
        if (obj3 != null) {
            jSONObject.put("biz_tag", obj3);
        }
        Object obj4 = retrofitMetrics.bizExtraInfo.get("scene_tag");
        if (obj4 != null) {
            jSONObject.put("scene_tag", obj4);
        }
        Object obj5 = retrofitMetrics.bizExtraInfo.get("tag_time");
        if (obj5 != null) {
            jSONObject.put("tag_time", obj5);
        }
        Object obj6 = retrofitMetrics.bizExtraInfo.get("activity");
        if (obj4 != null) {
            jSONObject.put("activity_name", obj6);
        }
        Object obj7 = retrofitMetrics.bizExtraInfo.get("biz_cache_enable");
        if (obj7 != null) {
            jSONObject.put("cache_enable", obj7);
            Object obj8 = retrofitMetrics.bizExtraInfo.get("biz_cache_type");
            if (obj8 == null) {
                obj8 = 0;
            }
            jSONObject.put("cache_type", obj8);
        }
        Object obj9 = retrofitMetrics.bizExtraInfo.get("last");
        if (obj9 != null) {
            jSONObject.put("last", obj9);
        }
        Object obj10 = retrofitMetrics.bizExtraInfo.get("retry");
        if (obj10 != null) {
            jSONObject.put("retry", obj10);
        }
        if (th != null || (th2 = retrofitMetrics.interceptorResponseThrowable) == null) {
            th2 = th;
        }
        Object obj11 = retrofitMetrics.bizExtraInfo.get("biz_resp_msg");
        if (obj11 != null) {
            jSONObject.put("biz_error_msg", obj11);
        }
        if (th2 == null) {
            Object obj12 = retrofitMetrics.bizExtraInfo.get("biz_resp_code");
            if (obj12 instanceof Integer) {
                int iIntValue = ((Integer) obj12).intValue();
                if (iIntValue > 0) {
                    i5 = 40000000;
                } else {
                    if (iIntValue < 0) {
                        iIntValue = -iIntValue;
                        i5 = 41000000;
                    }
                    i4 = 0;
                }
                i4 = iIntValue + i5;
            } else {
                i4 = 0;
            }
            jSONObject.put("biz_err_code", i4);
            return;
        }
        if (th2 instanceof ApiServerException) {
            statusCode = ((ApiException) th2).getErrorCode();
            i3 = 90000000;
        } else {
            if (retrofitMetrics.responseConvertSuccess && !(th2 instanceof JSONParseException) && !(th2.getCause() instanceof JSONParseException) && !(th2 instanceof JsonSyntaxException) && !(th2.getCause() instanceof JsonSyntaxException) && !(th2 instanceof MalformedJsonException) && !(th2.getCause() instanceof MalformedJsonException)) {
                if (th2 instanceof IllegalArgumentException) {
                    i2 = 70000000;
                } else if (th2 instanceof CronetIOException) {
                    CronetIOException cronetIOException = (CronetIOException) th2;
                    statusCode = cronetIOException.getStatusCode();
                    if (statusCode > 0) {
                        i3 = 60000000;
                    } else {
                        statusCode = cronetIOException.getCronetInternalErrorCode();
                        if (statusCode < 0) {
                            statusCode = -statusCode;
                        }
                        i3 = 50000000;
                    }
                } else if (th2 instanceof HttpResponseException) {
                    int statusCode2 = ((HttpResponseException) th2).getStatusCode();
                    if (statusCode2 > 0) {
                        i2 = statusCode2 + 60000000;
                    } else {
                        i2 = 0;
                    }
                } else if (th2 instanceof IOException) {
                    i2 = i + 10000000;
                } else {
                    i2 = 10000000;
                }
            } else {
                i2 = 80000000;
            }
            jSONObject.put("biz_err_code", i2);
        }
        i2 = statusCode + i3;
        jSONObject.put("biz_err_code", i2);
    }

    public static void LJIIJJI(long j, String str, String str2, HttpRequestInfo httpRequestInfo, int i, JSONObject jSONObject) throws JSONException {
        int intValue = ABManager.getInstance().getIntValue(true, "enable_api_libra", 31744, 0);
        if (intValue > 0) {
            jSONObject.put("libra_id", intValue);
            jSONObject.put("status", i);
            jSONObject.put("duration", j);
            jSONObject.put("url", str);
            jSONObject.put("trace_code", str2);
            LJIIL(jSONObject);
        }
        LJIIJ(httpRequestInfo.sentByteCount + httpRequestInfo.receivedByteCount, str, httpRequestInfo.contentType);
    }

    /* JADX WARN: Removed duplicated region for block: B:41:0x0119 A[Catch: all -> 0x0142, TryCatch #0 {all -> 0x0142, blocks: (B:39:0x0109, B:41:0x0119, B:42:0x0137), top: B:47:0x0109 }] */
    @Override // X.AbstractC1287930jVk
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(long r24, long r26, java.lang.String r28, java.lang.String r29, java.lang.String r30, com.bytedance.ttnet.http.HttpRequestInfo r31, org.json.JSONObject r32) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 330
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1A61.LIZLLL(long, long, java.lang.String, java.lang.String, java.lang.String, com.bytedance.ttnet.http.HttpRequestInfo, org.json.JSONObject):void");
    }

    @Override // X.AbstractC1287930jVk
    public final void LIZJ(long j, long j2, String str, String str2, String str3, HttpRequestInfo httpRequestInfo, Throwable th, JSONObject jSONObject) throws JSONException {
        if (httpRequestInfo == null) {
            return;
        }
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
                jSONObject.put("addExecutorToAllInterceptors", httpRequestInfo.beforeAllInterceptors - httpRequestInfo.appLevelRequestStart);
                jSONObject.put("addExecutorTime", httpRequestInfo.appLevelRequestStart);
                jSONObject.put("allInterceptorsTime", httpRequestInfo.beforeAllInterceptors);
                jSONObject.put("fallback", httpRequestInfo.fallbackReason);
                jSONObject.put("requestHeader", httpRequestInfo.requestHeaders);
                jSONObject.put("responseHeader", httpRequestInfo.responseHeaders);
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
                    CatcherTrace.reportThrowable(th2, "c.b.ie.u.aw.n.mon.cro5", "oapier", "java/lang/Throwable", ProfileManager.VERSION);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th2);
                }
                LJIIIIZZ(jSONObject, httpRequestInfo, th, iLIZJ);
            } catch (JSONException e) {
                CatcherTrace.reportThrowable(e, "c.b.ie.u.aw.n.mon.cro5", "oapier", "org/json/JSONException", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        TerminalMonitor.monitorApiError(j, j2, str, str3, str2, iLIZIZ, jSONObject);
        TerminalMonitor.monitorSLA(j, j2, str, str3, str2, iLIZIZ, jSONObject);
        try {
            int intValue = ABManager.getInstance().getIntValue(true, "enable_api_libra", 31744, 0);
            if (intValue > 0) {
                jSONObject.put("libra_id", intValue);
                jSONObject.put("status", iLIZIZ);
                jSONObject.put("duration", j);
                jSONObject.put("url", str);
                jSONObject.put("trace_code", str2);
                LJIIL(jSONObject);
            }
            LJIIJ(httpRequestInfo.sentByteCount + httpRequestInfo.receivedByteCount, str, httpRequestInfo.contentType);
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.ie.u.aw.n.mon.cro5", "oapier", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th3);
        }
    }
}
