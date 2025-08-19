package com.bytedance.android.ec.core.hybrid.utils;

import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public interface OrderDetailApi {
    @FormUrlEncoded
    @POST("order/buyRender")
    Observable<String> prefetchOrderDetailData2(@Query("b_type_new") int i, @Field("json_form") JSONObject jSONObject);
}
