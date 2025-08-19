package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import X.C1445510nbu;
import X.C1448410nga;
import X.C1463640o59;
import X.C288400BBz;
import X.C941030aUE;
import com.bytedance.android.live.broadcast.api.model.CategoryNode;
import com.bytedance.android.live.broadcast.api.model.Game;
import com.bytedance.android.live.broadcast.api.model.PreBlockInfoResponse;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.RoomTag;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

/* loaded from: classes25.dex */
public interface BroadcastRoomApi {
    @GET("/webcast/room/create_check/")
    Observable<String> checkPermission(@QueryMap Map<String, String> map);

    @GET("/webcast/gamelive/category/review/")
    Observable<C12M5<C1463640o59>> checkSensitiveWords(@Query("text") String str);

    @GET("/webcast/room/get_all_category/")
    Observable<C941030aUE<List<CategoryNode>>> getAllCategory(@Query("platform") int i);

    @GET("/webcast/room/pre_block_info/")
    Observable<C12M5<PreBlockInfoResponse>> getBlockInfo(@Query("quick_live_source") String str, @Query("quick_live_biz_params") String str2);

    @POST("/webcast/room/get_latest_room/")
    Observable<C941030aUE<Room>> getLatestRoom();

    @GET("/webcast/room/game_list/")
    Observable<C288400BBz<Game>> getLiveGameList(@Query("game_icon") int i);

    @GET("/webcast/room/get_obs_audit_status/")
    Observable<C941030aUE<C1445510nbu>> getObsAuditStatusInfo();

    @GET("/webcast/anchor/permission/status/")
    Observable<C941030aUE<C1448410nga>> getPCLivePermissionStatus(@Query("permission_name") String str, @Query("need_apply_detail") Boolean bool);

    @PbRequest("room")
    @GET("/webcast/room/create_info/")
    Observable<C941030aUE<RoomCreateInfo>> getPreviewRoomCreateInfo(@Query("platform") int i);

    @GET("/webcast/room/tag_list/")
    Observable<C288400BBz<RoomTag>> getRoomTags();

    @FormUrlEncoded
    @POST("/webcast/room/modify_category/")
    Observable<C941030aUE<CategoryNode>> modifyCategory(@Field("platform") long j, @Field("room_id") long j2, @Field("old_category_id") long j3, @Field("new_category_id") long j4);

    @FormUrlEncoded
    @POST("/webcast/room/reach_report")
    Observable<C12M5> sendReachReport(@Field(Scene.SCENE_SERVICE) String str, @Field("id") String str2, @Field("reach_data") String str3);

    @GET("/webcast/anchor/cover/neednotice/")
    Observable<C941030aUE<Object>> shouldShowCoverNotice();

    @FormUrlEncoded
    @POST("/webcast/room/certificate/skip/")
    Observable<C941030aUE> skipVerify(@Field("certificate_key") String str);

    @FormUrlEncoded
    @POST("/webcast/room/update_room_challenge/")
    Observable<C941030aUE<Object>> updateRoomHashTag(@Field("room_id") long j, @Field("old_challenge_id") long j2, @Field("new_challenge_id") long j3, @Field("new_challenge_name") String str);

    @FormUrlEncoded
    @POST("/webcast/room/verify_result/upload")
    Observable<C12M5> verifyResultUpload(@Field(Scene.SCENE_SERVICE) String str, @Field("verify_result") int i, @Field("failed_reason") String str2, @Field("unique_id") String str3);
}
