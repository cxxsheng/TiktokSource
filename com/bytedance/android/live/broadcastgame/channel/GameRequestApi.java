package com.bytedance.android.live.broadcastgame.channel;

import X.C12M5;
import X.C1475870oOs;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.xiaomi.mipush.sdk.MiPushMessage;
import io.reactivex.Observable;

/* loaded from: classes23.dex */
public interface GameRequestApi {
    @POST("/webcast/game/effect/data/")
    Observable<C12M5<C1475870oOs>> requestServer(@Query("room_id") long j, @Query("game_id") long j2, @Query("anchor_id") String str, @Query("name") String str2, @Query(MiPushMessage.KEY_EXTRA) String str3);
}
