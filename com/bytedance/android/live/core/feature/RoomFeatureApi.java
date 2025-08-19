package com.bytedance.android.live.core.feature;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Body;
import com.bytedance.retrofit2.http.Header;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes13.dex */
public interface RoomFeatureApi {
    @POST("/webcast/experience/feature/")
    Observable<C941030aUE<DynamicDataResp>> getRoomFeature(@Header("x-tt-request-tag") String str, @Body FeatureRequestBody featureRequestBody);
}
