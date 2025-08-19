package com.bytedance.android.livesdk.chatroom.api;

import X.C0AKG;
import X.C941030aUE;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface ShortTouchRetrofitApi {
    @PbRequest("room")
    @GET("/webcast/room/short_touch/")
    Observable<C941030aUE<C0AKG>> queryShortTouchInfo(@Query("room_id") long j, @Query("enter_source") String str, @Query("enter_schema_params") String str2, @Query("action_source") int i);
}
