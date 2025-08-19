package com.bytedance.android.livesdk.interactivity.api.commentcontrol.api;

import X.C261880A7z;
import X.C941030aUE;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.model.GetCommentControlMessageResponse;
import com.bytedance.android.livesdk.interactivity.api.commentcontrol.model.UpdateCommentControlStatusResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes27.dex */
public interface CommentControlRetrofitApi {
    @GET("/webcast/interaction/get_comment_control_message/")
    Observable<C941030aUE<GetCommentControlMessageResponse>> getCommentControlMessageRequest(@Query("room_id") long j, @Query("comment_control_level") long j2);

    @GET("/webcast/interaction/get_comment_control_status/")
    Observable<C941030aUE<C261880A7z>> getCommentControlStatusRequest(@Query("room_id") long j);

    @FormUrlEncoded
    @POST("/webcast/interaction/update_comment_control_status/")
    Observable<C941030aUE<UpdateCommentControlStatusResponse>> updateCommentControlStatusRequest(@Field("room_id") long j, @Field("comment_control_level") long j2, @Field("status") long j3);
}
