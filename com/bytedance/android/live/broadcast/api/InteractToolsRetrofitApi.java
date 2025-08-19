package com.bytedance.android.live.broadcast.api;

import X.C0BVS;
import X.C12M5;
import X.C2447509bi;
import X.C2450909cG;
import X.C2507709lQ;
import com.bytedance.android.live.broadcast.model.GetInteractGiftPoolResponse;
import com.bytedance.android.live.broadcast.model.StartPreCheckResponse;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface InteractToolsRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/start_task")
    Observable<C12M5<Object>> checkPluginPermission(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("plugin_type") Integer num, @Field("debug") boolean z, @Field("no_push_task") boolean z2);

    @GET("https://webcast-open.amemv.com/webcast/openapi/live_data/get_interact_gift_pool/")
    Observable<C12M5<GetInteractGiftPoolResponse>> getInteractGiftPool(@Query("mini_app_id") String str, @Query("room_id_str") String str2, @Query("interact_type") int i, @Query("req_from") int i2);

    @PbRequest
    @GET("/webcast/interact/open_data{methodPath}")
    Observable<C12M5<C2447509bi>> getLiveData(@Path("methodPath") String str, @Query("mini_app_id") String str2, @Query("room_id_str") String str3, @Query("params") String str4, @Query("plugin_type") Integer num);

    @GET("https://webcast-open.amemv.com/webcast/openapi/live_data/get_room_like_count/")
    Observable<C12M5<C2450909cG>> getRoomLikeCount(@Query("mini_app_id") String str, @Query("room_id_str") String str2);

    @FormUrlEncoded
    @PbRequest
    @POST("/webcast/interact/open_data{methodPath}")
    Observable<C12M5<C2447509bi>> postLiveData(@Path("methodPath") String str, @Field("mini_app_id") String str2, @Field("room_id_str") String str3, @Field("params") String str4, @Field("plugin_type") Integer num);

    @GET("/webcast/interact/activity/start_pre_check")
    Observable<C12M5<StartPreCheckResponse>> preCheckInteractTool(@Query("resource_id") String str, @Query("interaction_plugin_type") int i, @Query("check_source") int i2);

    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/report_history")
    Observable<C12M5<C0BVS>> reportHistory(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("plugin_type") Integer num);

    @FormUrlEncoded
    @POST("/webcast/interact/anchor/report_run_app")
    Observable<C12M5<C0BVS>> reportRunApp(@Field("run_app_list") String str, @Field("room_id") long j, @Field("report_timestamp") long j2);

    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/start_im_task")
    Observable<C12M5<C0BVS>> startIMTask(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("plugin_type") Integer num, @Field(PushMessageHelper.MESSAGE_TYPE) String str2);

    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/stop_all_plugin")
    Observable<C12M5<C0BVS>> stopAllTask(@Field("room_id") long j, @Field("plugin_type_list") String str);

    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/stop_im_task")
    Observable<C12M5<C0BVS>> stopIMTask(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field(PushMessageHelper.MESSAGE_TYPE) String str2, @Field("plugin_type") Integer num);

    @FormUrlEncoded
    @POST("/webcast/anchor/interaction_plugin/stop_task")
    Observable<C12M5<Object>> stopTask(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("start_id") String str2, @Field("plugin_type") Integer num, @Field("stop_all") Boolean bool);

    @POST("/webcast/interact/activity/report_data")
    Observable<C12M5<C2507709lQ>> uploadInteractToolData(@Query("challenge_id") String str, @Query("room_id") long j, @Query("data") String str2);

    @POST("/webcast/interact/activity/report_instruction")
    Observable<C12M5<C0BVS>> uploadInteractToolInstruction(@Query("challenge_id") String str, @Query("room_id") long j, @Query("data") String str2);
}
