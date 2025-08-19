package com.bytedance.android.livesdk.chatroom.api;

import X.C0AL1;
import X.C0AN7;
import X.C0BVR;
import X.C12M5;
import X.C1430760nE7;
import X.C1449230nhu;
import X.C1531405sL;
import X.C2397981InJ;
import X.C2447909bm;
import X.C2532809pT;
import X.C2569209vL;
import X.C2569409vN;
import X.C266830ARa;
import X.C288400BBz;
import X.C941030aUE;
import com.bytedance.android.live.base.UplinkService;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.CheckAnchorMemorialResult;
import com.bytedance.android.livesdk.chatroom.model.CollectCenterEntranceResponse;
import com.bytedance.android.livesdk.chatroom.model.DecorationTextAuditResult;
import com.bytedance.android.livesdk.chatroom.model.FastMatchData;
import com.bytedance.android.livesdk.chatroom.model.LiveRoomIDData;
import com.bytedance.android.livesdk.chatroom.model.QueryCollectResponse;
import com.bytedance.android.livesdk.chatroom.model.ShareReportResult;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamInfoReqBean;
import com.bytedance.android.livesdk.chatroom.model.SyncStreamResponseData;
import com.bytedance.android.livesdk.chatroom.model.UserRankExtra;
import com.bytedance.android.livesdk.rank.model.CurrentRankListResponse;
import com.bytedance.android.livesdk.rank.model.PopularCardResponse;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.depend.model.report.ReportCommitData;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FieldMap;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.retrofit2.http.Url;
import com.bytedance.scene.Scene;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.Single;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes16.dex */
public interface RoomRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/audience_gift/receiver_add/")
    Observable<C941030aUE<C2569409vN>> addAudienceGiftReceiver(@Field("room_id") long j, @Field("anchor_id") String str, @Field("audience_id") String str2);

    @FormUrlEncoded
    @POST("/webcast/room/backrecord/cancel/")
    Observable<C1430760nE7<Void, Extra>> anchorCancelBacktrack(@Field("room_id") long j, @Field("execution_id") String str);

    @GET("/webcast/anchor/memorial/check_memorial/")
    Observable<C941030aUE<CheckAnchorMemorialResult>> checkAnchorMemorial(@Query("anchor_id") String str);

    @FormUrlEncoded
    @POST("/webcast/distribution/check_user_live_status/")
    Observable<C0BVR> checkUserLiveStatus(@Header("x-tt-request-tag") String str, @Field("user_ids") String str2, @Field("distribution_scenes") String str3);

    @GET("/webcast/room/collect_unread/")
    Observable<C941030aUE<Object>> collectUnreadRequest(@Query("room_id") long j, @Query("anchor_id") String str, @Query("unread_extra") String str2, @Query("room_ids") String str3);

    @FormUrlEncoded
    @POST("/webcast/room/create/")
    Observable<C1449230nhu<Room>> createRoom(@FieldMap HashMap<String, String> map);

    @GET("/hotsoon/room/{roomId}/_deblock_mosaic/")
    Observable<C941030aUE<Object>> deblockMosaic(@Path("roomId") long j);

    @FormUrlEncoded
    @POST("/webcast/room/digg/")
    Observable<C941030aUE<Object>> digg(@FieldMap HashMap<String, String> map);

    @GET("/webcast/room/audio_chat_setting_get/")
    Observable<C941030aUE<C2397981InJ>> fetchAudioChatSwitch(@Query("room_id") long j);

    @GET("/webcast/gameplay/applet/collection/query/")
    Observable<C12M5<QueryCollectResponse.Data>> fetchCollectList(@Query("anchor_id") long j);

    @GET("/webcast/openapi/room/info_by_user/")
    Observable<C941030aUE<Room>> fetchOpenApiUserRoom(@Query("open_id") String str, @Query(Scene.SCENE_SERVICE) String str2);

    @GET("/webcast/profit_open_game/center/entrance/")
    Observable<C12M5<CollectCenterEntranceResponse>> fetchProfitCollectList(@Query("room_id") long j, @Query("anchor_id") String str, @Query("request_from") long j2, @Query("live_scene") long j3);

    @PbRequest("room")
    @GET("/webcast/room/info/")
    Observable<C941030aUE<Room>> fetchRoom(@QueryMap HashMap<String, String> map);

    @PbRequest("room")
    @POST("/webcast/room/temp_state_area/")
    Observable<C941030aUE<C266830ARa>> fetchTempStateAreaData(@Query("room_id") long j);

    @PbRequest("room")
    @GET("/webcast/room/info_by_user/")
    Observable<C941030aUE<Room>> fetchUserRoom(@Query("user_id") String str, @Query("sec_user_id") String str2);

    @GET("/webcast/audience_gift/anchor_auth_info/")
    Observable<C941030aUE<C2447909bm>> getAudienceGiftAuthInfo(@Query("room_id") long j, @Query("anchor_id") String str);

    @GET("/webcast/ranklist/audience")
    Observable<C1430760nE7<CurrentRankListResponse, UserRankExtra>> getAudienceRankContent(@QueryMap HashMap<String, String> map);

    @FormUrlEncoded
    @PbRequest("room")
    @POST("/webcast/room/live_room_id/")
    Observable<C941030aUE<LiveRoomIDData>> getLiveRoomId(@Field("user_id") String str, @Field(Scene.SCENE_SERVICE) String str2, @Field("use_String_result") boolean z);

    @GET("/hotsoon/room/follow/ids/")
    Call<C288400BBz<Long>> getLivingRoomIds();

    @FormUrlEncoded
    @POST("/webcast/room/mget_info/")
    Observable<C941030aUE<Map<String, IRoom>>> getMultipleRoomInfo(@Field("room_ids") String str);

    @GET("/webcast/room/info_by_scene/")
    Observable<C941030aUE<Room>> getRoomInfoByScene(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/room/info/")
    Call<C941030aUE<Room>> getRoomStats(@Query("is_anchor") boolean z, @Query("room_id") long j, @Query("pack_level") int i);

    @GET("/webcast/room/info/")
    Call<C941030aUE<Room>> getRoomStats(@Query("is_anchor") boolean z, @Query("room_id") long j, @Query("pack_level") int i, @Query("from_type") int i2);

    @UplinkService(10002)
    @GET
    Observable<C1430760nE7<CurrentRankListResponse, UserRankExtra>> getUserRankContent(@Url String str, @QueryMap HashMap<String, String> map);

    @PbRequest("rank_list")
    @GET("/webcast/ranklist/room/{room_id}/contributor/")
    Observable<C1430760nE7<CurrentRankListResponse, UserRankExtra>> getUserRankContentPb(@Path("room_id") long j, @QueryMap HashMap<String, String> map);

    @FormUrlEncoded
    @PbRequest("report")
    @POST("/webcast/user/report/commit/")
    Observable<C941030aUE<ReportCommitData>> postReportReasons(@Field("target_room_id") long j, @Field("target_anchor_id") long j2, @Field(MiPushCommandMessage.KEY_REASON) long j3, @Field("report_record_extra") String str);

    @PbRequest("room")
    @GET("/webcast/room/backrecord/anchor/")
    Observable<C941030aUE<C0AN7>> queryAnchorBacktrack(@Query("room_id") long j, @Query("record_seconds") long j2);

    @FormUrlEncoded
    @PbRequest("popular")
    @POST("/webcast/anchor/popular/cards/")
    Observable<C1430760nE7<PopularCardResponse, Extra>> queryPopularCardInfo(@Field("room_id") long j, @Field("user_id") long j2, @Field("offset") long j3, @Field("count") long j4);

    @PbRequest("popular")
    @GET("/webcast/anchor/popular/status/")
    Observable<C1430760nE7<C0AL1, Extra>> queryPopularCardStatus(@Query("city_code") String str);

    @GET("/webcast/room/background_img/delete/")
    Observable<C941030aUE<Void>> removeRoomBackgroundImg(@Query("room_id") long j, @Query("user_id") long j2);

    @FormUrlEncoded
    @POST("/webcast/room/stream_control/")
    Observable<C941030aUE<C1531405sL>> requestStreamControl(@Field("room_id") Long l, @Field("stream_id") Long l2, @Field("callback_params") String str);

    @GET("/webcast/linkmic_audience/fast_match/")
    Single<C941030aUE<FastMatchData>> roomFastMatch(@Query("match_scene") int i);

    @FormUrlEncoded
    @POST("/webcast/room/decoration/audit_text/")
    Observable<C941030aUE<DecorationTextAuditResult>> sendDecorationText(@FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/decoration/v2/audit_text")
    Observable<C12M5<DecorationTextAuditResult>> sendDecorationTextV2(@Field("room_id") long j, @Field("deco_text") String str, @Field("deco_id") long j2, @Field("audit_version") long j3);

    @FormUrlEncoded
    @POST("/webcast/room/share/")
    Observable<C941030aUE<ShareReportResult>> sendShare(@Field("room_id") long j, @FieldMap HashMap<String, String> map);

    @UplinkService(10003)
    @POST("/webcast/im/send_sync_stream_info/")
    Observable<C941030aUE<SyncStreamResponseData>> sendSyncStreamInfoRequest(@Body SyncStreamInfoReqBean syncStreamInfoReqBean);

    @FormUrlEncoded
    @POST("/webcast/room/decoration/set/")
    Observable<C941030aUE<Object>> setDecoration(@Field("room_id") long j, @FieldMap HashMap<String, String> map);

    @FormUrlEncoded
    @POST("/webcast/room/decoration/v2/set/")
    Observable<C12M5<C2532809pT>> setDecorationV2(@Field("room_id") long j, @Field("decoration_text") String str, @Field("decoration_image") String str2, @Field("set_version") long j2);

    @GET("/webcast/room/auditing/apply/")
    Observable<C12M5<Object>> unblockRoom(@Query("room_id") long j);

    @GET("/webcast/review/auditing/limit/")
    Observable<C12M5<Object>> unblockTimeLimit(@Query("room_id") long j, @Query("limit_notice_key") String str);

    @GET("/webcast/anchor/memorial/memorial_reported/")
    Observable<C941030aUE<Void>> updateAnchorMemorial(@Query("anchor_id") String str);

    @FormUrlEncoded
    @POST("/webcast/audience_gift/anchor_auth_update/")
    Observable<C941030aUE<C2569209vL>> updateAudienceAuthSwitch(@Field("room_id") long j, @Field("anchor_id") String str, @Field("auth_switch") long j2);

    @FormUrlEncoded
    @POST("/webcast/room/update/auto_cover")
    Observable<C1430760nE7<Void, Extra>> updateAutoCoverStatus(@Field("room_id") long j, @Field("auto_cover") long j2);

    @FormUrlEncoded
    @POST("/webcast/room/auth/")
    Observable<C941030aUE<Object>> updateBanUserCardStatus(@Field("anchor_id") String str, @Field("room_id") long j, @Field("is_show_user_card") boolean z);

    @GET("/hotsoon/room/{room_id}/_update_status/")
    Observable<C941030aUE<Void>> updateRoomStatus(@Path("room_id") long j, @QueryMap Map<String, String> map);
}
