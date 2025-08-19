package com.bytedance.android.live.openplatform.impl.minigameanchor.api;

import X.C1467800oBr;
import X.C1467850oBw;
import X.C1468080oCJ;
import X.C1468090oCK;
import X.C941030aUE;
import com.bytedance.android.live.openplatform.impl.minigameanchor.api.response.StartGameResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface MiniGameAnchorApi {
    @GET("/reward/miscellany/can_upload")
    Observable<C941030aUE<C1467800oBr>> checkLiveThreshold(@Query("task_id") String str, @Query("entrance_from") int i);

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/live/card/delete")
    Observable<C941030aUE<Object>> deleteExplainCard(@Field("room_id") long j);

    @GET("/mgplatform/api/apps/live/data/real_time")
    Observable<C941030aUE<C1468090oCK>> getRealTimeData(@Query("room_id") long j, @Query("start_id") String str);

    @GET("/mgplatform/api/apps/live/webcast_config")
    Observable<C941030aUE<C1467850oBw>> getWebcastMetaMicroGameConfig(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/pop/api/v2/live_page/switch_task")
    Observable<C941030aUE<Object>> previewSwitchTask(@Field("from_task_id") String str, @Field("to_task_id") String str2);

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/live/game/start")
    Observable<C941030aUE<StartGameResponse>> requestGameStart(@Field("aid") long j, @Field("room_id") long j2, @Field("launch_source") long j3, @Field("time_stamp") long j4, @Field("task_id") String str, @Field("mp_id") String str2, @Field("entrance_from") Integer num, @Field("open_extra") String str3);

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/live/game/stop")
    Observable<C941030aUE<Object>> requestGameStop(@Field("start_id") String str, @Field("aid") long j, @Field("room_id") long j2);

    @GET("/mgplatform/api/apps/live/start/config")
    Observable<C941030aUE<C1468080oCJ>> requestLotteryConfig(@Query("mp_id") String str, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/live/card/set")
    Observable<C941030aUE<Object>> setExplainCard(@Field("room_id") long j, @Field("task_id") String str);

    @FormUrlEncoded
    @POST("/reward/agreement/sign")
    Observable<C941030aUE<Object>> signUserAgreement(@Field("protocol_list") String str);

    @FormUrlEncoded
    @POST("/gw/api/author/star_author_register")
    Observable<C941030aUE<Object>> starAuthorRegister(@Field("source_type") int i);
}
