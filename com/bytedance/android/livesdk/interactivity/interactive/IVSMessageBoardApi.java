package com.bytedance.android.livesdk.interactivity.interactive;

import X.C1607840rpj;
import X.C1943507cc;
import X.C395001Yr;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface IVSMessageBoardApi {
    @GET("/webcast/activity/vs/interactive/create_comment/")
    Observable<C941030aUE<C1943507cc>> createComment(@Query("episode_id") long j, @Query("data") String str);

    @GET("/webcast/activity/vs/interactive/thumbup/")
    Observable<C941030aUE<VSMessageBoardCommentLikeResponseData>> getCommentLikeList(@Query("episode_id") long j, @Query("data") String str);

    @GET("/webcast/activity/vs/interactive/dress/")
    Observable<C941030aUE<C1607840rpj>> getInteractDressInfo(@Query("episode_id") long j, @Query("uid") long j2, @Query("room_id") long j3, @Query("paid_info") String str);

    @GET("/webcast/activity/vs/interactive/selfcomment/")
    Observable<C941030aUE<C395001Yr>> getSelfComment(@Query("room_id") long j, @Query("episode_id") long j2, @Query("anchor_uid") String str);
}
