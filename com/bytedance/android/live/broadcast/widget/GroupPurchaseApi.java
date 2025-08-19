package com.bytedance.android.live.broadcast.widget;

import X.C1923407Yn;
import X.C428201en;
import X.C492001p5;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import java.util.List;

/* loaded from: classes25.dex */
public interface GroupPurchaseApi {
    @GET("/webcast/room/toolbar_permission")
    Observable<C941030aUE<List<C492001p5>>> checkShowPermission();

    @GET("https://aweme.snssdk.com/data/life/live/groupon_entry_link/")
    Observable<C1923407Yn> getGrouponEntry();

    @GET("https://aweme.snssdk.com/data/life/live/shelves/anchor/")
    Observable<C428201en> getSelectedCard(@Query("agg_card_id") int i, @Query("room_id") int i2, @Query("anchor_id") int i3, @Query("req_source") String str);
}
