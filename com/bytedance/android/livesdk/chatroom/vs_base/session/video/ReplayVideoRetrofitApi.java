package com.bytedance.android.livesdk.chatroom.vs_base.session.video;

import X.C072G;
import X.C07J0;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface ReplayVideoRetrofitApi {
    @FormUrlEncoded
    @POST("/webcast/show/episode/enter/")
    Observable<ExtraResponse<C072G, C07J0>> enterEpisode(@Field("episode_id") long j, @Field("is_login") long j2, @Field("enter_source") String str, @Field("enter_type") String str2, @Field("live_reason") String str3, @Field("enter_source_extra") String str4, @Field("is_preview") long j3, @Field("video_id") String str5, @Field("ignore_more") long j4);
}
