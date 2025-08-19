package com.bytedance.android.livesdk.castscreen.model;

import X.C941030aUE;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Single;

/* loaded from: classes34.dex */
public interface CastInfoApi {
    @GET("/webcast/room/info_by_scene/")
    Single<C941030aUE<Room>> queryCastInfo(@Query("room_id") long j, @Query(Scene.SCENE_SERVICE) String str);

    @GET("/webcast/room/screencast/setting/")
    Single<C941030aUE<Object>> queryCastUIConfig(@Query("room_id") long j, @Query("live_room_mode") long j2, @Query("sec_anchor_id") String str, @Query("episode_summary") String str2, @Query("support_barrage") boolean z);
}
