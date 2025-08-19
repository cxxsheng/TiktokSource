package com.bytedance.android.livesdk.linkvideo;

import X.C407580Frl;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface LinkVideoApi {
    @GET("/webcast/room/video_list/")
    Observable<C941030aUE<C407580Frl>> videoList(@Query("type") int i, @Query("max_cursor") Long l, @Query("min_cursor") Long l2, @Query("count") int i2, @Query("teenager_mode") boolean z, @Query(Scene.SCENE_SERVICE) String str);
}
