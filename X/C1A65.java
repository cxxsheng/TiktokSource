package X;

import com.bytedance.frameworks.baselib.network.http.BaseHttpRequestInfo;
import com.bytedance.frameworks.baselib.network.http.NetworkParams;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.retrofit2.RetrofitLayerMetrics;
import com.bytedance.retrofit2.RetrofitMetrics;
import com.ttnet.org.chromium.net.TTMonitorProvider;
import com.ttnet.org.chromium.net.impl.NetworkExceptionImpl;
import java.net.ConnectException;
import java.net.NoRouteToHostException;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.net.UnknownHostException;
import org.apache.http.conn.ConnectTimeoutException;
import org.chromium.CronetAppProviderManager;
import org.chromium.CronetDependManager;

/* renamed from: X.1A65, reason: invalid class name */
/* loaded from: classes41.dex */
public final class C1A65 extends TTMonitorProvider {
    public static C1A65 LIZ;

    @Override // com.ttnet.org.chromium.net.TTMonitorProvider
    public final boolean handleApiSample(String str, String str2) {
        return true;
    }

    public static C1A65 LIZ() {
        if (LIZ == null) {
            synchronized (C1A65.class) {
                if (LIZ == null) {
                    LIZ = new C1A65();
                }
            }
        }
        return LIZ;
    }

    @Override // com.ttnet.org.chromium.net.TTMonitorProvider
    public final void sendAppMonitorEvent(String str, String str2) {
        CronetAppProviderManager.inst().LIZIZ(str, str2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v10, types: [java.net.SocketException] */
    /* JADX WARN: Type inference failed for: r2v11, types: [org.apache.http.conn.ConnectTimeoutException] */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.net.ConnectException] */
    /* JADX WARN: Type inference failed for: r2v13, types: [java.net.SocketTimeoutException] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.net.ConnectException] */
    /* JADX WARN: Type inference failed for: r2v16, types: [java.net.UnknownHostException] */
    /* JADX WARN: Type inference failed for: r2v9, types: [java.net.NoRouteToHostException] */
    @Override // com.ttnet.org.chromium.net.TTMonitorProvider
    public final void handleApiResult(boolean z, String str, String str2, String str3, long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, boolean z2, long j11, long j12, String str4, String str5, String str6, int i, int i2, String str7) {
        NetworkExceptionImpl noRouteToHostException;
        int i3 = i;
        BaseHttpRequestInfo baseHttpRequestInfoCreateHttpRequestInfo = BaseHttpRequestInfo.createHttpRequestInfo();
        baseHttpRequestInfoCreateHttpRequestInfo.traceCode = str2;
        baseHttpRequestInfoCreateHttpRequestInfo.remoteIp = str3;
        baseHttpRequestInfoCreateHttpRequestInfo.appLevelRequestStart = j;
        baseHttpRequestInfoCreateHttpRequestInfo.beforeAllInterceptors = j;
        baseHttpRequestInfoCreateHttpRequestInfo.requestStart = j2;
        RetrofitMetrics retrofitMetrics = baseHttpRequestInfoCreateHttpRequestInfo.metrics;
        RetrofitLayerMetrics.EventTimestamp eventTimestamp = retrofitMetrics.retrofit.eventTs;
        eventTimestamp.ssHttpCallApiStartTime = j2;
        baseHttpRequestInfoCreateHttpRequestInfo.requestEnd = j5;
        eventTimestamp.requestEndTime = j5;
        retrofitMetrics.setKernelDns(j6);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setKernelTCPConnect(j7);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setKernelTls(j8);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setKernelSend(j9);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setKernelTTFB(j11);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setKernelReceiveBody(j10);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setKernelTotal(j5 - j2);
        baseHttpRequestInfoCreateHttpRequestInfo.metrics.setNetworkKernelRawRequestLog(str4);
        baseHttpRequestInfoCreateHttpRequestInfo.responseBack = j3;
        baseHttpRequestInfoCreateHttpRequestInfo.completeReadResponse = j4;
        baseHttpRequestInfoCreateHttpRequestInfo.isSocketReused = z2;
        baseHttpRequestInfoCreateHttpRequestInfo.receivedByteCount = j12;
        baseHttpRequestInfoCreateHttpRequestInfo.requestHeaders = str5;
        baseHttpRequestInfoCreateHttpRequestInfo.responseHeaders = str6;
        baseHttpRequestInfoCreateHttpRequestInfo.httpClientType = 0;
        if (z) {
            NetworkParams.monitorApiOk(str, baseHttpRequestInfoCreateHttpRequestInfo);
            return;
        }
        switch (i3) {
            case 1:
                i3 = 1;
                break;
            case 2:
                i3 = 2;
                break;
            case 3:
                i3 = 3;
                break;
            case 4:
                i3 = 4;
                break;
            case 5:
                i3 = 5;
                break;
            case 6:
                i3 = 6;
                break;
            case 7:
                i3 = 7;
                break;
            case 8:
                i3 = 8;
                break;
            case 9:
                i3 = 9;
                break;
            case 10:
                i3 = 10;
                break;
            case 11:
                i3 = 11;
                break;
            default:
                if (CronetDependManager.inst().loggerDebug()) {
                    CronetDependManager cronetDependManagerInst = CronetDependManager.inst();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Unknown error code: ");
                    sb.append(i3);
                    cronetDependManagerInst.loggerD("monitor", StringBuilderCache.release(sb));
                    break;
                }
                break;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("Exception in CronetUrlRequest: ");
        sb2.append(str7);
        NetworkExceptionImpl networkExceptionImpl = new NetworkExceptionImpl(StringBuilderCache.release(sb2), i3, i2);
        switch (networkExceptionImpl.getErrorCode()) {
            case 1:
                noRouteToHostException = new UnknownHostException(networkExceptionImpl.getMessage());
                break;
            case 2:
            case 3:
                noRouteToHostException = new ConnectException(networkExceptionImpl.getMessage());
                break;
            case 4:
                noRouteToHostException = new SocketTimeoutException(networkExceptionImpl.getMessage());
                break;
            case 5:
            case 7:
                noRouteToHostException = new ConnectException(networkExceptionImpl.getMessage());
                break;
            case 6:
                noRouteToHostException = new ConnectTimeoutException(networkExceptionImpl.getMessage());
                break;
            case 8:
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("reset by peer ");
                sb3.append(networkExceptionImpl.getMessage());
                noRouteToHostException = new SocketException(StringBuilderCache.release(sb3));
                break;
            case 9:
                noRouteToHostException = new NoRouteToHostException(networkExceptionImpl.getMessage());
                break;
            default:
                NetworkParams.monitorApiError(str, baseHttpRequestInfoCreateHttpRequestInfo, networkExceptionImpl);
        }
        networkExceptionImpl = noRouteToHostException;
        NetworkParams.monitorApiError(str, baseHttpRequestInfoCreateHttpRequestInfo, networkExceptionImpl);
    }
}
