package com.bytedance.android.livesdk.chatroom.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes.dex */
public interface RoomSwitchApi {
    @GET("/webcast/room/switch/update/")
    Observable<C941030aUE<Object>> updateSwitch(@Query("room_id") long j, @Query("switch_type") long j2, @Query("switch_value") boolean z);
}
