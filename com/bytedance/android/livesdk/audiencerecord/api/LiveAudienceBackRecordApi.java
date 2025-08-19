package com.bytedance.android.livesdk.audiencerecord.api;

import X.C1HOJ;
import X.C941030aUE;
import com.bytedance.retrofit2.Call;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.Url;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface LiveAudienceBackRecordApi {
    @GET("/webcast/room/backrecord/audience/")
    Observable<C941030aUE<C1HOJ>> queryAudienceBacktrack(@Query("room_id") long j, @Query("record_seconds") long j2, @Query("delayed_seconds") long j3, @Query("end_time") long j4);

    @GET
    Call<String> queryM3U8(@Url String str);

    @GET("/webcast/show/backrecord/audience/")
    Observable<C941030aUE<C1HOJ>> queryVideoAudienceBacktrack(@Query("episode_id") long j, @Query("record_seconds") long j2, @Query("delayed_seconds") long j3, @Query("end_time") long j4);
}
