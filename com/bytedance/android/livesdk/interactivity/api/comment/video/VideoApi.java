package com.bytedance.android.livesdk.interactivity.api.comment.video;

import X.C632902Se;
import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.api.comment.data.VideoCommentShareResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import io.reactivex.Single;

/* loaded from: classes27.dex */
public interface VideoApi {
    @FormUrlEncoded
    @POST("/webcast/room/video_share/")
    Observable<C941030aUE<VideoCommentShareResponse>> videoPinShare(@Field("room_id") long j, @Field("item_id") long j2, @Field("item_type") long j3, @Field("type") int i);

    @GET("/webcast/room/video_search/")
    Single<C941030aUE<C632902Se>> videoSearch(@Query("search_scene") String str, @Query("search_source") String str2, @Query("keyword") String str3, @Query("offset") long j, @Query("count") int i, @Query("search_id") String str4);
}
