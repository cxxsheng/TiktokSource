package com.bytedance.android.live.soloktv.api;

import X.C12M5;
import com.bytedance.android.live.soloktv.model.GetKaraokeBgMVListResponse;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface SoloMvApi {
    @GET("/webcast/ktv_profit/edit/get_karaoke_bg_mv_list/")
    Observable<C12M5<GetKaraokeBgMVListResponse>> getKaraokeBgMVList(@Query("min_cursor") Long l, @Query("max_cursor") long j, @Query("mv_type") int i, @Query("inplace_vid") String str, @Query("count") int i2);
}
