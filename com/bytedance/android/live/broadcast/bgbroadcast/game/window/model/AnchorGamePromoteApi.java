package com.bytedance.android.live.broadcast.bgbroadcast.game.window.model;

import X.C12M5;
import X.C2502909ke;
import X.C2503109kg;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AnchorGamePromoteApi {
    @GET("/webcast/gamecp/anchor/promotion_games/")
    Observable<C12M5<AnchorPromotionGamesData>> getPromoteGameList(@Query("room_id") String str, @Query(Scene.SCENE_SERVICE) int i);

    @FormUrlEncoded
    @POST("/webcast/gamecp/anchor/start_promotion/")
    Observable<C12M5<Object>> startGamePromote(@Field("game_id") String str, @Field("room_id") String str2, @Field("enter_from") int i, @Field(Scene.SCENE_SERVICE) Long l, @Field("biz_mode") Long l2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/start_introduce/")
    Observable<C941030aUE<AnchorPromotionGamesData>> startPromoteIntroduce(@Query("room_id") String str, @Query("game_id") String str2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/start_prop_introduce/")
    Observable<C941030aUE<C2502909ke>> startPropIntroduce(@Query("prop_id") String str, @Query("prop_sku_id") Long l, @Query("game_id") String str2, @Query("room_id") Long l2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/reserve/start_introduce/")
    Observable<C941030aUE<AnchorPromotionGamesData>> startReservePromoteIntroduce(@Query("room_id") String str, @Query("game_id") String str2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/start_introduce/v2")
    Observable<C941030aUE<AnchorPromotionGamesData>> startTeamApplyIntroduce(@Query("room_id") String str, @Query("game_id") String str2, @Query("introduce_type") Integer num, @Query("biz_data") String str3);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/stop_introduce/")
    Observable<C941030aUE<AnchorPromotionGamesData>> stopPromoteIntroduce(@Query("room_id") String str, @Query("game_id") String str2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/stop_prop_introduce/")
    Observable<C941030aUE<C2503109kg>> stopPropIntroduce(@Query("prop_id") String str, @Query("prop_sku_id") Long l, @Query("game_id") String str2, @Query("room_id") Long l2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/reserve/stop_introduce/")
    Observable<C941030aUE<AnchorPromotionGamesData>> stopReservePromoteIntroduce(@Query("room_id") String str, @Query("game_id") String str2);

    @PbRequest("room")
    @GET("/webcast/gamecp/anchor/stop_introduce/v2")
    Observable<C941030aUE<AnchorPromotionGamesData>> stopTeamPlayIntroduce(@Query("room_id") String str, @Query("game_id") String str2, @Query("introduce_type") Integer num, @Query("biz_data") String str3);
}
