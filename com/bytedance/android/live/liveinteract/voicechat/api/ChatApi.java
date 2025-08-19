package com.bytedance.android.live.liveinteract.voicechat.api;

import X.C12M5;
import com.bytedance.android.live.liveinteract.chatroom.chatroom.model.FastMatchV2Response;
import com.bytedance.android.live.network.annotation.PbRequest;
import com.bytedance.android.livesdk.chatroom.model.IFastMatchData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Single;

/* loaded from: classes51.dex */
public interface ChatApi {
    @PbRequest("linkmic_audience")
    @GET("/webcast/linkmic_audience/fast_match/")
    Single<C12M5<IFastMatchData>> fastMatch(@Query("room_id") long j, @Query("anchor_id") long j2, @Query("anchor_open_id") String str, @Query("is_manual") boolean z, @Query("re_match") boolean z2, @Query("match_type") int i);

    @GET("/webcast/linkmic_audience/fast_match_v2/")
    Single<C12M5<FastMatchV2Response>> fastMatchV2(@Query("room_id") long j, @Query("is_manual") boolean z, @Query("re_match") boolean z2, @Query("match_type") int i);
}
