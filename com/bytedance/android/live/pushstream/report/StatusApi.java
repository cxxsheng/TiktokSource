package com.bytedance.android.live.pushstream.report;

import X.C1430760nE7;
import X.C260040A0x;
import X.C941030aUE;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import com.bytedance.retrofit2.http.QueryMap;
import io.reactivex.Observable;
import java.util.Map;

/* loaded from: classes51.dex */
public interface StatusApi {
    @GET("/webcast/room/ping/anchor/")
    Observable<C941030aUE<Void>> sendStatus(@Query("room_id") long j, @Query("status") int i, @Query("stream_id") long j2, @Query("reason_no") int i2, @Query("source") String str, @Query("prop_id") Long l);

    @GET("/webcast/room/ping/anchor/")
    Observable<C1430760nE7<Void, C260040A0x>> sendStatusWithExtra(@Query("room_id") long j, @Query("status") int i, @Query("stream_id") long j2, @Query("reason_no") int i2, @Query("source") String str, @Query("prop_id") Long l, @QueryMap Map<String, Object> map);
}
