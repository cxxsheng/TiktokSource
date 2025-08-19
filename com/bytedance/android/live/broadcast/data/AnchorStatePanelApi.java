package com.bytedance.android.live.broadcast.data;

import X.AbstractC19783912Ly;
import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface AnchorStatePanelApi {
    @POST("/webcast/room/realtime_suggest/click/")
    Observable<AbstractC19783912Ly> postClickStatusEntrance(@Query("room_id") long j, @Query("suggest_id") String str);

    @GET("/webcast/room/realtime_status_center/info/")
    Observable<C12M5<AnchorStatusData>> queryAnchorStatus(@Query("room_id") long j);
}
