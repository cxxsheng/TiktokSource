package com.bytedance.android.livesdk.interactivity.publicscreen.plugin.liteinteractonprocesser.api;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes34.dex */
public interface LiteInteractionApi {
    @GET("/webcast/interaction/light_interact/")
    Observable<AbstractC19783912Ly> queryLiteInteraction(@Query("room_id") long j, @Query("anchor_id") String str, @QueryMap Map<String, String> map);
}
