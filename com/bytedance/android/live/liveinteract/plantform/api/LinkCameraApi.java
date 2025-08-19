package com.bytedance.android.live.liveinteract.plantform.api;

import X.C12M5;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeApplyResponse;
import com.bytedance.android.livesdk.chatroom.model.interact.UpdateLinkTypeReplyResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes52.dex */
public interface LinkCameraApi {
    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_link_type/apply/")
    Single<C12M5<UpdateLinkTypeApplyResponse>> updateLinkTypeApply(@Query("room_id") long j, @Query("to_user_id") long j2, @Query("to_user_open_id") String str, @Query("link_type") int i, @Query("is_chorus") boolean z, @Query("request_source") String str2);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_link_type/apply/")
    Single<C12M5<UpdateLinkTypeApplyResponse>> updateLinkTypeApply(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2, @Query("link_type") int i, @Query("is_chorus") boolean z);

    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/update_link_type/reply/")
    Single<C12M5<UpdateLinkTypeReplyResponse>> updateLinkTypeReply(@Query("room_id") long j, @Query("to_user_id") String str, @Query("to_user_open_id") String str2, @Query("reply_type") int i);
}
