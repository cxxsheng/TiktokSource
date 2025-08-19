package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.client.Request;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.0jdD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292560jdD {
    public final List<AbstractC1292820jdd> LIZ = new CopyOnWriteArrayList();

    public static void LIZ(BaseHttpRequestInfo baseHttpRequestInfo) {
        if (baseHttpRequestInfo.httpClientType == 0) {
            long j = baseHttpRequestInfo.dnsTime;
            if (j > 0) {
                C997103oM.LIZ.LJ(j, "feed_cronet_dns_duration");
            }
            long j2 = baseHttpRequestInfo.connectTime;
            if (j2 > 0) {
                C997103oM.LIZ.LJ(j2, "feed_cronet_connect_duration");
            }
            long j3 = baseHttpRequestInfo.sslTime;
            if (j3 > 0) {
                C997103oM.LIZ.LJ(j3, "feed_cronet_ssl_duration");
            }
            long j4 = baseHttpRequestInfo.sendTime;
            if (j4 > 0) {
                C997103oM.LIZ.LJ(j4, "feed_cronet_send_duration");
            }
            long j5 = baseHttpRequestInfo.ttfbMs;
            if (j5 > 0) {
                C997103oM.LIZ.LJ(j5, "feed_cronet_timing_waiting");
            }
            long j6 = baseHttpRequestInfo.receiveTime;
            if (j6 > 0) {
                C997103oM.LIZ.LJ(j6, "feed_cronet_receive_duration");
            }
            long j7 = baseHttpRequestInfo.totalTime;
            if (j7 > 0) {
                C997103oM.LIZ.LJ(j7, "feed_cronet_total");
            }
        }
    }

    public static void LIZJ(RetrofitMetrics retrofitMetrics) {
        for (RetrofitMetrics.InterceptorInfo interceptorInfo : retrofitMetrics.interceptorRequestInfos) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append(interceptorInfo.name);
            sb.append("_duration_pre");
            c1259950imc.LJ(interceptorInfo.end - interceptorInfo.start, StringBuilderCache.release(sb));
        }
        for (RetrofitMetrics.InterceptorInfo interceptorInfo2 : retrofitMetrics.interceptorResponseInfos) {
            C1259950imc c1259950imc2 = C997103oM.LIZ;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(interceptorInfo2.name);
            sb2.append("_duration_post");
            c1259950imc2.LJ(interceptorInfo2.end - interceptorInfo2.start, StringBuilderCache.release(sb2));
        }
    }

    public static void LIZIZ(Request request, BaseHttpRequestInfo baseHttpRequestInfo, RetrofitMetrics retrofitMetrics) {
        long j;
        long j2;
        if (request != null && retrofitMetrics != null) {
            C1259950imc c1259950imc = C997103oM.LIZ;
            if ((c1259950imc.LJ || (!C1241500iIr.LIZ)) && C1290670jaA.LIZIZ(request.getPath())) {
                long j3 = baseHttpRequestInfo.beforeAllInterceptors;
                long j4 = j3 - baseHttpRequestInfo.appLevelRequestStart;
                long j5 = baseHttpRequestInfo.requestStart;
                long j6 = j5 - j3;
                long j7 = baseHttpRequestInfo.responseBack;
                long j8 = j7 - j5;
                long j9 = baseHttpRequestInfo.requestEnd - j7;
                int size = retrofitMetrics.interceptorResponseInfos.size();
                if (size > 0) {
                    long j10 = retrofitMetrics.interceptorResponseInfos.get(size - 1).end;
                    j = j10 - retrofitMetrics.toResponseEndTime;
                    long j11 = retrofitMetrics.executeTime;
                    if (j11 <= 0) {
                        j11 = retrofitMetrics.enqueueTime;
                    }
                    j2 = j10 - j11;
                } else {
                    j = 0;
                    j2 = 0;
                }
                if (c1259950imc.LJ) {
                    c1259950imc.LJFF("feed_api_to_net_api", baseHttpRequestInfo.appLevelRequestStart, false);
                    c1259950imc.LJ(j4, "feed_net_api_to_interceptors");
                    c1259950imc.LJ(j6, "feed_interceptors_pre_duration");
                    c1259950imc.LJ(j8, "feed_network_to_response");
                    c1259950imc.LJ(j9, "feed_read_response_duration");
                    c1259950imc.LJ(j, "feed_interceptors_post_duration");
                    c1259950imc.LJ(j2, "feed_net_api_total");
                    LIZJ(retrofitMetrics);
                    LIZ(baseHttpRequestInfo);
                }
                if (!C1241500iIr.LIZ) {
                    C1241500iIr.LIZLLL(baseHttpRequestInfo.appLevelRequestStart, "feed_api_to_net_api");
                    C1241500iIr.LIZJ(j4, "feed_net_api_to_interceptors");
                    C1241500iIr.LIZJ(j6, "feed_interceptors_pre_duration");
                    C1241500iIr.LIZJ(j, "feed_interceptors_post_duration");
                }
            }
        }
    }
}
