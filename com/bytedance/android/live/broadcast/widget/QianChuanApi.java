package com.bytedance.android.live.broadcast.widget;

import X.C01OS;
import com.bytedance.retrofit2.http.GET;
import com.bytedance.retrofit2.http.Query;
import io.reactivex.Observable;

/* loaded from: classes54.dex */
public interface QianChuanApi {
    @GET("https://aweme.snssdk.com/aweme/ecp/douplus/item/check/")
    Observable<C01OS> getQianChuanSchema(@Query("item_type") int i, @Query("item_id") String str, @Query("screen_type") int i2, @Query("sec_anchor_id") String str2);
}
