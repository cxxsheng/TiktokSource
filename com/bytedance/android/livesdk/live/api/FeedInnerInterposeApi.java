package com.bytedance.android.livesdk.live.api;

import X.C288390BBy;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.livesdkapi.depend.model.live.FeedInterposeData;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface FeedInnerInterposeApi {
    @GET("/webcast/room/interpose/")
    Observable<C288390BBy<FeedInterposeData, Extra>> feedInnerInterpose(@Query("need_map") long j, @Query("source_key") String str, @Query("is_draw") long j2, @Query("action_type") String str2, @Query("similar_room_id") long j3, @Query("max_time") long j4, @Query("draw_room_id") long j5, @Query("draw_room_owner_id") String str3, @Query("enter_source") String str4, @Query("is_pad") boolean z, @Query("is_landscape") boolean z2);
}
