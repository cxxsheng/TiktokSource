package com.bytedance.android.live.openplatform.impl.minigameaudience.api;

import X.AbstractC19783912Ly;
import X.C1469530oEe;
import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface MiniGameAudienceApi {
    @FormUrlEncoded
    @POST("/mgplatform/api/apps/live/entrance_info")
    Observable<C941030aUE<C1469530oEe>> getEntranceInfo(@Field("room_id") long j, @Field("client_extra") String str);

    @FormUrlEncoded
    @POST("/mgplatform/api/apps/live/live_sum")
    Observable<AbstractC19783912Ly> reportLiveSum(@Field("room_id") long j, @Field("live_sum_type") int i);
}
