package com.bytedance.android.livesdk.chatroom.api;

import X.C1480460oWH;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface DecorationApi {
    @GET("/webcast/room/decoration/")
    Observable<C941030aUE<C1480460oWH>> getRoomDecorationList(@Query("room_id") long j);

    @GET("/webcast/room/decoration/v2/list/")
    Observable<C941030aUE<C1480460oWH>> getRoomDecorationListV2(@Query("roomID") long j);
}
