package com.bytedance.android.live.effect.sticker.api;

import X.C09VU;
import X.C12M5;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface AnchorEffectApi {
    @GET("/webcast/room/multi_anchor_effect/list/")
    Observable<C12M5<C09VU>> getMultiAnchorEffect(@Query("room_id") long j);

    @GET("/webcast/room/multi_anchor_effect/update/")
    Observable<C12M5<C09VU>> updateMultiAnchorEffect(@Query("room_id") long j, @Query("effect_id") String str, @Query("status") int i);
}
