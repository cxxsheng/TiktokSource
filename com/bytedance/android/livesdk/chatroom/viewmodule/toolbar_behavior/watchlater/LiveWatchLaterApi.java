package com.bytedance.android.livesdk.chatroom.viewmodule.toolbar_behavior.watchlater;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface LiveWatchLaterApi {
    @GET("/webcast/distribution/add_watch_later/")
    Observable<AddWatchLaterResponse> addWatchLater(@Query("room_id") long j, @Query("req_from") String str);

    @GET("/webcast/distribution/cancel_watch_later/")
    Observable<CancelWatchLaterResponse> cancelWatchLater(@Query("room_id") long j, @Query("req_from") String str);
}
