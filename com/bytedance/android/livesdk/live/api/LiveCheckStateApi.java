package com.bytedance.android.livesdk.live.api;

import X.C938650aQO;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveCheckStateApi {
    @POST("/webcast/im/subscribe/")
    Observable<Object> checkUserLiveStatusPushByHttp(@Body C938650aQO c938650aQO);
}
