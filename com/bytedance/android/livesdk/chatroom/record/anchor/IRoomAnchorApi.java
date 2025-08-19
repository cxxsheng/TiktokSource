package com.bytedance.android.livesdk.chatroom.record.anchor;

import X.C1430760nE7;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdkapi.depend.model.broadcast.RoomClipStickerData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface IRoomAnchorApi {
    @GET("/webcast/anchor/growth/invite/get_room_clip_sticker")
    Observable<C1430760nE7<RoomClipStickerData, Extra>> getWebcastRoomClipSticker(@Query("room_id") long j, @Query("start_time_ts") long j2, @Query("end_time_ts") long j3, @Query("source") String str);
}
