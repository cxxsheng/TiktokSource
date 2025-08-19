package com.bytedance.android.live.liveinteract.awemeplay.api;

import X.C0C4I;
import X.C311970C4q;
import X.C311980C4r;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.scene.Scene;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface LiveVideoCommentApi {
    @GET("/webcast/room/video_list/")
    Observable<C941030aUE<C311970C4q>> videoList(@Query("type") int i, @Query("max_cursor") Long l, @Query("min_cursor") Long l2, @Query("count") int i2, @Query("teenager_mode") boolean z, @Query(Scene.SCENE_SERVICE) String str);

    @FormUrlEncoded
    @POST("/webcast/room/video_share/")
    Observable<C941030aUE<C311980C4r>> videoShare(@Field("room_id") long j, @Field("item_id") long j2, @Field("item_type") long j3, @Field("type") int i);

    @GET("/webcast/room/video_tab/")
    Observable<C941030aUE<C0C4I>> videoTab(@Query("room_id") long j);
}
