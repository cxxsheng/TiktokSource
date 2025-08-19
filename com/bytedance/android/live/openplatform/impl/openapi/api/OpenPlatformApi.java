package com.bytedance.android.live.openplatform.impl.openapi.api;

import X.C1475310oNy;
import X.C1475360oO3;
import X.C1475490oOG;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.openplatform.impl.base.api.response.OpenPlatformRespExtra;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface OpenPlatformApi {
    @GET("/webcast/openapi/user/info/mine/")
    Observable<ExtraResponse<C1475310oNy, OpenPlatformRespExtra>> getCurrentUserInfo(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/room/info/")
    Observable<ExtraResponse<C1475490oOG, OpenPlatformRespExtra>> getRoomInfo(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/follow/status/")
    Observable<ExtraResponse<C1475360oO3, OpenPlatformRespExtra>> isFollowAnchor(@Query(Constants.APP_ID) String str, @Query("room_id") long j);
}
