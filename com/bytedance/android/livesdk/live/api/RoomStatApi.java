package com.bytedance.android.livesdk.live.api;

import X.C276210AlM;
import X.C288400BBz;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RoomStatApi {
    @FormUrlEncoded
    @POST("/webcast/room/check_alive/")
    Observable<C288400BBz<C276210AlM>> checkRoom(@Header("x-tt-request-tag") String str, @Field("room_ids") String str2);
}
