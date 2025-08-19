package com.bytedance.android.live.broadcast.api;

import X.C12M5;
import X.C2453909ck;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface AnchorStateReportApi {
    @FormUrlEncoded
    @POST("/webcast/event/report/")
    Observable<C12M5<C2453909ck>> reportEvent(@Field("room_id") long j, @Field("user_id") String str, @Field("stream") String str2, @Field("event_time") long j2, @Field("event_type") int i);
}
