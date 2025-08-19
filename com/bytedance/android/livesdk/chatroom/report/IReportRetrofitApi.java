package com.bytedance.android.livesdk.chatroom.report;

import X.C1624780sH3;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;
import okhttp3.RequestBody;

/* loaded from: classes26.dex */
public interface IReportRetrofitApi {
    @POST("https://webcast.bytedance.net/webcast/review_op/resource_upload/inspection_report")
    Observable<C1624780sH3> reportRoom(@Body RequestBody requestBody);
}
