package com.bytedance.android.livesdk.chatroom.gamestickerv2;

import X.C18QO;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface GameRoomStickerApi {
    @POST("/webcast/game/feed/sticker/")
    Observable<Object> getGameRoomSticker(@Query("room_id") String str, @Query("sticker_type") int i, @Query(Scene.SCENE_SERVICE) int i2);

    @POST("/webcast/game/feed/sticker_new/")
    Observable<C18QO> getGameRoomSticker(@Query("room_id") String str, @Query("record") String str2, @Query(Scene.SCENE_SERVICE) int i);
}
