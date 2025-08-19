package com.bytedance.android.ec.core.monitor;

import X.C321600CcN;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes53.dex */
public interface SchemaApi {
    @POST("https://cloudapi.bytedance.net/faas/services/ttjuyr/invoke/monitor/")
    Observable<String> uploadSchema(@Body C321600CcN c321600CcN);
}
