package com.bytedance.android.live.broadcast.api;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface VisibilityRangeApi {
    @GET("/webcast/distribution/update_visibility_range/")
    Observable<AbstractC19783912Ly> updateVisibilityRange(@Query("room_id") long j, @Query("visibility_range") long j2);
}
