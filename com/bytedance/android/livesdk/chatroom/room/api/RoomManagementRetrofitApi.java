package com.bytedance.android.livesdk.chatroom.room.api;

import X.C12M5;
import X.C1430760nE7;
import X.C1449230nhu;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.MonitorTimeCost;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.live.network.chunk.LiveNetXChunkSource;
import com.bytedance.android.live.network.response.EnterRoomInfoResult;
import com.bytedance.android.livesdk.chatroom.model.EnterRoomExtra;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.live.room.BackendData;
import com.bytedance.android.livesdkapi.ping.PingResult;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Streaming;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public interface RoomManagementRetrofitApi {
    @GET("/webcast/room/enter_backend/")
    Observable<C12M5<BackendData>> backendRoom(@Query("room_id") long j, @Query("biz_params") String str, @QueryMap Map<String, String> map);

    @GET("/webcast/room/enter_backend/")
    @Streaming
    Observable<LiveNetXChunkSource<C12M5<BackendData>>> backendRoomV2(@Header("x-nx-chunk") String str, @Query("room_id") long j, @Query("biz_params") String str2, @QueryMap Map<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/create/")
    Observable<C1449230nhu<Room>> createRoom(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @MonitorTimeCost(key = "enterRoom")
    @PbRequest("room")
    @POST("/webcast/room/enter/")
    Observable<C1430760nE7<Room, EnterRoomExtra>> enterRoom(@Field("room_id") long j, @Field("hold_living_room") long j2, @Field("is_login") long j3, @Field("enter_from_uid_by_shared") long j4, @Field("video_id") long j5, @FieldMap Map<String, String> map, @Header("Room-Enter-User-Login-Ab") String str);

    @FormUrlEncoded
    @MonitorTimeCost(key = "enterRoom")
    @PbRequest("room")
    @POST("/webcast/room/enter/")
    Observable<C1430760nE7<Room, EnterRoomExtra>> enterRoom(@Field("room_id") long j, @Field("hold_living_room") long j2, @Field("is_login") long j3, @Field("enter_from_uid_by_shared") long j4, @Field("video_id") long j5, @FieldMap Map<String, String> map, @Header("Room-Enter-User-Login-Ab") String str, @Header("live-multi-path") String str2, @Header("live-api-priority") String str3);

    @GET("/webcast/linkmic_audience/enter_info/")
    Single<C12M5<EnterRoomInfoResult>> enterRoomInfo(@Query("room_id") long j, @Query("use_play_mode_info") boolean z);

    @PbRequest("room")
    @GET("/webcast/room/info/")
    Observable<C941030aUE<Room>> fetchRoom(@QueryMap HashMap<String, String> map);

    @PbRequest("room")
    @GET("/webcast/room/info_by_user/")
    Observable<C941030aUE<Room>> fetchUserRoom(@Query("user_id") long j, @Query("user_open_id") String str, @Query("sec_user_id") String str2);

    @GET("/webcast/room/finish_abnormal/")
    Observable<C941030aUE<Object>> finishRoomAbnormal();

    @FormUrlEncoded
    @POST("/webcast/room/mget_info/")
    Observable<C941030aUE<Map<String, Room>>> getMultipleRoomInfo(@Field("room_ids") String str);

    @GET("/webcast/room/info_by_scene/")
    Observable<C941030aUE<Room>> getRoomInfoByScene(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/room/info/")
    Call<C941030aUE<Room>> getRoomStats(@Query("is_anchor") boolean z, @Query("room_id") long j, @Query("pack_level") int i);

    @GET("/webcast/room/info/")
    Call<C941030aUE<Room>> getRoomStats(@Query("is_anchor") boolean z, @Query("room_id") long j, @Query("pack_level") int i, @Query("from_type") int i2);

    @FormUrlEncoded
    @POST("/webcast/room/leave/")
    Observable<C941030aUE<Object>> leaveRoom(@Field("room_id") long j, @FieldMap HashMap<String, String> map);

    @GET("/webcast/room/ping/audience/")
    Observable<C941030aUE<PingResult>> sendPlayingPing(@Query("room_id") long j, @Query("only_status") int i, @QueryMap HashMap<String, String> map);

    @GET("/webcast/room/enter_preload/")
    Observable<C12M5<Room>> splitEnterRoom(@Query("room_id") long j, @Query("filter_field") int i, @QueryMap Map<String, String> map);
}
