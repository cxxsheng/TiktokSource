package com.bytedance.android.live.broadcastgame.opengame.network;

import X.C09ZV;
import X.C09ZX;
import X.C12M5;
import X.C1430760nE7;
import X.C1465910o8o;
import X.C1473990oLq;
import X.C1474100oM1;
import X.C1475140oNh;
import X.C1475340oO1;
import X.C1475500oOH;
import X.C1475690oOa;
import X.C1475850oOq;
import X.C1476130oPI;
import X.C2431209Xv;
import X.C2431409Xx;
import X.C2436509Zw;
import X.C2466709eo;
import X.C2502109kW;
import X.C2502309kY;
import X.C2502509ka;
import X.C2507509lO;
import X.C263270ADi;
import X.C941030aUE;
import com.bytedance.android.live.broadcastgame.opengame.network.model.OpenPlatformRespExtra;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface OpenGameApi {
    @GET("/webcast/openapi/business/individual/player/")
    Observable<C1430760nE7<C1475690oOa, OpenPlatformRespExtra>> checkIndividualPlayer(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("is_new") boolean z);

    @GET("/webcast/openapi/business/individual/intermediate_player/")
    Observable<ExtraResponse<C2436509Zw, OpenPlatformRespExtra>> checkIntermediateIndividualPlayer(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/performance/task/status/")
    Observable<C12M5<C2466709eo>> checkPerfTestStatus(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("task_id") String str2);

    @POST("/webcast/openapi/game_prop/usage_order/create/")
    Observable<ExtraResponse<C2507509lO, OpenPlatformRespExtra>> createPropUsageOrder(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("prop_id") long j2, @Query("prop_num") long j3);

    @POST("/webcast/openapi/apiconfig/")
    Observable<ExtraResponse<C1476130oPI, OpenPlatformRespExtra>> getApiConfig(@Query("room_id") long j, @Query(Constants.APP_ID) String str, @Query("cache_hash") String str2);

    @POST("/webcast/openapi/bootconfig/")
    Observable<C941030aUE<C1475140oNh>> getBootConfig(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @POST("/webcast/openapi/crypt/room/")
    Observable<C941030aUE<C1474100oM1>> getCrypt(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/user/info/mine/")
    Observable<C1430760nE7<C1475340oO1, OpenPlatformRespExtra>> getCurrentUserInfo(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/stamp/entrance_info/")
    Observable<C12M5<C263270ADi>> getEntranceInfo(@Query("room_id") long j);

    @GET("/webcast/openapi/room/info/")
    Observable<C1430760nE7<C1475500oOH, OpenPlatformRespExtra>> getRoomInfo(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/user/unencrypted_info/mine")
    Observable<ExtraResponse<C1473990oLq, OpenPlatformRespExtra>> getUserInfoV2(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @GET("/webcast/openapi/game_prop/player/query/")
    Observable<ExtraResponse<GetUserPropInfoResponse, OpenPlatformRespExtra>> getUserPropInfo(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("prop_ids_str") String str2);

    @POST("/webcast/openapi/linkmic/invite/")
    Observable<ExtraResponse<C2431209Xv, OpenPlatformRespExtra>> inviteLiveUser(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("open_id_list") String str2);

    @POST("/webcast/openapi/linkmic/kickout/")
    Observable<ExtraResponse<C2431409Xx, OpenPlatformRespExtra>> kickOutUser(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("open_id_list") String str2);

    @POST("/webcast/openapi/linkmic/camera/disable/")
    Observable<ExtraResponse<C09ZV, OpenPlatformRespExtra>> operateUserCamera(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("open_id_list") String str2, @Query("disable") int i);

    @POST("/webcast/openapi/linkmic/microphone/disable/")
    Observable<ExtraResponse<C09ZX, OpenPlatformRespExtra>> operateUserMicrophone(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("open_id_list") String str2, @Query("disable") int i);

    @POST("/webcast/openapi/performance/task/run/")
    Observable<C12M5<C2502109kW>> runPerfTestTask(@Query(Constants.APP_ID) String str, @Query("task_id") String str2, @Query("room_id") long j, @Query(Constants.EXTRA_KEY_APP_VERSION) String str3);

    @GET("/webcast/openapi/applet/audience/start/")
    Observable<ExtraResponse<C1465910o8o, OpenPlatformRespExtra>> sendAudienceStart(@Query("room_id") Long l, @Query(Constants.APP_ID) String str, @Query("anchor_id") String str2, @Query("live_scene_type") int i, @Query("is_debug") boolean z, @Query("launch_source") int i2);

    @GET("/webcast/openapi/applet/audience/stop/")
    Observable<ExtraResponse<C1475850oOq, OpenPlatformRespExtra>> sendAudienceStop(@Query("start_id") Long l, @Query(Constants.APP_ID) String str);

    @POST("/webcast/openapi/performance/task/finish/")
    Observable<C12M5<C2502309kY>> submitPerfTestTask(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("task_id") String str2);

    @POST("/webcast/openapi/performance/data/upload/")
    Observable<C12M5<C2502509ka>> uploadPerfTestData(@Query(Constants.APP_ID) String str, @Query("room_id") long j, @Query("task_id") String str2, @Query("data") String str3);
}
