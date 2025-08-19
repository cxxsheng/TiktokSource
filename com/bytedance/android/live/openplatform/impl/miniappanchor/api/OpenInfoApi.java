package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C2494409jH;
import com.bytedance.android.live.openplatform.impl.miniappanchor.api.response.GetMicroAppOpenInfoResponse;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface OpenInfoApi {
    @POST("/webcast/microapp/get/micro_app_open_info/")
    Observable<C12M5<GetMicroAppOpenInfoResponse>> getMicroAppOpenInfo(@Body C2494409jH c2494409jH);
}
