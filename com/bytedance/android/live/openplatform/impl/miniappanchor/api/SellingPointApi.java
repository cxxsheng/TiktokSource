package com.bytedance.android.live.openplatform.impl.miniappanchor.api;

import X.C12M5;
import X.C2585209xv;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface SellingPointApi {
    @GET("/webcast/microapp/check/selling_point")
    Observable<C12M5<C2585209xv>> checkSellingPoint(@Query("room_id") long j, @Query("card_id") long j2, @Query("selling_point") String str);
}
