package com.bytedance.android.live.revenuelink.network;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface LinkCrossRoomCoreApi {
    @GET("/webcast/linkmic/finish/")
    Observable<AbstractC19783912Ly> finishV3(@Query("channel_id") long j, @Query("is_to_audience") int i, @Query(Scene.SCENE_SERVICE) int i2, @Query("request_source") String str, @Query("room_id") String str2);
}
