package com.bytedance.android.live.broadcast.api;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdkapi.depend.model.live.AnchorGamePromoteStatus;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface AnchorGamePromoteStatusApi {
    @GET("/webcast/gamecp/promote/ack_bubble_message/")
    Observable<AbstractC19783912Ly> ackBubbleMessage(@Query("msg_id") Long l, @Query(Scene.SCENE_SERVICE) Long l2);

    @PbRequest("preview")
    @GET("/webcast/gamecp/promotion/games/")
    Observable<C12M5<AnchorGamePromoteStatus>> getGamePromoteStatus();

    @GET("/webcast/gamecp/anchor/promotion_games/")
    Observable<C12M5<AnchorPromotionGamesData>> getPromoteGameList(@Query("category") Long l);

    @FormUrlEncoded
    @PbRequest("preview")
    @POST("/webcast/gamecp/page/set_status/")
    Observable<C941030aUE<Object>> setGamePromoteStatus(@Field("set_type") String str);

    @GET("/webcast/gamecp/anchor/multi_stop_promotion/")
    Observable<C12M5<Object>> stopGamePromotion(@Query("game_ids") String str);
}
