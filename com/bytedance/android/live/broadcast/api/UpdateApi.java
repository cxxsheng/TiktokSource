package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import X.C945150aas;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.mime.TypedOutput;
import io.reactivex.Observable;

/* loaded from: classes8.dex */
public interface UpdateApi {
    @POST("/webcast/room/video/capture/")
    Observable<C941030aUE<Object>> updateCaptureVideo(@Query("video_type") String str, @Query("file_type") String str2, @Query("data_size") long j, @Query("pixel_x") int i, @Query("pixel_y") int i2, @Body TypedOutput typedOutput);

    @POST("/webcast/review/upload_origin_screen/")
    Observable<C941030aUE<C945150aas>> uploadOriginScreen(@Body TypedOutput typedOutput, @Query("room_id") long j, @Query("video_id") String str);
}
