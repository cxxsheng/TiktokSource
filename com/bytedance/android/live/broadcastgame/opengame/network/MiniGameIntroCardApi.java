package com.bytedance.android.live.broadcastgame.opengame.network;

import X.AbstractC19783912Ly;
import X.C12M5;
import X.C2431809Yb;
import com.bytedance.android.live.broadcastgame.opengame.network.model.GetGameCardInfoResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface MiniGameIntroCardApi {
    @GET("/webcast/stamp/game_card_info/")
    Observable<C12M5<GetGameCardInfoResponse>> getIntroCardInfo(@Query("room_id") long j);

    @GET("/webcast/stamp/game_card_status/")
    Observable<C12M5<C2431809Yb>> getMiniGameIntroCardStatus(@Query(Constants.APP_ID) String str, @Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/stamp/game_card_status_update/")
    Observable<AbstractC19783912Ly> updateGameCardStatus(@Field(Constants.APP_ID) String str, @Field("room_id") long j, @Field("display_status") int i);
}
