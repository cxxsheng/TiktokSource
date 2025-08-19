package com.bytedance.android.live.effect.api;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface PixelLoopStickerApi {
    @GET("/webcast/room/props/bg/")
    Observable<C941030aUE<Object>> getPictures();

    @POST("/webcast/room/props/bg_upload/")
    Observable<C941030aUE<Object>> uploadPicture(@Body TypedOutput typedOutput, @Query("room_id") long j);
}
