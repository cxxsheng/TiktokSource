package com.bytedance.android.live.ai.impl.services.liveAnomalyDetection;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface LiveAnomalyDetectApi {
    @POST("/webcast/anchor/exception/report")
    Observable<C941030aUE<Object>> anchorExceptionReportRequest(@Body AnchorAnomalyRequestBody anchorAnomalyRequestBody);
}
