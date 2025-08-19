package com.bytedance.android.livesdk.dislike.preload.loader.watchlater;

import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface LongPanelControlApi {
    @GET("/webcast/preview/more_panel/")
    Observable<LongPanelResponse> requestLongPanelData(@Query("room_id") long j);
}
