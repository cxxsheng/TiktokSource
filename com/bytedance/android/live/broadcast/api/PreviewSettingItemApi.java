package com.bytedance.android.live.broadcast.api;

import X.AbstractC19783912Ly;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes34.dex */
public interface PreviewSettingItemApi {
    @FormUrlEncoded
    @POST("/webcast/anchor/show_user_card/update/")
    Observable<AbstractC19783912Ly> updateShowUserCardStatus(@Field("show_user_card") boolean z);
}
