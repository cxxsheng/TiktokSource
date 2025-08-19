package cn.ever.cloud.android.config;

import cn.ever.cloud.network.retrofit.NetCall;
import cn.ever.cloud.network.retrofit.NetRequest;
import cn.ever.cloud.network.retrofit.NetResponse;
import kotlin.coroutines.Continuation;

/* loaded from: classes41.dex */
public interface NetworkDepend {
    Object execute(NetCall netCall, Continuation<? super NetResponse> continuation);

    NetCall newNetCall(NetRequest netRequest);
}
