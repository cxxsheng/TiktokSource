package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C1430760nE7;
import X.C1458550nww;
import X.C1474060oLx;
import X.C1475750oOg;
import X.C1475840oOp;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AnchorGameNetApi {
    @GET("/webcast/openapi/business/diamond/rank_list/")
    Observable<C1430760nE7<C1458550nww, OpenPlatformRespExtra>> getDiamondRankList(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/business/diamond/total/")
    Observable<C1430760nE7<C1475750oOg, OpenPlatformRespExtra>> getTotalDiamonds(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/openapi/v2/app/start/")
    Observable<C1430760nE7<C1474060oLx, OpenPlatformRespExtra>> sendAppStart(@Field("room_id") long j, @Field(Constants.APP_ID) String str, @Field("launch_source") long j2, @Field(MiPushMessage.KEY_EXTRA) String str2, @Field("is_before_start") boolean z, @Field("stamp") String str3, @Field("game_card") String str4, @Field("open_extra") String str5);

    @POST("/webcast/openapi/v2/app/stop/")
    Observable<C1430760nE7<C1475840oOp, OpenPlatformRespExtra>> sendAppStop(@Query("start_id") String str, @Query(Constants.APP_ID) String str2, @Query("room_id") long j, @Query(MiPushMessage.KEY_EXTRA) String str3, @Query("stop_xplay_info") String str4);

    @POST("/webcast/openapi/channel/send_data_from_anchor/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> sendMessageToAudience(@Query("room_id") long j, @Query(Constants.APP_ID) String str, @Query("send_type") long j2, @Query("to_open_id") String str2, @Query("data") String str3, @Query(MiPushMessage.KEY_EXTRA) String str4);

    @POST("/webcast/openapi/channel/send_status_msg/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> sendStatusMessage(@Query("room_id") long j, @Query(Constants.APP_ID) String str, @Query("send_type") long j2, @Query("status") long j3, @Query(MiPushMessage.KEY_EXTRA) String str2);

    @POST("/webcast/openapi/corner_mark/reach/all/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> showAllAudienceCornerMark(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/corner_mark/reach/spec/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> showSpecifyAudienceCornerMark(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("to_open_id") String str2);

    @POST("/webcast/openapi/follow/subscribe/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> subscribeAudienceFollowAction(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/comment/subscribe/keyword/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> subscribeSpecifiedContentComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("keywords") String str2);

    @POST("/webcast/openapi/comment/subscribe/spec_user/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> subscribeSpecifiedUserComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("openids") String str2);

    @POST("/webcast/openapi/comment/unsubscribe/keyword/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> unSubscribeAllSpecifiedContentComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/comment/unsubscribe/spec_user/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> unSubscribeAllSpecifiedUserComment(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/follow/unsubscribe/")
    Observable<C1430760nE7<Object, OpenPlatformRespExtra>> unSubscribeAudienceFollowAction(@Query(Constants.APP_ID) String str, @Query("room_id") long j);
}
