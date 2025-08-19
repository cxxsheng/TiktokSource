package com.bytedance.android.livesdk.chatroom.room.roomtag;

import X.C361601Lv;
import X.C361701Lw;
import X.C941030aUE;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RoomTagRequest {
    @POST("/webcast/room/v3/tags/")
    Observable<C941030aUE<C361701Lw>> fetchRoomTag(@Query("room_id") long j, @Query("room_ids") String str);

    @POST("/webcast/room/v4/tags/")
    Observable<C941030aUE<C361601Lv>> fetchRoomTagV4(@Query("room_ids") String str);
}
