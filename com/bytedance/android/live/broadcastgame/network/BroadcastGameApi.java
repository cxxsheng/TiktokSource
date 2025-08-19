package com.bytedance.android.live.broadcastgame.network;

import X.C0C6T;
import X.C12M5;
import X.C2441309ai;
import X.C2478709gk;
import X.C2501709kS;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Multipart;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Part;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes25.dex */
public interface BroadcastGameApi {
    @PbRequest("live_game")
    @POST("/webcast/game/resource/config/")
    Observable<C12M5<C2478709gk>> getGameFeedbackTagList(@Query("game_id") long j, @Query("room_id") long j2, @Query("play_kind") int i);

    @POST("/webcast/game/status/start/")
    Observable<C12M5<C2441309ai>> notifyServerGameStart(@Query("game_id") long j, @Query("room_id") long j2, @Query("open_type") String str, @Query("game_token") long j3);

    @POST("/webcast/game/status/stop/")
    Observable<C12M5<C2501709kS>> notifyServerGameStop(@Query("game_id") long j, @Query("room_id") long j2, @Query("play_id") long j3, @Query("game_data") String str, @Query("is_cut_short") boolean z, @Query("stop_reason") int i, @Query("game_token") long j4);

    @Multipart
    @POST("https://i.snssdk.com/feedback/2/post_message/")
    Observable<C0C6T> postGameFeedback(@Part(MiPushMessage.KEY_CONTENT) RequestBody requestBody);
}
