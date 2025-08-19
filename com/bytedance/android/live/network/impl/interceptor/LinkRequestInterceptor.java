package com.bytedance.android.live.network.impl.interceptor;

import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.live.ILiveRoomService;
import com.bytedance.retrofit2.SsResponse;
import com.bytedance.retrofit2.client.Request;
import com.bytedance.retrofit2.intercept.Interceptor;

/* loaded from: classes35.dex */
public class LinkRequestInterceptor implements Interceptor {
    public final ILiveRoomService a = (ILiveRoomService) ServiceManager.getService(ILiveRoomService.class);

    @Override // com.bytedance.retrofit2.intercept.Interceptor
    public final SsResponse intercept(Interceptor.Chain chain) {
        Request request = chain.request();
        this.a.interceptLinkRequest(request.getPath());
        return chain.proceed(request);
    }
}
