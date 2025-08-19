package com.bytedance.android.live.broadcast.api;

import X.C941030aUE;
import X.C967580bB3;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes39.dex */
public interface BroadcastStarGraphApi {
    @GET("/webcast/game/commerce/star_status/")
    Observable<C941030aUE<C967580bB3>> getAnchorStarStatusRequest(@Query("anchor_id") String str, @Query("live_room_mode") long j);

    @FormUrlEncoded
    @POST("/webcast/game/commerce/star_open/")
    Observable<C941030aUE<Object>> setAnchorStarOpenRequest(@Field("anchor_id") String str, @Field("set_type") int i, @Field("star_status") int i2, @Field("star_tasks") List<String> list, @Field("live_room_mode") long j);
}
