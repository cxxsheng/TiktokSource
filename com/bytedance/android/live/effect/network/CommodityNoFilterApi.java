package com.bytedance.android.live.effect.network;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes25.dex */
public interface CommodityNoFilterApi {
    @FormUrlEncoded
    @POST("/webcast/room/update_setting/")
    Observable<AbstractC19783912Ly> updateSetting(@Field("setting_key") int i, @Field("commodity_no_filter") int i2);
}
