package com.bytedance.android.livesdk.guardbox.api;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface GuardBoxApi {
    @GET("/webcast/growth/anchor_tool/mget_red_dot")
    Observable<MGetRedDotResponse> getGuardBoxRedDotState(@Query("items") String str);
}
