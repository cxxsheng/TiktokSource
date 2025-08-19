package com.bytedance.android.gamecp.live_impl.card;

import X.AbstractC19782212Lh;
import X.C19701911vy;
import X.C19759412Cn;
import X.C2501309kO;
import X.C2529209ot;
import com.bytedance.android.gamecp.base.network.annotation.PbRequest;
import com.bytedance.android.gamecp.common.model.GetGameIntroduceCardResponse;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardResponse;
import com.bytedance.android.gamecp.host_api.model.introducecard.ReserveStatusRsp;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes35.dex */
public interface GamePromoteServiceApi {
    @GET("/webcast/gamecp/introduce_card/")
    Observable<C19759412Cn<C19701911vy>> fetchIntroduceCardNew(@Query("room_id") String str, @Query("anchor_id") String str2, @Query("game_id") String str3, @Query("dispatch_retry") long j, @Query("enter_from") String str4, @Query("has_installed_pkg") int i, @Query("introduce_req_count") int i2, @Query("introduce_card_type") Long l);

    @GET("/webcast/gamecp/user/reserve/status/")
    Observable<AbstractC19782212Lh<ReserveStatusRsp>> getGameReserveStatus(@Query("game_id") String str);

    @PbRequest("room")
    @GET("/webcast/gamecp/game/introduce_card/")
    Observable<C19759412Cn<GetGameIntroduceCardResponse>> getIntroduceCardById(@Query("room_id") String str, @Query("game_id") String str2, @Query("anchor_id") String str3, @Query("introduce_card_type") Long l);

    @PbRequest("room")
    @GET("/webcast/gamecp/promotion/games/")
    Observable<C19759412Cn<C2529209ot>> getPromoteStatus();

    @FormUrlEncoded
    @PbRequest("room")
    @POST("/webcast/gamecp/user/enter_introduce/")
    Observable<C19759412Cn<GameIntroduceCardResponse>> introduceCard(@Field("room_id") String str, @Field("anchor_id") String str2, @Field("introduce_card_type") Long l);

    @FormUrlEncoded
    @PbRequest("room")
    @POST("/webcast/gamecp/anchor/set_room_status/")
    Observable<C19759412Cn<Object>> setRoomStatus(@Field("room_id") String str, @Field("set_type") String str2);

    @FormUrlEncoded
    @POST("/webcast/gamecp/anchor/action/upload/")
    Observable<AbstractC19782212Lh<C2501309kO>> uploadAnchorClickEvent(@Field("action_type") int i);

    @FormUrlEncoded
    @POST("/webcast/gamecp/api/get_user_room_meta/")
    Observable<AbstractC19782212Lh<GetUserMetaDataResponse>> userMetaData(@Field("room_id") String str, @Field("user_id") String str2, @Field("ad_plan_id") String str3);
}
