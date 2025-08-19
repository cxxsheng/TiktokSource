package com.bytedance.android.live.ai.impl.services.scheduling;

import X.C0UP5;
import X.C913400Zlf;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface ScheduleApi {
    @POST("/webcast/review/client_ai/model_need")
    Observable<C0UP5> getModelStrategy(@Body C913400Zlf c913400Zlf);
}
