package com.bytedance.android.live.broadcast.api;

import X.C1449230nhu;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface CheckRoomApi {
    @GET("/webcast/room/continue/")
    Observable<C1449230nhu<Room>> checkRoomState(@Query("resolution_key") String str);
}
