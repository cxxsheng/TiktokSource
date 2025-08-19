package com.bytedance.android.livesdk.interactivity.api;

import X.C0AQP;
import X.C12M5;
import com.bytedance.retrofit2.http.Field;
import com.bytedance.retrofit2.http.FormUrlEncoded;
import com.bytedance.retrofit2.http.POST;
import io.reactivex.Observable;

/* loaded from: classes51.dex */
public interface PoiStoreInfoApi {
    @FormUrlEncoded
    @POST("/instant/api/live/comment_message/")
    Observable<C12M5<C0AQP>> getPoiStoreInfo(@Field("SceneCode") int i, @Field("StoreID") Long l, @Field("AddressDetail") String str, @Field("AuthorID") String str2, @Field("RoomID") Long l2);
}
