package com.bytedance.android.live.broadcast;

import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface BroadcastCastApi {
    @GET("/webcast/room/cast_screen/anchor/")
    Observable<C941030aUE<Object>> switchCastStatus(@Query("room_id") long j, @Query("status") long j2, @Query("biz_type") long j3, @Query("biz_value") String str);
}
