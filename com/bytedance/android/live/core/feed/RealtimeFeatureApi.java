package com.bytedance.android.live.core.feed;

import X.C941030aUE;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RealtimeFeatureApi {
    @FormUrlEncoded
    @POST("/webcast/distribution/submit_feature/")
    Observable<C941030aUE<Object>> submitFeatureRequest(@Field("real_time_feature_sequence") String str);
}
