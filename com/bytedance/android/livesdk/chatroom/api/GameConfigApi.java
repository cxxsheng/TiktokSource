package com.bytedance.android.livesdk.chatroom.api;

import X.C12M5;
import X.C2478509gi;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface GameConfigApi {
    @POST("/webcast/game/resource/config/")
    Observable<C12M5<C2478509gi>> fetchGameConfigExtra(@Query("room_id") long j, @Query("game_id") long j2, @Query("play_kind") int i);
}
