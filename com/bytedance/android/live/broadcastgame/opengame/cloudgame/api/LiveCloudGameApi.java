package com.bytedance.android.live.broadcastgame.opengame.cloudgame.api;

import X.C12M5;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface LiveCloudGameApi {
    @FormUrlEncoded
    @POST("/aweme/cloudgaming/switch_scene/")
    Observable<C12M5<?>> switchSceneRequest(@Field("from_scene") long j, @Field("to_scene") long j2, @Field("applet_app_id") String str, @Field("game_id") String str2);
}
