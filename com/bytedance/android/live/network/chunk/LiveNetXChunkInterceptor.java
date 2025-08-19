package com.bytedance.android.live.network.chunk;

import X.C442650HHg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.frameworks.baselib.netx.chunk.NetXChunkSource;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Header;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes21.dex */
public final class LiveNetXChunkInterceptor implements Interceptor {
    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse<?> intercept(Interceptor.Chain chain) throws IllegalAccessException {
        String value;
        String value2;
        Intrinsics.checkNotNullParameter(chain, "chain");
        Request request = chain.request();
        List<Header> listHeaders = request.headers("x-nx-chunk");
        if (listHeaders != null && (r3 = listHeaders.iterator()) != null) {
            for (Header header : listHeaders) {
                String value3 = header.getValue();
                if (C442650HHg.LIZIZ() && !Intrinsics.areEqual(value3, "1.0")) {
                    request.getHeaders().remove(header);
                }
            }
        }
        SsResponse<?> ssResponseProceed = chain.proceed(request);
        Object objBody = ssResponseProceed.body();
        if (objBody instanceof LiveNetXChunkSource) {
            NetXChunkSource netXChunkSource = (NetXChunkSource) objBody;
            Map<String, Object> extra = netXChunkSource.getExtra();
            Header firstHeader = ssResponseProceed.raw().getFirstHeader("x-tt-logid");
            String str = "";
            if (firstHeader == null || (value = firstHeader.getValue()) == null) {
                value = "";
            }
            extra.put("logId", value);
            Map<String, Object> extra2 = netXChunkSource.getExtra();
            Header firstHeader2 = ssResponseProceed.raw().getFirstHeader("x-tt-trace-id");
            if (firstHeader2 != null && (value2 = firstHeader2.getValue()) != null) {
                str = value2;
            }
            extra2.put("traceId", str);
            List<Header> listHeaders2 = ssResponseProceed.raw().headers("x-nx-chunk");
            if (listHeaders2 != null && listHeaders2.size() != 0) {
                listHeaders2.size();
                String value4 = listHeaders2.get(0).getValue();
                Intrinsics.checkNotNull(value4);
                int iIndexOf$default = StringsKt__StringsKt.indexOf$default((CharSequence) value4, ".", 0, false, 6, (Object) null);
                if (iIndexOf$default >= 0) {
                    String strSubstring = value4.substring(0, iIndexOf$default);
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    if (!Intrinsics.areEqual(ProfileManager.VERSION, strSubstring)) {
                        netXChunkSource.downgrade("version conflict");
                    }
                    netXChunkSource.enable();
                } else {
                    throw new IllegalAccessException("IllegalArgument NETX_CHUNK_VERSION_HEADER for live request");
                }
            } else {
                netXChunkSource.downgrade("server not support");
            }
        }
        Intrinsics.checkNotNull(ssResponseProceed);
        return ssResponseProceed;
    }
}
