package com.bytedance.android.live.broadcast.api;

import X.C1448430ngc;
import X.C1448450nge;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface LiveSubBroadcastApi {
    @POST("/webcast/camera_director/device/connect/")
    Observable<C941030aUE<C1448450nge>> confirmConnect();

    @GET("/webcast/camera_director/device/handshake_info/")
    Observable<C941030aUE<C1448430ngc>> handshakeInfo();
}
