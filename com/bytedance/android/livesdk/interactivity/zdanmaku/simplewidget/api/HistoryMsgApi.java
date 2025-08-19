package com.bytedance.android.livesdk.interactivity.zdanmaku.simplewidget.api;

import X.C941030aUE;
import com.bytedance.android.live.base.UplinkService;
import com.bytedance.android.livesdk.interactivity.api.barrage.model.PreviewHistoryResponseData;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.Headers;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes16.dex */
public interface HistoryMsgApi {
    @FormUrlEncoded
    @UplinkService(30001)
    @Headers({"response-format: protobuf"})
    @POST("/webcast/im/fetch/preview_history/")
    Observable<C941030aUE<PreviewHistoryResponseData>> getHistoryMsg(@Field("live_id") long j, @Field("room_id") long j2, @Field("tenant") String str);
}
