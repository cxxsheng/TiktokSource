package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AnchorOpenApi {
    @POST("/webcast/openapi/follow/subscribe/")
    Observable<AbstractC19783912Ly> subscribeAudienceFollowAction(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/comment/subscribe/keyword/")
    Observable<AbstractC19783912Ly> subscribeSpecifiedContentComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("keywords") String str2);

    @POST("/webcast/openapi/comment/subscribe/spec_user/")
    Observable<AbstractC19783912Ly> subscribeSpecifiedUserComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("openids") String str2);

    @POST("/webcast/openapi/comment/unsubscribe/keyword/")
    Observable<AbstractC19783912Ly> unsubscribeAllSpecifiedContentComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/comment/unsubscribe/spec_user/")
    Observable<AbstractC19783912Ly> unsubscribeAllSpecifiedUserComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/follow/unsubscribe/")
    Observable<AbstractC19783912Ly> unsubscribeAudienceFollowAction(@Query(Constants.APP_ID) String str, @Query("room_id") long j);
}
