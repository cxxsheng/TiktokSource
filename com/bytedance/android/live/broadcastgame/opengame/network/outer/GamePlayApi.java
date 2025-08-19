package com.bytedance.android.live.broadcastgame.opengame.network.outer;

import X.C12M5;
import com.bytedance.android.live.broadcastgame.opengame.network.model.CancelCollectResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.model.CollectResponse;
import com.bytedance.android.live.broadcastgame.opengame.network.model.QueryUserStatusResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface GamePlayApi {
    @GET("/webcast/gameplay/applet/collection/remove/")
    Observable<C12M5<CancelCollectResponse>> cancelCollectGame(@Query(Constants.APP_ID) String str, @Query("game_id") Long l);

    @GET("/webcast/gameplay/applet/collection/add/")
    Observable<C12M5<CollectResponse>> collectGame(@Query(Constants.APP_ID) String str, @Query("game_id") Long l);

    @GET("/webcast/gameplay/applet/user/info/")
    Observable<C12M5<QueryUserStatusResponse.Data>> fetchCollectStatus(@Query(Constants.APP_ID) String str, @Query("game_id") Long l);
}
