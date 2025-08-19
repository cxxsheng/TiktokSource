package com.bytedance.android.live.broadcast.toolbar;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface PreviewToolbarApi {
    @GET("/webcast/room/update_create_info/")
    Observable<AbstractC19783912Ly> updateCreateInfoRequest(@Query("component_name") String str, @Query("option_value") long j);

    @GET("/webcast/room/update_create_info/")
    Observable<AbstractC19783912Ly> updateCreateInfoRequest(@Query("component_name") String str, @Query("switch_value") boolean z);
}
