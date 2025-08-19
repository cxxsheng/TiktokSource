package com.bytedance.android.ec.common.impl.entranceinfo;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes52.dex */
public interface RealApi {
    @FormUrlEncoded
    @POST("/aweme/v2/shop/track/statistics/")
    Observable<Object> post(@Field("report_content") String str, @Field("report_type") String str2);
}
