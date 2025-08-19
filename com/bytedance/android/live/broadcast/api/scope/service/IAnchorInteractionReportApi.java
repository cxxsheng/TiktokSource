package com.bytedance.android.live.broadcast.api.scope.service;

import X.C0BVS;
import X.C12M5;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface IAnchorInteractionReportApi {
    @FormUrlEncoded
    @POST("/webcast/interact/report_interaction_data")
    Observable<C12M5<C0BVS>> reportRunAppNew(@Field("room_id") long j, @Field("interaction_data") String str, @Field("report_timestamp") long j2);
}
