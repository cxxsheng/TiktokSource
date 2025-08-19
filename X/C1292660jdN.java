package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.bytedance.retrofit2.SsResponse;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.api.tab.ability.ITopTabAbility;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jdN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1292660jdN {
    public static final boolean LIZ() {
        String strCurrentShowTab;
        ITopTabAbility topTabAbility = EzHomePage.getTopTabAbility();
        if (topTabAbility != null) {
            strCurrentShowTab = topTabAbility.currentShowTab(true);
        } else {
            strCurrentShowTab = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("tabid = ");
        sb.append(strCurrentShowTab);
        C21331418Td.LIZIZ(StringBuilderCache.release(sb));
        return Intrinsics.areEqual(strCurrentShowTab, "homepage_mediumvideo");
    }

    public static final Map<String, Number> LIZIZ(SsResponse<?> response, long j) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(response, "response");
        HashMap map = new HashMap();
        Object extraInfo = response.raw().getExtraInfo();
        if (extraInfo != null && (extraInfo instanceof BaseHttpRequestInfo)) {
            BaseHttpRequestInfo baseHttpRequestInfo = (BaseHttpRequestInfo) extraInfo;
            map.put("tt_dns_time", Long.valueOf(baseHttpRequestInfo.dnsTime));
            map.put("tt_connect_time", Long.valueOf(baseHttpRequestInfo.connectTime));
            map.put("tt_ssl_time", Long.valueOf(baseHttpRequestInfo.sslTime));
            map.put("tt_send_time", Long.valueOf(baseHttpRequestInfo.sendTime));
            map.put("tt_wait_time", Long.valueOf(baseHttpRequestInfo.ttfbMs));
            map.put("tt_receive_time", Long.valueOf(baseHttpRequestInfo.receiveTime));
            map.put("tt_total_time", Long.valueOf(baseHttpRequestInfo.totalTime));
            map.put("is_socket_reused", Integer.valueOf(baseHttpRequestInfo.isSocketReused ? 1 : 0));
            map.put("tt_total_send_bytes", Long.valueOf(baseHttpRequestInfo.sentByteCount));
            map.put("tt_total_receive_bytes", Long.valueOf(baseHttpRequestInfo.receivedByteCount));
            map.put("biz_request_to_interceptor", Long.valueOf(baseHttpRequestInfo.beforeAllInterceptors - j));
            map.put("interceptors_pre_duration", Long.valueOf(baseHttpRequestInfo.requestStart - baseHttpRequestInfo.beforeAllInterceptors));
            map.put("read_response_duration", Long.valueOf(baseHttpRequestInfo.requestEnd - baseHttpRequestInfo.responseBack));
        }
        RetrofitMetrics retrofitMetrics = response.getRetrofitMetrics();
        if (retrofitMetrics != null) {
            Long l = retrofitMetrics.responseInterceptDuration.get("CallServerInterceptor");
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            map.put("modelization", Long.valueOf(jLongValue));
            int size = retrofitMetrics.interceptorResponseInfos.size();
            if (size > 0) {
                map.put("interceptors_post_duration", Long.valueOf(retrofitMetrics.interceptorResponseInfos.get(size - 1).end - retrofitMetrics.toResponseEndTime));
            }
            map.put("biz_before_time", Long.valueOf(retrofitMetrics.executeTime - retrofitMetrics.appCreateRetrofitStartUpTime));
            map.put("biz_total_time", Long.valueOf(retrofitMetrics.executeCallEndTime - retrofitMetrics.appCreateRetrofitStartUpTime));
        }
        return map;
    }
}
