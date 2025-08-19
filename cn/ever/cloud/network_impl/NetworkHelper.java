package cn.ever.cloud.network_impl;

import cn.ever.cloud.network.retrofit.NetCall;
import cn.ever.cloud.network.retrofit.NetRequest;
import cn.ever.cloud.network.retrofit.NetResponse;
import com.bytedance.retrofit2.client.SsCall;
import com.bytedance.ttnet.HttpClient;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes41.dex */
public final class NetworkHelper {
    public static final NetworkHelper INSTANCE = new NetworkHelper();

    public final NetResponse execute(NetCall netCall) {
        Intrinsics.checkNotNullParameter(netCall, "netCall");
        return netCall.execute();
    }

    public final NetCall newNetCall(NetRequest request) {
        Intrinsics.checkNotNullParameter(request, "request");
        SsCall newSsCall = HttpClient.getHttpClient(request.getUrl()).newSsCall(NetworkHelperKt.toSsRequest(request));
        Intrinsics.checkNotNullExpressionValue(newSsCall, "newSsCall");
        return NetworkHelperKt.toNetCall(newSsCall);
    }
}
