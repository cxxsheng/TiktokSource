package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import com.bytedance.android.live.broadcast.model.ShowFastMatchEntryResult;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface AnchorFastMatchEntryApi {
    @GET("/webcast/linkmic_audience/show_fast_match_entry/")
    Observable<C12M5<ShowFastMatchEntryResult>> checkAnchorFastMatch(@Query("room_id") long j);
}
