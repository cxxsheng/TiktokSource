package com.bytedance.android.live.broadcast.bgbroadcast.game.accessibility;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface UploadApi {
    @FormUrlEncoded
    @POST("/webcast/game/tag/report_fore_app/")
    Observable<AbstractC19783912Ly> foreAppUpload(@Field("room_id") long j, @Field("fore_app_list_json") String str);
}
