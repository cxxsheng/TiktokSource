package com.bytedance.android.live.liveinteract.multicamera.api;

import X.C0A23;
import X.C12M5;
import com.bytedance.android.livesdk.chatroom.model.multicamera.ICreateCameraInfoResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface MultiCameraApi {
    @FormUrlEncoded
    @POST("/webcast/room/camera/create/")
    Single<C12M5<ICreateCameraInfoResponse>> createCameraInfo(@Field("room_id") Long l, @Field("camera") C0A23 c0a23, @Field("biz_scene") Integer num);

    @FormUrlEncoded
    @POST("/webcast/room/camera/update_status/")
    Single<C12M5<ICreateCameraInfoResponse>> updateCameraInfo(@Field("room_id") Long l, @Field("camera_id") Long l2, @Field("camera_status") int i, @Field("biz_scene") Integer num);
}
