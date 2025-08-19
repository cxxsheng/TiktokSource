package com.bytedance.android.livesdk.chatroom.wgamex;

import X.C12M5;
import X.C2478009gd;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface WGameCommonRetrofitApi {
    @FormUrlEncoded
    @PbRequest("live_game")
    @POST("/webcast/game/permission/authorize/")
    Observable<C941030aUE> authorize(@Field("auth_kind") int i, @Field("game_id") long j);

    @FormUrlEncoded
    @PbRequest("live_game")
    @POST("/webcast/game/permission/check/")
    Observable<C941030aUE<CheckPermissionResponse>> checkPermission(@Field("game_id") long j, @Field("auth_kind") int i);

    @FormUrlEncoded
    @PbRequest("live_game")
    @POST("/webcast/game/resource/config/")
    Observable<C12M5<C2478009gd>> fetchConfigExtra(@Field("room_id") long j, @Field("game_id") long j2, @Field("play_kind") long j3);
}
