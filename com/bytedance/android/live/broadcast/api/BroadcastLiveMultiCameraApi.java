package com.bytedance.android.live.broadcast.api;

import X.AbstractC19783912Ly;
import X.C0BVQ;
import X.C1454460nqL;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface BroadcastLiveMultiCameraApi {
    @FormUrlEncoded
    @POST("/webcast/camera_director/device/ping/")
    Observable<C941030aUE<C1454460nqL>> devicePing(@Field("room_id") Long l);

    @GET("/webcast/camera_director/device_view/list/")
    Observable<C941030aUE<C0BVQ>> getDeviceViewList(@Query("room_id") Long l, @Query("only_search_device") boolean z);

    @FormUrlEncoded
    @POST("/webcast/camera_director/device/handshake/")
    Observable<AbstractC19783912Ly> handShake(@Field("sub_device_id") Long l, @Field("room_id") Long l2);
}
