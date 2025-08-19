package com.bytedance.android.livesdk.chatroom.api;

import X.C1430760nE7;
import X.C941030aUE;
import com.bytedance.android.live.base.model.feed.FeedExtra;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Path;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface FansClubApi {
    @FormUrlEncoded
    @POST("/live/fansclub/auto_renewal/{anchor_id}/edit/")
    Observable<C941030aUE<Object>> editAutoLight(@Path("anchor_id") long j, @Field("open") int i);

    @GET("/live/fansclub/auto_renewal/list/")
    Observable<C1430760nE7<Object, FeedExtra>> getAutoLightList(@Query("offset") int i, @Query("count") int i2);

    @FormUrlEncoded
    @POST("/live/fansclub/prefer/set/")
    Observable<C941030aUE<Object>> setPreferFansClub(@Field("anchor_id") String str);
}
